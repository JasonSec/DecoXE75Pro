#!/bin/sh
#
# Copyright (c) 2014 TP-LINK Technologies Co., Ltd.
#
# All Rights Reserved.
#

. /lib/wifi/wificommon.sh

brchanged=0

maclist_sec=""


DBG=1
STDOUT="/dev/null"

if [ "$DBG" = "1" ];then
    DEBUG=echo
    STDOUT="/dev/console"
fi

tpdbg () {
    ${DEBUG:-:} "$*" >$STDOUT
    logger -p $LEVEL "wifiupdate (repacd) : $*"
}

kill_process() {
    [ -f "/var/run/hostapd-$1.lock" ] && { \
        wpa_cli -g /var/run/hostapd/global raw REMOVE $1
        rm /var/run/hostapd-$1.lock
    }
    [ -f "/var/run/wpa_supplicant-$1.lock" ] && { \
        wpa_cli -g /var/run/wpa_supplicantglobal  interface_remove  $1
        rm /var/run/wpa_supplicant-$1.lock
    }
    [ -f "/var/run/wapid-$1.conf" ] && { \
        kill "$(cat "/var/run/wifi-$1.pid")"
    }        
}

down_vap() {
    tpdbg "down_vap $@" 
    [ ! -d /sys/class/net/$1 ] && return

    kill_process "$1"    
    
    [ "$(cat /sys/class/net/$1/carrier 2>/dev/null)" == "1" ] && ifconfig "$1" down 
    
    uci_revert_state wireless $1 up 

}

create_process(){
    local vif="$1" mode="$2" brname="$3" start_hostapd="$4" start_wapid="$5"
    
    tpdbg "[create_process]vif:$vif" >/dev/console
    uci_set_state wireless "$vif" up 1    
    
    [ ! -d /sys/class/net/$vif/master ] && [ -n "$brname" ] &&{
        brctl addif "$brname" "$vif"
        [ "$?" = "0" ] && brchanged=1
        #ubus call network.interface.lan add_device "{\"name\":\"$vif\"}"
    }     
    
    case "$mode" in
        ap|ap_guest)
            if [ -n "$start_wapid" ]; then
                wapid_setup_vif "$vif" || {
                    echo "enable_qcawifi($device): Failed to set up wapid for interface $vif" >&2
                    uci_revert_state wireless $vif up 
                    ifconfig "$vif" down
                    wlanconfig "$vif" destroy
                    return
                }
            fi

            if [ -n "$start_hostapd" ] && [ ! -f "/var/run/hostapd-$vif.lock" ] && eval "type hostapd_setup_vif" 2>/dev/null >/dev/null; then  
                hostapd_setup_vif "$vif" nl80211 no_nconfig || {
                    echo "enable_qcawifi($device): Failed to set up hostapd for interface $vif" >&2
                    # make sure this wifi interface won't accidentally stay open without encryption
                    uci_revert_state wireless $vif up 
                    ifconfig "$vif" down
                    wlanconfig "$vif" destroy
                    return
                }
            fi
         ;;
        wds|sta)
            if [ ! -f "/var/run/wpa_supplicant-$vif.lock" ] && eval "type wpa_supplicant_setup_vif" 2>/dev/null >/dev/null; then
                if [ ! -f "/var/run/wpa_supplicant-update-$vif.lock" ]; then
                    touch /var/run/wpa_supplicant-update-$vif.lock
                    wpa_supplicant_setup_vif "$vif" nl80211 || {
                        echo "enable_qcawifi($device): Failed to set up wpa_supplicant for interface $vif" >&2
                        uci_revert_state wireless $vif up 
                        ifconfig "$vif" down
                        wlanconfig "$vif" destroy
                        rm /var/run/wpa_supplicant-update-$vif.lock
                        return
                    }
                    rm /var/run/wpa_supplicant-update-$vif.lock
                fi
            fi
        ;; 
    esac
     
}

config_disablecoext() {
    local vif="$1" disablecoext="$2"
    local config_info="g_disablecoext:$disablecoext"
    same_config=$(cfg80211tool "$vif" g_disablecoext | grep "$config_info")
    [ -n "$same_config" ] && return
    [ -n "$disablecoext" ] && cfg80211tool "$vif" disablecoext "${disablecoext}"
}

config_channel() {
    local vif="$1" chan="$2"
    local channel_info="(Channel $chan)"
    same_channel=$(iwlist "$vif" channel | grep "Current" | grep "$channel_info")
    [ -n "$same_channel" ] && return
    #wifiupdate.sh no need to do auto channel select
    [ -n "$chan" ] && [ "$chan" != "0" ] && iwconfig "$vif" channel "$chan"
}

config_fixed_channel() {
    local band2g
    local band5g
    local device=$1
    local ifname=$2
    band2g=$(uci get interfaces.radio_2g.name -c /etc/profile.d/ 2>/dev/null)
    band5g=$(uci get interfaces.radio_5g.name -c /etc/profile.d/ 2>/dev/null)

    if [ -f "/tmp/etc/config/wifi" ]&&[ -n "$band2g" ]&&[ -n "$band5g" ]; then
        if [ "$device" == "$band2g" ]; then
            current_channel=$(uci get wifi.radio_2g.channel -c /tmp/etc/config 2>/dev/null)
            [ "$current_channel" != "0" ]&&cfg80211tool "$ifname" channel "$current_channel"
        elif [ "$device" == $band5g ]; then
            current_channel=$(uci get wifi.radio_5g.channel -c /tmp/etc/config 2>/dev/null)
            [ "$current_channel" != "0" ]&&cfg80211tool "$ifname" channel "$current_channel"
        fi
    fi
}

getmaclist_sec() {
	local section="$1"
	config_get mac "$section" mac
	mac=${mac//-/:}
	append maclist_sec "$mac "
}

create_maclist(){
    local vif="$1"
    local ifname
    local maclist
    local macfilter
    local macfilter_sec

    config_get ifname "$vif" vapname

    config_get maclist "$vif" maclist
    [ -n "$maclist" ] && {
            # flush MAC list
            cfg80211tool "$ifname" maccmd 3
            for mac in $maclist; do
            cfg80211tool "$ifname" addmac "$mac"
            done
    }

    config_get macfilter "$vif" macfilter
    case "$macfilter" in
            allow)
                cfg80211tool "$ifname" maccmd 1
                ;;
            deny)
                cfg80211tool "$ifname" maccmd 2
                ;;
            *)
                # default deny policy if mac list exists
                 [ -n "$maclist" ] && cfg80211tool "$ifname" maccmd 2
                ;;
    esac
	
	#add to support macfilter_sec
	config_get macfilter_sec "$vif" macfilter_sec
	case "$macfilter_sec" in
		allow)
			cfg80211tool "$ifname" maccmd_sec 1
		;;
		deny)
			[ -n "$maclist_sec" ] && {
				# flush MAC list
				cfg80211tool "$ifname" maccmd_sec 3
				for mac in $maclist_sec; do
					cfg80211tool "$ifname" addmac_sec "$mac"
				done
			}
			cfg80211tool "$ifname" maccmd_sec 2
		;;
	esac
    
}

create_vap() {
    tpdbg "create vap :$1" 
    local vif="$1" device="$2"    
    local start_hostapd= vif_txpower= nosbeacon= wlanaddr=""
    local wlanmode disabled vaptype
    local country
    local special_id=$(getfirm SPECIAL_ID)
    local model=$(getfirm MODEL)
    
    config_get channel "$device" channel
    config_get txpower "$device" txpower
    config_get country "$device" country

    [ auto = "$channel" ] && channel=0    
    
    config_get enc "$vif" encryption "none"
    config_get eap_type "$vif" eap_type
    config_get mode "$vif" mode
    config_get ifname "$vif" vapname
    config_get disabled "$vif" disabled
    config_get vaptype "$vif" type
    wlanmode=$mode
    pmode=$mode

   	[ "$wlanmode" = "ap" ] && wlanmode="__ap"
    [ "$wlanmode" = "sta" ] && wlanmode="managed"
    [ "$wlanmode" = "lite_monitor" ] && wlanmode="monitor"
    [ "$wlanmode" = "ap_monitor" ] && wlanmode="__ap"
    [ "$wlanmode" = "ap_smart_monitor" ] && wlanmode="__ap"
    [ "$wlanmode" = "ap_lp_iot" ] && wlanmode="__ap"
    [ "$wlanmode" = "mesh" ] && wlanmode="__ap"
    [ "$wlanmode" = "wrap" ] && wlanmode="__ap"
    [ "$wlanmode" = "ap_guest" ] && wlanmode="ap"
        
    [ "$pmode" = "ap_monitor" ] && pmode="specialvap"
    [ "$pmode" = "ap_smart_monitor" ] && pmode="smart_monitor"
    [ "$pmode" = "ap_lp_iot" ] && pmode="lp_iot_mode"

    case "$mode" in
    sta)
        config_get_bool nosbeacon "$device" nosbeacon
        config_get qwrap_enable "$device" qwrap_enable 0
        [ $qwrap_enable -gt 0 ] && wlanaddr="00:00:00:00:00:00"
        ;;
            adhoc)
        config_get_bool nosbeacon "$vif" sw_merge 1
        ;;
    esac
    

    [ "$nosbeacon" = 1 ] || nosbeacon=""
    #[ -n "${DEBUG}" ] && echo wlanconfig "$ifname" create wlandev "$phy" wlanmode "$wlanmode" ${wlanaddr:+wlanaddr "$wlanaddr"} ${nosbeacon:+nosbeacon}
    #ifname=$(/usr/sbin/wlanconfig "$ifname" create wlandev "$phy" wlanmode "$wlanmode" ${wlanaddr:+wlanaddr "$wlanaddr"} ${nosbeacon:+nosbeacon})
    
    if [ ! -d /sys/class/net/${ifname} ]; then
      	/usr/sbin/wlanconfig "$ifname" create wlandev "$device" wlanmode "$pmode" ${wlanaddr:+wlanaddr "$wlanaddr"} ${nosbeacon:+nosbeacon} -cfg80211

        iw phy "$(cat /sys/class/net/$device/phy80211/name)" interface add $ifname type $wlanmode
        [ $? -ne 0 ] && {
            echo "Failed to set up $mode vif $ifname" >&2
            return 0
        }
    else
        return 0
    fi


    [ "$disabled" = 1 ] && return
    config_set "$vif" ifname "$ifname"

    config_get hwmode "$device" hwmode auto
    config_get htmode "$device" htmode auto

    local band
    case "$hwmode" in
            *ac) band="5g";;
			*axa) band="5g";;
            *) band="2g";;
    esac

    pureg=0
    case "$hwmode:$htmode" in
    # The parsing stops at the first match so we need to make sure
    # these are in the right orders (most generic at the end)
            *ng:HT20) hwmode=11NGHT20;;
            *ng:HT40-) hwmode=11NGHT40MINUS;;
            *ng:HT40+) hwmode=11NGHT40PLUS;;
            *ng:HT40) hwmode=11NGHT40;;
            *ng:*) hwmode=11NGHT20;;
            *na:HT20) hwmode=11NAHT20;;
            *na:HT40-) hwmode=11NAHT40MINUS;;
            *na:HT40+) hwmode=11NAHT40PLUS;;
            *na:HT40) hwmode=11NAHT40;;
            *na:*) hwmode=11NAHT40;;
            *ac:HT20) hwmode=11ACVHT20;;
            *ac:HT40+) hwmode=11ACVHT40PLUS;;
            *ac:HT40-) hwmode=11ACVHT40MINUS;;
            *ac:HT40) hwmode=11ACVHT40;;
            *ac:HT80) hwmode=11ACVHT80;;
            *ac:HT160) hwmode=11ACVHT160;;
            *ac:HT80_80) hwmode=11ACVHT80_80;;
            *ac:*) hwmode=11ACVHT80
                if [ -f /sys/class/net/$device/5g_maxchwidth ]; then
                       maxchwidth="$(cat /sys/class/net/$device/5g_maxchwidth)"
                       [ -n "$maxchwidth" ] && hwmode=11ACVHT$maxchwidth
                fi
                if [ "$mode" == "sta" ]; then
                       cat /sys/class/net/$device/hwmodes | grep  "11AC_VHT80_80"
                       if [ $? -eq 0 ]; then
                           hwmode=11ACVHT80_80
                       fi
                fi;;
            *axg:HT20) hwmode=11GHE20;;
			*axg:HT40-) hwmode=11GHE40MINUS;;
			*axg:HT40+) hwmode=11GHE40PLUS;;
			*axg:HT40) hwmode=11GHE40;;
			*axg:*) hwmode=11GHE20;;
			*axa:HT20) hwmode=11AHE20;;
			*axa:HT40+) hwmode=11AHE40PLUS;;
			*axa:HT40-) hwmode=11AHE40MINUS;;
			*axa:HT40) hwmode=11AHE40;;
			*axa:HT80) hwmode=11AHE80;;
			*axa:HT160) hwmode=11AHE160;;
			*axa:HT80_80) hwmode=11AHE80_80;;
			*axa:*) hwmode=11AHE80
				if [ -f /sys/class/net/$device/5g_maxchwidth ]; then
					maxchwidth="$(cat /sys/class/net/$device/5g_maxchwidth)"
					[ -n "$maxchwidth" ] && hwmode=11AHE$maxchwidth
				fi
				if [ "$mode" == "sta" ]; then
					cat /sys/class/net/$device/hwmodes | grep  "11AXA_HE80_80"
					if [ $? -eq 0 ]; then
						hwmode=11AHE80_80
					fi
				fi;;    
            *b:*) hwmode=11B;;
            *bg:*) hwmode=11G;;
            *g:*) hwmode=11G; pureg=1;;
            *a:*) hwmode=11A;;
            *) hwmode=AUTO;;
    esac
    cfg80211tool "$ifname" mode "$hwmode"
    [ $pureg -gt 0 ] && cfg80211tool "$ifname" pureg "$pureg"

    config_get cfreq2 "$vif" cfreq2
    [ -n "$cfreq2" -a "$htmode" = "HT80_80" ] && cfg80211tool "$ifname" cfreq2 "$cfreq2"

    config_get puren "$vif" puren
    [ -n "$puren" ] && cfg80211tool "$ifname" puren "$puren"

    [ "$vaptype" != "guest" -a "$vaptype" != "config" ] && config_channel "$ifname" "$channel" 
    
    config_fixed_channel "$device" "$ifname"
    
    config_get_bool hidden "$vif" hidden 0
    cfg80211tool "$ifname" hide_ssid "$hidden"

    config_get nrshareflag "$vif" nrshareflag
    [ -n "$nrshareflag" ] && cfg80211tool "$ifname" nrshareflag "$nrshareflag"

    config_get_bool shortgi "$vif" shortgi 1
    [ -n "$shortgi" ] && cfg80211tool "$ifname" shortgi "${shortgi}"

    config_get_bool disablecoext "$vif" disablecoext
    [ -n "$disablecoext" ] && config_disablecoext "$ifname" "${disablecoext}"

    config_get chwidth "$vif" chwidth
    [ -n "$chwidth" ] && cfg80211tool "$ifname" chwidth "${chwidth}"

    config_get wds "$vif" wds
    case "$wds" in
            1|on|enabled) wds=1;;
            *) wds=0;;
    esac
    cfg80211tool "$ifname" wds "$wds" >/dev/null 2>&1

    config_get TxBFCTL "$vif" TxBFCTL
    [ -n "$TxBFCTL" ] && cfg80211tool "$ifname" TxBFCTL "$TxBFCTL"

    config_get bintval "$vif" bintval
    [ -n "$bintval" ] && cfg80211tool "$ifname" bintval "$bintval"

    config_get_bool countryie "$vif" countryie
    [ -n "$countryie" ] && cfg80211tool "$ifname" countryie "$countryie"

    config_get_bool sae "$vif" sae
    config_get_bool owe "$vif" owe
    config_get suite_b "$vif" suite_b 0
    config_get_bool dpp "$vif" dpp

    if [ $suite_b -eq 192 ]
    then
        cat /sys/class/net/$device/ciphercaps | grep -i "gcmp-256"
        if [ $? -ne 0 ]
        then
            echo "enc:GCMP-256 is Not Supported on Radio" > /dev/console
            destroy_vap $ifname
            continue
        fi
    elif [ $suite_b -ne 0 ]
    then
        echo "$suite_b bit security level is not supported for SUITE-B" > /dev/console
        destroy_vap $ifname
        continue
    fi

    if [ "${dpp}" -eq 1 ]
    then
        config_get dpp_key "$vif" dpp_key 0
        if [ "${dpp_key}" -eq 0 ]
        then
            echo "DPP Key NULL" > /dev/console
            destroy_vap $ifname
            continue
        fi
    fi

    case "$enc" in
            none)
                # We start hostapd in open mode also
                start_hostapd=1
            ;;
            wep*)
                case "$enc" in
                    *mixed*)  cfg80211tool "$ifname" authmode 4;;
                    *shared*) cfg80211tool "$ifname" authmode 2;;
                    *)        cfg80211tool "$ifname" authmode 1;;
                esac
                for idx in 1 2 3 4; do
                    config_get key "$vif" "key${idx}"
                    iwconfig "$ifname" enc "[$idx]" "${key:-off}"
                done
                config_get key "$vif" key
                key="${key:-1}"
                case "$key" in
                    [1234]) iwconfig "$ifname" enc "[$key]";;
                    *) iwconfig "$ifname" enc "$key";;
                esac
            ;;
            mixed*|psk*|wpa*|8021x)
                start_hostapd=1
                config_get key "$vif" key
            ;;
            wapi*)
                start_wapid=1
                config_get key "$vif" key
            ;;
			#Needed ccmp*|gcmp* check for SAE OWE auth types
			ccmp*|gcmp*)
				flag=0
				start_hostapd=1
				config_get key "$vif" key
				config_get sae_password "$vif" sae_password
				if [ $sae -eq 1 ]
				then
					if [ -z "$sae_password" ] && [ -z "$key" ]
					then
						echo "key/sae_password are NULL" > /dev/console
						destroy_vap $ifname
						continue
					fi
				fi
				if [ $owe -eq 1 ]
				then
					if [ "$mode" = "ap" ]
					then
						check_owe_groups() {
							local owe_groups=$(echo $1 | tr "," " ")
							for owe_group_value in $owe_groups
							do
								if [ $owe_group_value -ne 19 ] && [ $owe_group_value -ne 20 ] && [ $owe_group_value -ne 21 ]
								then
									echo "Invalid owe_group: $owe_group_value" > /dev/console
									destroy_vap $ifname
									flag=1
									break
								fi
							done
						}
						config_list_foreach "$vif" owe_groups check_owe_groups
					elif [ "$mode" = "sta" ]
					then
						config_get owe_group "$vif" owe_group
						if [ $owe_group && ${#owe_group} -ne 2 ]
						then
							echo "Invalid owe_group: $owe_group" > /dev/console
							destroy_vap $ifname
							flag=1
							break;
						fi
					fi

					if [ $flag -eq 1 ]
					then
						continue
					fi
				fi
			;;
    esac

    case "$mode" in
            sta|adhoc)
                config_get addr "$vif" bssid
                [ -z "$addr" ] || {
                    iwconfig "$ifname" ap "$addr"
                }
            ;;
    esac

    config_get_bool uapsd "$vif" uapsd 1
    cfg80211tool "$ifname" uapsd "$uapsd"

	config_get max_ppdu "$vif" max_ppdu 0
	[ "$max_ppdu" -gt 0 ] && wifitool "$ifname" setUnitTestCmd 0x47 2 2  "$max_ppdu" 


    config_get mcast_rate "$vif" mcast_rate
    [ -n "$mcast_rate" ] && cfg80211tool "$ifname" mcast_rate "${mcast_rate%%.*}"

    config_get powersave "$vif" powersave
    [ -n "$powersave" ] && cfg80211tool "$ifname" powersave "${powersave}"

    config_get_bool ant_ps_on "$vif" ant_ps_on
    [ -n "$ant_ps_on" ] && cfg80211tool "$ifname" ant_ps_on "${ant_ps_on}"

    config_get ps_timeout "$vif" ps_timeout
    [ -n "$ps_timeout" ] && cfg80211tool "$ifname" ps_timeout "${ps_timeout}"

    config_get mcastenhance "$vif" mcastenhance
    [ -n "$mcastenhance" ] && cfg80211tool "$ifname" mcastenhance "${mcastenhance}"

    config_get disable11nmcs "$vif" disable11nmcs
    [ -n "$disable11nmcs" ] && cfg80211tool "$ifname" disable11nmcs "${disable11nmcs}"

    config_get conf_11acmcs "$vif" conf_11acmcs
    [ -n "$conf_11acmcs" ] && cfg80211tool "$ifname" conf_11acmcs "${conf_11acmcs}"

    config_get metimer "$vif" metimer
    [ -n "$metimer" ] && cfg80211tool "$ifname" metimer "${metimer}"

    config_get metimeout "$vif" metimeout
    [ -n "$metimeout" ] && cfg80211tool "$ifname" metimeout "${metimeout}"

    config_get_bool medropmcast "$vif" medropmcast
    [ -n "$medropmcast" ] && cfg80211tool "$ifname" medropmcast "${medropmcast}"

    config_get me_adddeny "$vif" me_adddeny
    [ -n "$me_adddeny" ] && cfg80211tool "$ifname" me_adddeny ${me_adddeny}

    #support independent repeater mode
    config_get vap_ind "$vif" vap_ind
    [ -n "$vap_ind" ] && cfg80211tool "$ifname" vap_ind "${vap_ind}"

    #support extender ap & STA
    config_get extap "$vif" extap
    [ -n "$extap" ] && cfg80211tool "$ifname" extap "${extap}"

    config_get scanband "$vif" scanband
    [ -n "$scanband" ] && cfg80211tool "$ifname" scanband "${scanband}"

    config_get periodicScan "$vif" periodicScan
    [ -n "$periodicScan" ] && cfg80211tool "$ifname" periodicScan "${periodicScan}"

    config_get frag "$vif" frag
    [ -n "$frag" ] && iwconfig "$ifname" frag "${frag%%.*}"

    #config_get rts "$vif" rts
    #[ -n "$rts" ] && iwconfig "$ifname" rts "${rts%%.*}"

    config_get cwmin "$vif" cwmin
    [ -n "$cwmin" ] && cfg80211tool "$ifname" cwmin ${cwmin}

    config_get cwmax "$vif" cwmax
    [ -n "$cwmax" ] && cfg80211tool "$ifname" cwmax ${cwmax}

    config_get aifs "$vif" aifs
    [ -n "$aifs" ] && cfg80211tool "$ifname" aifs ${aifs}

    config_get txoplimit "$vif" txoplimit
    [ -n "$txoplimit" ] && cfg80211tool "$ifname" txoplimit ${txoplimit}

    config_get noackpolicy "$vif" noackpolicy
    [ -n "$noackpolicy" ] && cfg80211tool "$ifname" noackpolicy ${noackpolicy}

    config_get_bool wmm "$vif" wmm
    [ -n "$wmm" ] && cfg80211tool "$ifname" wmm "$wmm"

    config_get_bool doth "$vif" doth
    [ -n "$doth" ] && cfg80211tool "$ifname" doth "$doth"

    config_get doth_chanswitch "$vif" doth_chanswitch
    [ -n "$doth_chanswitch" ] && cfg80211tool "$ifname" doth_chanswitch ${doth_chanswitch}

    config_get quiet "$vif" quiet
    [ -n "$quiet" ] && cfg80211tool "$ifname" quiet "$quiet"

    config_get mfptest "$vif" mfptest
    [ -n "$mfptest" ] && cfg80211tool "$ifname" mfptest "$mfptest"

    config_get dtim_period "$vif" dtim_period
    [ -n "$dtim_period" ] && cfg80211tool "$ifname" dtim_period "$dtim_period"

    config_get noedgech "$vif" noedgech
    [ -n "$noedgech" ] && cfg80211tool "$ifname" noedgech "$noedgech"

    config_get ps_on_time "$vif" ps_on_time
    [ -n "$ps_on_time" ] && cfg80211tool "$ifname" ps_on_time "$ps_on_time"

    config_get inact "$vif" inact
    [ -n "$inact" ] && cfg80211tool "$ifname" inact "$inact"

    config_get wnm "$vif" wnm
    [ -n "$wnm" ] && cfg80211tool "$ifname" wnm "$wnm"

    config_get ampdu "$vif" ampdu
    [ -n "$ampdu" ] && cfg80211tool "$ifname" ampdu "$ampdu"

    config_get amsdu "$vif" amsdu
    [ -n "$amsdu" ] && cfg80211tool "$ifname" amsdu "$amsdu"

    config_get maxampdu "$vif" maxampdu
    [ -n "$maxampdu" ] && cfg80211tool "$ifname" maxampdu "$maxampdu"

    config_get vhtmaxampdu "$vif" vhtmaxampdu
    [ -n "$vhtmaxampdu" ] && cfg80211tool "$ifname" vhtmaxampdu "$vhtmaxampdu"

    config_get setaddbaoper "$vif" setaddbaoper
    [ -n "$setaddbaoper" ] && cfg80211tool "$ifname" setaddbaoper "$setaddbaoper"

    config_get addbaresp "$vif" addbaresp
    [ -n "$addbaresp" ] && cfg80211tool "$ifname" $addbaresp

    config_get addba "$vif" addba
    [ -n "$addba" ] && cfg80211tool "$ifname" addba $addba

    config_get delba "$vif" delba
    [ -n "$delba" ] && cfg80211tool "$ifname" delba $delba

    config_get_bool stafwd "$vif" stafwd 0
    [ -n "$stafwd" ] && cfg80211tool "$ifname" stafwd "$stafwd"

    create_maclist "$vif" 

    config_get nss "$vif" nss
    [ -n "$nss" ] && cfg80211tool "$ifname" nss "$nss"

    config_get vht_mcsmap "$vif" vht_mcsmap
    [ -n "$vht_mcsmap" ] && cfg80211tool "$ifname" vht_mcsmap "$vht_mcsmap"

    config_get chwidth "$vif" chwidth
    [ -n "$chwidth" ] && cfg80211tool "$ifname" chwidth "$chwidth"

    config_get chbwmode "$vif" chbwmode
    [ -n "$chbwmode" ] && cfg80211tool "$ifname" chbwmode "$chbwmode"

    config_get ldpc "$vif" ldpc
    [ -n "$ldpc" ] && cfg80211tool "$ifname" ldpc "$ldpc"

    config_get rx_stbc "$vif" rx_stbc
    [ -n "$rx_stbc" ] && cfg80211tool "$ifname" rx_stbc "$rx_stbc"

    config_get tx_stbc "$vif" tx_stbc
    [ -n "$tx_stbc" ] && cfg80211tool "$ifname" tx_stbc "$tx_stbc"

    config_get cca_thresh "$vif" cca_thresh
    [ -n "$cca_thresh" ] && cfg80211tool "$ifname" cca_thresh "$cca_thresh"

    config_get set11NRetries "$vif" set11NRetries
    [ -n "$set11NRetries" ] && cfg80211tool "$ifname" set11NRetries "$set11NRetries"

    config_get chanbw "$vif" chanbw
    [ -n "$chanbw" ] && cfg80211tool "$ifname" chanbw "$chanbw"

    local maxsta
    #config_get maxsta "$vif" maxsta
    [ "$band" = "5g" -o "$band" = "2g" ] && {
            maxsta=$(uci get profile.@wireless[0].max_sta_number_$band -c /etc/profile.d)
    }
    [ -n "$maxsta" ] && cfg80211tool "$ifname" maxsta "$maxsta"

    #config_get sko_max_xretries "$vif" sko_max_xretries
    #if [ -n "$sko_max_xretries" ]; then
    #    cfg80211tool "$ifname" wnm 0
    #    cfg80211tool "$ifname" sko "$sko_max_xretries"
    #	cfg80211tool "$ifname" wnm 1
    #fi

    config_get extprotmode "$vif" extprotmode
    [ -n "$extprotmode" ] && cfg80211tool "$ifname" extprotmode "$extprotmode"

    config_get extprotspac "$vif" extprotspac
    [ -n "$extprotspac" ] && cfg80211tool "$ifname" extprotspac "$extprotspac"

    config_get_bool cwmenable "$vif" cwmenable
    [ -n "$cwmenable" ] && cfg80211tool "$ifname" cwmenable "$cwmenable"

    config_get_bool protmode "$vif" protmode
    [ -n "$protmode" ] && cfg80211tool "$ifname" protmode "$protmode"

    config_get enablertscts "$vif" enablertscts
    [ -n "$enablertscts" ] && cfg80211tool "$ifname" enablertscts "$enablertscts"

    config_get txcorrection "$vif" txcorrection
    [ -n "$txcorrection" ] && cfg80211tool "$ifname" txcorrection "$txcorrection"

    config_get rxcorrection "$vif" rxcorrection
    [ -n "$rxcorrection" ] && cfg80211tool "$ifname" rxcorrection "$rxcorrection"

    config_get vsp_enable "$vif" vsp_enable
    [ -n "$vsp_enable" ] && cfg80211tool "$ifname" vsp_enable "$vsp_enable"    
    
    config_get ssid "$vif" ssid
    [ -n "$ssid" ] && {
        iwconfig "$ifname" essid on
        iwconfig "$ifname" essid ${ssid:+-- }"$ssid"
    }

    config_get txqueuelen "$vif" txqueuelen
    [ -n "$txqueuelen" ] && ifconfig "$ifname" txqueuelen "$txqueuelen"

    net_cfg="$(find_net_config "$vif")"

    config_get mtu $net_cfg mtu

    [ -n "$mtu" ] && {
        config_set "$vif" mtu $mtu
        ifconfig "$ifname" mtu $mtu
    }

    config_get tdls "$vif" tdls
    [ -n "$tdls" ] && cfg80211tool "$ifname" tdls "$tdls"

    config_get set_tdls_rmac "$vif" set_tdls_rmac
    [ -n "$set_tdls_rmac" ] && cfg80211tool "$ifname" set_tdls_rmac "$set_tdls_rmac"

    config_get tdls_qosnull "$vif" tdls_qosnull
    [ -n "$tdls_qosnull" ] && cfg80211tool "$ifname" tdls_qosnull "$tdls_qosnull"

    config_get tdls_uapsd "$vif" tdls_uapsd
    [ -n "$tdls_uapsd" ] && cfg80211tool "$ifname" tdls_uapsd "$tdls_uapsd"

    config_get tdls_set_rcpi "$vif" tdls_set_rcpi
    [ -n "$tdls_set_rcpi" ] && cfg80211tool "$ifname" set_rcpi "$tdls_set_rcpi"

    config_get tdls_set_rcpi_hi "$vif" tdls_set_rcpi_hi
    [ -n "$tdls_set_rcpi_hi" ] && cfg80211tool "$ifname" set_rcpihi "$tdls_set_rcpi_hi"

    config_get tdls_set_rcpi_lo "$vif" tdls_set_rcpi_lo
    [ -n "$tdls_set_rcpi_lo" ] && cfg80211tool "$ifname" set_rcpilo "$tdls_set_rcpi_lo"

    config_get tdls_set_rcpi_margin "$vif" tdls_set_rcpi_margin
    [ -n "$tdls_set_rcpi_margin" ] && cfg80211tool "$ifname" set_rcpimargin "$tdls_set_rcpi_margin"

    config_get tdls_dtoken "$vif" tdls_dtoken
    [ -n "$tdls_dtoken" ] && cfg80211tool "$ifname" tdls_dtoken "$tdls_dtoken"

    config_get do_tdls_dc_req "$vif" do_tdls_dc_req
    [ -n "$do_tdls_dc_req" ] && cfg80211tool "$ifname" do_tdls_dc_req "$do_tdls_dc_req"

    config_get tdls_auto "$vif" tdls_auto
    [ -n "$tdls_auto" ] && cfg80211tool "$ifname" tdls_auto "$tdls_auto"

    config_get tdls_off_timeout "$vif" tdls_off_timeout
    [ -n "$tdls_off_timeout" ] && cfg80211tool "$ifname" off_timeout "$tdls_off_timeout"

    config_get tdls_tdb_timeout "$vif" tdls_tdb_timeout
    [ -n "$tdls_tdb_timeout" ] && cfg80211tool "$ifname" tdb_timeout "$tdls_tdb_timeout"

    config_get tdls_weak_timeout "$vif" tdls_weak_timeout
    [ -n "$tdls_weak_timeout" ] && cfg80211tool "$ifname" weak_timeout "$tdls_weak_timeout"

    config_get tdls_margin "$vif" tdls_margin
    [ -n "$tdls_margin" ] && cfg80211tool "$ifname" tdls_margin "$tdls_margin"

    config_get tdls_rssi_ub "$vif" tdls_rssi_ub
    [ -n "$tdls_rssi_ub" ] && cfg80211tool "$ifname" tdls_rssi_ub "$tdls_rssi_ub"

    config_get tdls_rssi_lb "$vif" tdls_rssi_lb
    [ -n "$tdls_rssi_lb" ] && cfg80211tool "$ifname" tdls_rssi_lb "$tdls_rssi_lb"

    config_get tdls_path_sel "$vif" tdls_path_sel
    [ -n "$tdls_path_sel" ] && cfg80211tool "$ifname" tdls_pathSel "$tdls_path_sel"

    config_get tdls_rssi_offset "$vif" tdls_rssi_offset
    [ -n "$tdls_rssi_offset" ] && cfg80211tool "$ifname" tdls_rssi_o "$tdls_rssi_offset"

    config_get tdls_path_sel_period "$vif" tdls_path_sel_period
    [ -n "$tdls_path_sel_period" ] && cfg80211tool "$ifname" tdls_pathSel_p "$tdls_path_sel_period"

    config_get tdlsmacaddr1 "$vif" tdlsmacaddr1
    [ -n "$tdlsmacaddr1" ] && cfg80211tool "$ifname" tdlsmacaddr1 "$tdlsmacaddr1"

    config_get tdlsmacaddr2 "$vif" tdlsmacaddr2
    [ -n "$tdlsmacaddr2" ] && cfg80211tool "$ifname" tdlsmacaddr2 "$tdlsmacaddr2"

    config_get tdlsaction "$vif" tdlsaction
    [ -n "$tdlsaction" ] && cfg80211tool "$ifname" tdlsaction "$tdlsaction"

    config_get tdlsoffchan "$vif" tdlsoffchan
    [ -n "$tdlsoffchan" ] && cfg80211tool "$ifname" tdlsoffchan "$tdlsoffchan"

    config_get tdlsswitchtime "$vif" tdlsswitchtime
    [ -n "$tdlsswitchtime" ] && cfg80211tool "$ifname" tdlsswitchtime "$tdlsswitchtime"

    config_get tdlstimeout "$vif" tdlstimeout
    [ -n "$tdlstimeout" ] && cfg80211tool "$ifname" tdlstimeout "$tdlstimeout"

    config_get tdlsecchnoffst "$vif" tdlsecchnoffst
    [ -n "$tdlsecchnoffst" ] && cfg80211tool "$ifname" tdlsecchnoffst "$tdlsecchnoffst"

    config_get tdlsoffchnmode "$vif" tdlsoffchnmode
    [ -n "$tdlsoffchnmode" ] && cfg80211tool "$ifname" tdlsoffchnmode "$tdlsoffchnmode"

    config_get_bool blockdfschan "$vif" blockdfschan
    [ -n "$blockdfschan" ] && cfg80211tool "$ifname" blockdfschan "$blockdfschan"

    config_get dbgLVL "$vif" dbgLVL
    [ -n "$dbgLVL" ] && cfg80211tool "$ifname" dbgLVL "$dbgLVL"

    config_get acsmindwell "$vif" acsmindwell
    [ -n "$acsmindwell" ] && cfg80211tool "$ifname" acsmindwell "$acsmindwell"

    config_get acsmaxdwell "$vif" acsmaxdwell
    [ -n "$acsmaxdwell" ] && cfg80211tool "$ifname" acsmaxdwell "$acsmaxdwell"

    config_get acsreport "$vif" acsreport
    [ -n "$acsreport" ] && cfg80211tool "$ifname" acsreport "$acsreport"

    config_get ch_hop_en "$vif" ch_hop_en
    [ -n "$ch_hop_en" ] && cfg80211tool "$ifname" ch_hop_en "$ch_hop_en"

    config_get ch_long_dur "$vif" ch_long_dur
    [ -n "$ch_long_dur" ] && cfg80211tool "$ifname" ch_long_dur "$ch_long_dur"

    config_get ch_nhop_dur "$vif" ch_nhop_dur
    [ -n "$ch_nhop_dur" ] && cfg80211tool "$ifname" ch_nhop_dur "$ch_nhop_dur"

    config_get ch_cntwn_dur "$vif" ch_cntwn_dur
    [ -n "$ch_cntwn_dur" ] && cfg80211tool "$ifname" ch_cntwn_dur "$ch_cntwn_dur"

    config_get ch_noise_th "$vif" ch_noise_th
    [ -n "$ch_noise_th" ] && cfg80211tool "$ifname" ch_noise_th "$ch_noise_th"

    config_get ch_cnt_th "$vif" ch_cnt_th
    [ -n "$ch_cnt_th" ] && cfg80211tool "$ifname" ch_cnt_th "$ch_cnt_th"

    config_get_bool scanchevent "$vif" scanchevent
    [ -n "$scanchevent" ] && cfg80211tool "$ifname" scanchevent "$scanchevent"

    config_get_bool send_add_ies "$vif" send_add_ies
    [ -n "$send_add_ies" ] && cfg80211tool "$ifname" send_add_ies "$send_add_ies"

    config_get_bool ext_ifu_acs "$vif" ext_ifu_acs
    [ -n "$ext_ifu_acs" ] && cfg80211tool "$ifname" ext_ifu_acs "$ext_ifu_acs"

    config_get_bool rrm "$vif" rrm
    [ -n "$rrm" ] && cfg80211tool "$ifname" rrm "$rrm"

    config_get_bool rrmslwin "$vif" rrmslwin
    [ -n "$rrmslwin" ] && cfg80211tool "$ifname" rrmslwin "$rrmslwin"

    config_get_bool rrmstats "$vif" rrmsstats
    [ -n "$rrmstats" ] && cfg80211tool "$ifname" rrmstats "$rrmstats"

    config_get rrmdbg "$vif" rrmdbg
    [ -n "$rrmdbg" ] && cfg80211tool "$ifname" rrmdbg "$rrmdbg"

    if [ "$model" != "X75" ] && [ "$ifname" == "ath2" -o "$ifname" == "ath22" -o "$ifname" == "ath25" ]; then
        if [ "$special_id" == "4A500000" ]; then
            iwpriv $ifname beacon_cid 392
        fi
        if [ "$special_id" == "43410000" ]; then
            iwpriv $ifname beacon_cid 124
        fi
	if [ "$special_id" == "41550000" ]; then
            iwpriv $ifname beacon_cid 36
        fi
    fi

    config_get acparams "$vif" acparams
    [ -n "$acparams" ] && cfg80211tool "$ifname" acparams $acparams

    config_get setwmmparams "$vif" setwmmparams
    [ -n "$setwmmparams" ] && cfg80211tool "$ifname" setwmmparams $setwmmparams

    config_get_bool qbssload "$vif" qbssload
    [ -n "$qbssload" ] && cfg80211tool "$ifname" qbssload "$qbssload"

    config_get_bool proxyarp "$vif" proxyarp
    [ -n "$proxyarp" ] && cfg80211tool "$ifname" proxyarp "$proxyarp"

    config_get_bool dgaf_disable "$vif" dgaf_disable
    [ -n "$dgaf_disable" ] && cfg80211tool "$ifname" dgaf_disable "$dgaf_disable"

    config_get setibssdfsparam "$vif" setibssdfsparam
    [ -n "$setibssdfsparam" ] && cfg80211tool "$ifname" setibssdfsparam "$setibssdfsparam"

    config_get startibssrssimon "$vif" startibssrssimon
    [ -n "$startibssrssimon" ] && cfg80211tool "$ifname" startibssrssimon "$startibssrssimon"

    config_get setibssrssihyst "$vif" setibssrssihyst
    [ -n "$setibssrssihyst" ] && cfg80211tool "$ifname" setibssrssihyst "$setibssrssihyst"

    config_get noIBSSCreate "$vif" noIBSSCreate
    [ -n "$noIBSSCreate" ] && cfg80211tool "$ifname" noIBSSCreate "$noIBSSCreate"

    config_get setibssrssiclass "$vif" setibssrssiclass
    [ -n "$setibssrssiclass" ] && cfg80211tool "$ifname" setibssrssiclass $setibssrssiclass

    config_get offchan_tx_test "$vif" offchan_tx_test
    [ -n "$offchan_tx_test" ] && cfg80211tool "$ifname" offchan_tx_test $offchan_tx_test

    handle_vow_dbg_cfg() {
            local value="$1"
            [ -n "$value" ] && cfg80211tool "$ifname" vow_dbg_cfg $value
    }

    config_list_foreach "$vif" vow_dbg_cfg handle_vow_dbg_cfg

    config_get_bool vow_dbg "$vif" vow_dbg
    [ -n "$vow_dbg" ] && cfg80211tool "$ifname" vow_dbg "$vow_dbg"

    handle_set_max_rate() {
            local value="$1"
            [ -n "$value" ] && wlanconfig "$ifname" set_max_rate $value
    }
    config_list_foreach "$vif" set_max_rate handle_set_max_rate

    config_get_bool implicitbf "$vif" implicitbf
    [ -n "$implicitbf" ] && cfg80211tool "$ifname" implicitbf "${implicitbf}"

    config_get_bool vhtsubfee "$vif" vhtsubfee
    [ -n "$vhtsubfee" ] && cfg80211tool "$ifname" vhtsubfee "${vhtsubfee}"

    config_get_bool vhtmubfee "$vif" vhtmubfee
    [ -n "$vhtmubfee" ] && cfg80211tool "$ifname" vhtmubfee "${vhtmubfee}"

    config_get_bool vhtsubfer "$vif" vhtsubfer
    [ -n "$vhtsubfer" ] && cfg80211tool "$ifname" vhtsubfer "${vhtsubfer}"

    config_get_bool vhtmubfer "$vif" vhtmubfer
    [ -n "$vhtmubfer" ] && cfg80211tool "$ifname" vhtmubfer "${vhtmubfer}"

    config_get he_subfee "$vif" he_subfee
    [ -n "$he_subfee" ] && cfg80211tool "$ifname" he_subfee "${he_subfee}"

    config_get he_subfer "$vif" he_subfer
    [ -n "$he_subfer" ] && cfg80211tool "$ifname" he_subfer "${he_subfer}"

    config_get he_mubfee "$vif" he_mubfee
    [ -n "$he_mubfee" ] && cfg80211tool "$ifname" he_mubfee "${he_mubfee}"

    config_get he_mubfer "$vif" he_mubfer
    [ -n "$he_mubfer" ] && cfg80211tool "$ifname" he_mubfer "${he_mubfer}"

    config_get vhtstscap "$vif" vhtstscap
    [ -n "$vhtstscap" ] && cfg80211tool "$ifname" vhtstscap "${vhtstscap}"

    config_get vhtsounddim "$vif" vhtsounddim
    [ -n "$vhtsounddim" ] && cfg80211tool "$ifname" vhtsounddim "${vhtsounddim}"

    config_get encap_type "$vif" encap_type
    [ -n "$encap_type" ] && cfg80211tool "$ifname" encap_type "${encap_type}"

    config_get decap_type "$vif" decap_type
    [ -n "$decap_type" ] && cfg80211tool "$ifname" decap_type "${decap_type}"

    config_get_bool rawsim_txagr "$vif" rawsim_txagr
    [ -n "$rawsim_txagr" ] && cfg80211tool "$ifname" rawsim_txagr "${rawsim_txagr}"

    config_get clr_rawsim_stats "$vif" clr_rawsim_stats
    [ -n "$clr_rawsim_stats" ] && cfg80211tool "$ifname" clr_rawsim_stats "${clr_rawsim_stats}"

    config_get_bool rawsim_debug "$vif" rawsim_debug
    [ -n "$rawsim_debug" ] && cfg80211tool "$ifname" rawsim_debug "${rawsim_debug}"

    config_get set_monrxfilter "$vif" set_monrxfilter
    [ -n "$set_monrxfilter" ] && cfg80211tool "$ifname" set_monrxfilter "${set_monrxfilter}"

    config_get neighbourfilter "$vif" neighbourfilter
    [ -n "$neighbourfilter" ] && cfg80211tool "$ifname" neighbourfilter "${neighbourfilter}"

    config_get athnewind "$vif" athnewind
    [ -n "$athnewind" ] && cfg80211tool "$ifname" athnewind "$athnewind"

    config_get osen "$vif" osen
    [ -n "$osen" ] && cfg80211tool "$ifname" osen "$osen"

    config_get son "$vif" son
    [ -n "$son" ] && cfg80211tool "$ifname" son "$son"

    config_get re_scalingfactor "$vif" re_scalingfactor
    [ -n "$re_scalingfactor" ] && cfg80211tool "$ifname" set_whc_sfactor "$re_scalingfactor"
        
    config_get_bool ap_isolation_enabled $device ap_isolation_enabled 0
    config_get_bool isolate "$vif" isolate 0

    if [ $ap_isolation_enabled -ne 0 ]; then
            [ "$mode" = "wrap" ] && isolate=1
    fi

    config_get_bool ctsprt_dtmbcn "$vif" ctsprt_dtmbcn
    [ -n "$ctsprt_dtmbcn" ] && cfg80211tool "$ifname" ctsprt_dtmbcn "${ctsprt_dtmbcn}"

    config_get assocwar160  "$vif" assocwar160
    [ -n "$assocwar160" ] && cfg80211tool "$ifname" assocwar160 "$assocwar160"

    config_get rawdwepind "$vif" rawdwepind
    [ -n "$rawdwepind" ] && cfg80211tool "$ifname" rawdwepind "$rawdwepind"

    config_get revsig160  "$vif" revsig160
    [ -n "$revsig160" ] && cfg80211tool "$ifname" revsig160 "$revsig160"
    

    config_get channel_block_list "$vif" channel_block_list
    [ -n "$channel_block_list" ] && wifitool "$ifname" block_acs_channel "$channel_block_list"

    if [ "$device" = "wifi2" -a "$country" != "ID" -a "$mode" = "ap" ]; then
            wifitool "$ifname" block_acs_channel "52,56,60,64,100,104,108,112,116,120,124,128,132,136,140,144,149,153,157,161,165"
    fi

    config_get rept_spl  "$vif" rept_spl
    [ -n "$rept_spl" ] && cfg80211tool "$ifname" rept_spl "$rept_spl"

    config_get cactimeout  "$vif" cactimeout
    [ -n "$cactimeout" ] && cfg80211tool "$ifname" set_cactimeout "$cactimeout"

    # Close 11ax mimo &&ulofdma
    [ "$vaptype" == "guest" ]||[ "$vaptype" == "lan" ]||[ "$vaptype" == "iot" ] &&{
        iwpriv "$ifname" he_ulmumimo 0
        wifitool "$ifname" setUnitTestCmd 0x47 2 29 1
        iwpriv "$ifname" he_ulofdma 0
    }

    local net_cfg 
    local bridge=
    net_cfg="$(find_net_config "$vif")"
    [ -z "$net_cfg" -o "$isolate" = 1 -a "$mode" = "wrap" ] || {
        [ -f /sys/class/net/${ifname}/parent ] &&  [ "$net_cfg" != "backhaul" ] && { \
        bridge="$(bridge_interface "$net_cfg")"
        config_set "$vif" bridge "$bridge"
        }
    }

       
        case "$mode" in
            ap|wrap|ap_monitor|ap_smart_monitor|mesh|ap_lp_iot|ap_guest)


                cfg80211tool "$ifname" ap_bridge "$((isolate^1))"

                config_get_bool l2tif "$vif" l2tif
                [ -n "$l2tif" ] && cfg80211tool "$ifname" l2tif "$l2tif"
            ;;

        esac

        
    create_process "$vif" "$mode" "$bridge" "$start_hostapd" "$start_wapid" &
    
    [ -z "$bridge" -o "$isolate" = 1 -a "$mode" = "wrap" ] || {
        [ -f /sys/class/net/${ifname}/parent ] && { \
                start_net "$ifname" "$net_cfg"
        }
    }    

    config_get set11NRates "$vif" set11NRates
    [ -n "$set11NRates" ] && cfg80211tool "$ifname" set11NRates "$set11NRates"

    # 256 QAM capability needs to be parsed first, since
    # vhtmcs enables/disable rate indices 8, 9 for 2G
    # only if vht_11ng is set or not
    config_get_bool vht_11ng "$vif" vht_11ng
    [ -n "$vht_11ng" ] && cfg80211tool "$ifname" vht_11ng "$vht_11ng"

    config_get_bool ngvhtintop "$vif" ngvhtintop
    [ -n "$ngvhtintop" ] && cfg80211tool "$ifname" 11ngvhtintop "$ngvhtintop"

    config_get vhtmcs "$vif" vhtmcs
    [ -n "$vhtmcs" ] && cfg80211tool "$ifname" vhtmcs "$vhtmcs"

    #support nawds
    config_get nawds_mode "$vif" nawds_mode
    [ -n "$nawds_mode" ] && wlanconfig "$ifname" nawds mode "${nawds_mode}"

    handle_nawds() {
            local value="$1"
            [ -n "$value" ] && wlanconfig "$ifname" nawds add-repeater $value
    }
    config_list_foreach "$vif" nawds_add_repeater handle_nawds

    handle_hmwds() {
            local value="$1"
            [ -n "$value" ] && wlanconfig "$ifname" hmwds add_addr $value
    }
    config_list_foreach "$vif" hmwds_add_addr handle_hmwds

    config_get nawds_override "$vif" nawds_override
    [ -n "$nawds_override" ] && wlanconfig "$ifname" nawds override "${nawds_override}"

    config_get nawds_defcaps "$vif" nawds_defcaps
    [ -n "$nawds_defcaps" ] && wlanconfig "$ifname" nawds defcaps "${nawds_defcaps}"

    handle_hmmc_add() {
            local value="$1"
            [ -n "$value" ] && wlanconfig "$ifname" hmmc add $value
    }
    config_list_foreach "$vif" hmmc_add handle_hmmc_add

    # TXPower settings only work if device is up already
    # while atheros hardware theoretically is capable of per-vif (even per-packet) txpower
    # adjustment it does not work with the current atheros hal/madwifi driver

    config_get vif_txpower "$vif" txpower
    # use vif_txpower (from wifi-iface) instead of txpower (from wifi-device) if
    # the latter doesn't exist
    txpower="${txpower:-$vif_txpower}"
    [ -z "$txpower" ] || iwconfig "$ifname" txpower "${txpower%%.*}"

    enable_rps_wifi=0
    if [ $(cfg80211tool "$device" get_rxchainmask | awk -F ':' '{ print $2 }') == 15 ]; then
        enable_rps_wifi=1
    fi    
    if [ $enable_rps_wifi == 1 ] && [ -f "/lib/update_system_params.sh" ]; then
            . /lib/update_system_params.sh
            enable_rps $ifname
    fi

    #share wifi1 process to cpu0,1,3
    #if [ "wifi1" = "$device" ]; then
    #        echo 3 > /sys/devices/virtual/net/${ifname}/queues/rx-0/rps_cpus
    #fi
    
}



up_all_vap() {
    local vlanid=3 gvlan=2
    local start_hostapd= start_wapid=
    #local brchanged=0
    tpdbg "up_all_vap" >/dev/console
    for dev in $DEVICES; do
        config_get dev_disabled "$dev" disabled   
        #[ "$dev_disabled" = "1" ] && continue
        for vif in $(config_get "$dev" vifs); do 
            if [ -d /sys/class/net/$vif ]; then
                local brname=
                config_get disabled "$vif" disabled
                net_cfg="$(find_net_config "$vif")"
                [ -n "$net_cfg" ] && [ "$net_cfg" != "backhaul" ] && brname="$(bridge_interface "$net_cfg")" 
                [ "$disabled" = "1" -o "$dev_disabled" = "1" ] && {
                    [ -d /sys/class/net/$vif/master ] && [ -n "$brname" ] && {
                        brctl delif $brname $vif
                        [ "$?" = "0" ] && brchanged=1
                    }
                    continue
                }
                
                local up=$(uci_get_state wireless.$vif.up)
                [ "$up" = "1" ] || {                          
                    config_get mode "$vif" mode
                    config_get enc "$vif" encryption "none" 
                    case "$enc" in
                        none)
                            # We start hostapd in open mode also
                            start_hostapd=1
                            ;;
                        mixed*|psk*|wpa*|8021x|ccmp)
                            start_hostapd=1
                            ;;
                        wapi*)
                            start_wapid=1
                            ;;
                    esac 
                 
                    [ -n "$brname" ] && config_set "$vif" bridge "$brname"    # hostapd.sh needs vif's bridge
                    create_process "$vif" "$mode" "$brname" "$start_hostapd" "$start_wapid" 
                 }
                 
                 ifconfig "$vif" up
                 set_wifi_up "$vif" "$vif"
             fi
        done
    done
    
    [ "$brchanged" = "1" ] && [ -f /etc/init.d/hyd ] && /etc/init.d/hyd restart
}


config_vap() {
    local vif="$1" action="$2" start_hostapd= start_wapid= hasvif=
    local net_cfg= brname=
    local mode phy disabled
    local special_id=$(getfirm SPECIAL_ID)
    local model=$(getfirm MODEL)

    [ -z "$vif" ] && return
    config_get mode "$vif" mode
    config_get phy "$vif" device
    config_get disabled "$vif" disabled 0
    [ -z "$mode" -o -z "phy" ] && return
    config_get dev_disabled "$phy" disabled 
 
    tpdbg "config_vap vif:$vif disabled:$disabled"
    [ -d /sys/class/net/$vif ] && hasvif="1"
    [ -n "$hasvif" ] && down_vap $vif
    [ "$disabled" = "1" ] && {
        return
    }
     #for bug 423583, switch to none encryption need to destroy and create vap
    #config_get enc "$vif" encryption "none" 
    #[ "$enc" = "none" ] && destroy_vap $vif && action="reload" 
    [ -z "$hasvif" -o "$action" = "reload" ] && create_vap "$vif" "$phy" "$mode" &>$STDOUT && return 0   

    create_maclist "$vif"

    config_get ifname "$vif" vapname
    
    config_get_bool isolate "$vif" isolate 0
    [ -n "$isolate" ] && cfg80211tool "$ifname" ap_bridge "$((isolate^1))"
    
    config_get_bool vhtsubfee "$vif" vhtsubfee
    [ -n "$vhtsubfee" ] && cfg80211tool "$ifname" vhtsubfee "${vhtsubfee}"

    config_get_bool vhtmubfee "$vif" vhtmubfee
    [ -n "$vhtmubfee" ] && cfg80211tool "$ifname" vhtmubfee "${vhtmubfee}"

    config_get_bool vhtsubfer "$vif" vhtsubfer
    [ -n "$vhtsubfer" ] && cfg80211tool "$ifname" vhtsubfer "${vhtsubfer}"

    config_get_bool vhtmubfer "$vif" vhtmubfer
    [ -n "$vhtmubfer" ] && cfg80211tool "$ifname" vhtmubfer "${vhtmubfer}" 
    
    config_get he_subfee "$vif" he_subfee
    [ -n "$he_subfee" ] && cfg80211tool "$ifname" he_subfee "${he_subfee}"

    config_get he_subfer "$vif" he_subfer
    [ -n "$he_subfer" ] && cfg80211tool "$ifname" he_subfer "${he_subfer}"

    config_get he_mubfee "$vif" he_mubfee
    [ -n "$he_mubfee" ] && cfg80211tool "$ifname" he_mubfee "${he_mubfee}"

    config_get he_mubfer "$vif" he_mubfer
    [ -n "$he_mubfer" ] && cfg80211tool "$ifname" he_mubfer "${he_mubfer}"

	config_get max_ppdu "$vif" max_ppdu 0
	[ "$max_ppdu" -gt 0 ] && wifitool "$ifname" setUnitTestCmd 0x47 2 2  "$max_ppdu"

    if [ "$model" != "X75" ] && [ "$ifname" == "ath2" -o "$ifname" == "ath22" -o "$ifname" == "ath25" ]; then
        if [ "$special_id" == "4A500000" ]; then
            iwpriv $ifname beacon_cid 392
        fi
        if [ "$special_id" == "43410000" ]; then
            iwpriv $ifname beacon_cid 124
        fi
	if [ "$special_id" == "41550000" ]; then
            iwpriv $ifname beacon_cid 36
        fi
    fi

    
    config_get ssid "$vif" ssid
    if [ -n "$ssid" ]; then
        iwconfig "$vif" essid on
        iwconfig "$vif" essid ${ssid:+-- }"$ssid"
    else
        iwconfig "$vif" essid off
    fi

    config_get_bool hidden "$vif" hidden 0
    cfg80211tool "$vif" hide_ssid "$hidden"
    
    #clear encryption
    #cfg80211tool "$vif" authmode 1
    #iwconfig "$vif" enc off
    #iwconfig "$vif" key off
    config_get_bool sae "$vif" sae
    config_get_bool owe "$vif" owe
    config_get suite_b "$vif" suite_b 0
    config_get_bool dpp "$vif" dpp

    if [ $suite_b -eq 192 ]
    then
        cat /sys/class/net/$device/ciphercaps | grep -i "gcmp-256"
        if [ $? -ne 0 ]
        then
            echo "enc:GCMP-256 is Not Supported on Radio" > /dev/console
            destroy_vap $ifname
            continue
        fi
    elif [ $suite_b -ne 0 ]
    then
        echo "$suite_b bit security level is not supported for SUITE-B" > /dev/console
        destroy_vap $ifname
        continue
    fi

    if [ "${dpp}" -eq 1 ]
    then
        config_get dpp_key "$vif" dpp_key 0
        if [ "${dpp_key}" -eq 0 ]
        then
            echo "DPP Key NULL" > /dev/console
            destroy_vap $ifname
            continue
        fi
    fi

    config_get enc "$vif" encryption "none"
    case "$enc" in
        none)
            start_hostapd=1
        ;;
        wep*)
            case "$enc" in
                *mixed*)  cfg80211tool "$vif" authmode 4;;
                *shared*) cfg80211tool "$vif" authmode 2;;
                *)        cfg80211tool "$vif" authmode 1;;
            esac
            for idx in 1 2 3 4; do
                config_get key "$vif" "key${idx}"
                iwconfig "$vif" enc "[$idx]" "${key:-off}"
            done
            config_get key "$vif" key
            key="${key:-1}"
            case "$key" in
                [1234]) iwconfig "$vif" enc "[$key]";;
                *) iwconfig "$vif" enc "$key";;
            esac
        ;;
        mixed*|psk*|wpa*|8021x)
            start_hostapd=1
        ;;
        wapi*)
            start_wapid=1
        ;;        
        #Needed ccmp*|gcmp* check for SAE OWE auth types
        ccmp*|gcmp*)
            flag=0
            start_hostapd=1
            config_get key "$vif" key
            config_get sae_password "$vif" sae_password
            if [ $sae -eq 1 ]
            then
                if [ -z "$sae_password" ] && [ -z "$key" ]
                then
                    echo "key/sae_password are NULL" > /dev/console
                    destroy_vap $ifname
                    continue
                fi
            fi
            if [ $owe -eq 1 ]
            then
                if [ "$mode" = "ap" ]
                then
                    check_owe_groups() {
                        local owe_groups=$(echo $1 | tr "," " ")
                        for owe_group_value in $owe_groups
                        do
                            if [ $owe_group_value -ne 19 ] && [ $owe_group_value -ne 20 ] && [ $owe_group_value -ne 21 ]
                            then
                                echo "Invalid owe_group: $owe_group_value" > /dev/console
                                destroy_vap $ifname
                                flag=1
                                break
                            fi
                        done
                    }
                    config_list_foreach "$vif" owe_groups check_owe_groups
                elif [ "$mode" = "sta" ]
                then
                    config_get owe_group "$vif" owe_group
                    if [ $owe_group && ${#owe_group} -ne 2 ]
                    then
                        echo "Invalid owe_group: $owe_group" > /dev/console
                        destroy_vap $ifname
                        flag=1
                        break;
                    fi
                fi

                if [ $flag -eq 1 ]
                then
                    continue
                fi
            fi
        ;;
    esac
      
    if [ "$mode" == "sta" ]; then
            config_get addr "$vif" bssid "any"
            addr=${addr//-/:}
            iwconfig "$vif" ap "$addr"    
    fi
    
    [ "$dev_disabled" = "1" ] && {
        return
    }
       
    net_cfg="$(find_net_config "$vif")"
    [ -z "$net_cfg" ] || brname="$(bridge_interface "$net_cfg")"
    #[ -z "$brname" ] && brname="br-$net_cfg"
    config_set "$vif" bridge "$brname"    # hostapd.sh needs vif's bridge
    create_process "$vif" "$mode" "$brname" "$start_hostapd" "$start_wapid" &
}

reroam_vap() {
    local vif="$1"
    wpa_supplicant_roam_vif "$vif" nl80211
}

config_country() {
    local model=$(getfirm MODEL)

    config_get blockdfslist "$1" blockdfslist
    [ -n "$blockdfslist" ] && cfg80211tool "$phy" blockdfslist "$blockdfslist"

    config_get country "$1" country US
    case "$country" in
        [0-9]*)
            cfg80211tool "$phy" setCountryID "$country"
        ;;
        *)
            if [ "$model" != "X75" -a "$phy" == "wifi1" ] && [ "$country" == "JP" -o "$country" == "CA" ]
            then
                [ -n "$country" ] && cfg80211tool "$phy" setCountry "US"
            elif [ "$model" != "X75" -a "$phy" == "wifi1" -a "$country" == "AU" ]
            then
                [ -n "$country" ] && cfg80211tool "$phy" setCountry "DE"
            else
                [ -n "$country" ] && cfg80211tool "$phy" setCountry "$country"
            fi
        ;;
    esac   
}

config_vap_mode() {
    local cfg cfgs="rts frag chwidth disablecoext vht_11ng"
    local device="$1" vif="$2" mode="$3" chan="$4" txpower="$5"
    local hwmode
    local factorymode
    local currmode
    config_load wifi
    config_get factorymode ap factorymode '0'
    for cfg in $cfgs; do config_get "$cfg" "$vif" "$cfg"; done   
    
    # get current mode and set to vap, to flush prev_des_mode parameter in ieee80211_ucfg_set_phymode()
    # prev_des_mode parameter is used to check current and new mode are same or not, 
    # if same, driver won't Restart all the vaps and cfg80211tool athX mode command won't take effect
    currmode=$(cfg80211tool "$vif" get_mode | awk -F':' '{print $2}')
    cfg80211tool "$vif" mode "$currmode"
    case "$mode" in
    # The parsing stops at the first match so we need to make sure
    # these are in the right orders (most generic at the end)
            *ng:HT20) hwmode=11NGHT20;;
            *ng:HT40-) hwmode=11NGHT40MINUS;;
            *ng:HT40+) hwmode=11NGHT40PLUS;;
            *ng:HT40) hwmode=11NGHT40;;
            *ng:*) hwmode=11NGHT20;;
            *na:HT20) hwmode=11NAHT20;;
            *na:HT40-) hwmode=11NAHT40MINUS;;
            *na:HT40+) hwmode=11NAHT40PLUS;;
            *na:HT40) hwmode=11NAHT40;;
            *na:*) hwmode=11NAHT40;;
            *ac:HT20) hwmode=11ACVHT20;;
            *ac:HT40+) hwmode=11ACVHT40PLUS;;
            *ac:HT40-) hwmode=11ACVHT40MINUS;;
            *ac:HT40) hwmode=11ACVHT40;;
            *ac:HT80) hwmode=11ACVHT80;;
            *ac:HT160) hwmode=11ACVHT160;;
            *ac:HT80_80) hwmode=11ACVHT80_80;;
            *ac:*) hwmode=11ACVHT80
                if [ -f /sys/class/net/$device/5g_maxchwidth ]; then
                    maxchwidth="$(cat /sys/class/net/$device/5g_maxchwidth)"
                [ -n "$maxchwidth" ] && hwmode=11ACVHT$maxchwidth
                fi
                            if [ "$mode" == "sta" ]; then
                                cat /sys/class/net/$device/hwmodes | grep  "11AC_VHT80_80"
                if [ $? -eq 0 ]; then
                        hwmode=11ACVHT80_80
                fi
                fi;;
            *axg:HT20) hwmode=11GHE20;;
			*axg:HT40-) hwmode=11GHE40MINUS;;
			*axg:HT40+) hwmode=11GHE40PLUS;;
			*axg:HT40) hwmode=11GHE40;;
			*axg:*) hwmode=11GHE20;;
			*axa:HT20) hwmode=11AHE20;;
			*axa:HT40+) hwmode=11AHE40PLUS;;
			*axa:HT40-) hwmode=11AHE40MINUS;;
			*axa:HT40) hwmode=11AHE40;;
			*axa:HT80) hwmode=11AHE80;;
			*axa:HT160) hwmode=11AHE160;;
			*axa:HT80_80) hwmode=11AHE80_80;;
			*axa:*) hwmode=11AHE80
				if [ -f /sys/class/net/$device/5g_maxchwidth ]; then
					maxchwidth="$(cat /sys/class/net/$device/5g_maxchwidth)"
					[ -n "$maxchwidth" ] && hwmode=11AHE$maxchwidth
				fi
				if [ "$mode" == "sta" ]; then
					cat /sys/class/net/$device/hwmodes | grep  "11AXA_HE80_80"
					if [ $? -eq 0 ]; then
						hwmode=11AHE80_80
					fi
				fi;;
            *b:*) hwmode=11B;;
            *bg:*) hwmode=11G;;
            *g:*) hwmode=11G; pureg=1;;
            *a:*) hwmode=11A;;
            *) hwmode=AUTO;;
    esac
    #if [ "$factorymode" = 1 ]; then
        cfg80211tool "$vif" mode "$hwmode"
    #fi

    [ -n "$vht_11ng" ] && cfg80211tool "$vif" vht_11ng "$vht_11ng"
    [ -n "$disablecoext" ] && config_disablecoext "$vif" "${disablecoext}"    
    [ -n "$chwidth" ] && cfg80211tool "$vif" chwidth "$chwidth"
    [ -n "$frag" ] && iwconfig "$vif" frag "${frag%%.*}"
    #[ -n "$rts" ] && iwconfig "$vif" rts "${rts%%.*}"
    [ -n "$chan" ] && config_channel "$vif" "$chan"
    [ -n "$txpower" ] && iwconfig "$vif" txpower "$txpower"
}

config_vap_quick_mode() {
    local device="$1" vif="$2" mode="$3"
    local hwmode
    
    case "$mode" in
    # The parsing stops at the first match so we need to make sure
    # these are in the right orders (most generic at the end)
            *ng:HT20) hwmode=11NGHT20;;
            *ng:HT40-) hwmode=11NGHT40MINUS;;
            *ng:HT40+) hwmode=11NGHT40PLUS;;
            *ng:HT40) hwmode=11NGHT40;;
            *ng:*) hwmode=11NGHT20;;
            *na:HT20) hwmode=11NAHT20;;
            *na:HT40-) hwmode=11NAHT40MINUS;;
            *na:HT40+) hwmode=11NAHT40PLUS;;
            *na:HT40) hwmode=11NAHT40;;
            *na:*) hwmode=11NAHT40;;
            *ac:HT20) hwmode=11ACVHT20;;
            *ac:HT40+) hwmode=11ACVHT40PLUS;;
            *ac:HT40-) hwmode=11ACVHT40MINUS;;
            *ac:HT40) hwmode=11ACVHT40;;
            *ac:HT80) hwmode=11ACVHT80;;
            *ac:HT160) hwmode=11ACVHT160;;
            *ac:HT80_80) hwmode=11ACVHT80_80;;
            *ac:*) hwmode=11ACVHT80
                if [ -f /sys/class/net/$device/5g_maxchwidth ]; then
                    maxchwidth="$(cat /sys/class/net/$device/5g_maxchwidth)"
                [ -n "$maxchwidth" ] && hwmode=11ACVHT$maxchwidth
                fi
                            if [ "$mode" == "sta" ]; then
                                cat /sys/class/net/$device/hwmodes | grep  "11AC_VHT80_80"
                if [ $? -eq 0 ]; then
                        hwmode=11ACVHT80_80
                fi
                fi;;
            *axg:HT20) hwmode=11GHE20;;
			*axg:HT40-) hwmode=11GHE40MINUS;;
			*axg:HT40+) hwmode=11GHE40PLUS;;
			*axg:HT40) hwmode=11GHE40;;
			*axg:*) hwmode=11GHE20;;
			*axa:HT20) hwmode=11AHE20;;
			*axa:HT40+) hwmode=11AHE40PLUS;;
			*axa:HT40-) hwmode=11AHE40MINUS;;
			*axa:HT40) hwmode=11AHE40;;
			*axa:HT80) hwmode=11AHE80;;
			*axa:HT160) hwmode=11AHE160;;
			*axa:HT80_80) hwmode=11AHE80_80;;
			*axa:*) hwmode=11AHE80
				if [ -f /sys/class/net/$device/5g_maxchwidth ]; then
					maxchwidth="$(cat /sys/class/net/$device/5g_maxchwidth)"
					[ -n "$maxchwidth" ] && hwmode=11AHE$maxchwidth
				fi
				if [ "$mode" == "sta" ]; then
					cat /sys/class/net/$device/hwmodes | grep  "11AXA_HE80_80"
					if [ $? -eq 0 ]; then
						hwmode=11AHE80_80
					fi
				fi;;
            *b:*) hwmode=11B;;
            *bg:*) hwmode=11G;;
            *g:*) hwmode=11G; pureg=1;;
            *a:*) hwmode=11A;;
            *) hwmode=AUTO;;
    esac
    cfg80211tool "$vif" mode "$hwmode"

    local enable_ht160
    config_load wifi
    config_get enable_ht160 ap enable_ht160
    local sid=$(getfirm SPECIAL_ID)
    local role=$(cat /tmp/group-info)
    local model=$(getfirm MODEL)
    local disable_5g2_ht160
    [ -n "$role" ] && role=${role:9:2}

    config_get disable_5g2_ht160 ap disable_5g2_ht160 '0'
    #for country CA 5G
    #when 160M, select band1
    #when 80M,  select band4
    if [ "$sid" == "43410000" ] && [ "$device" == "wifi2" ] && [ "$role" == "AP" ]; then
	if [ "$enable_ht160" == "0" ]; then
	    wifitool ath1 block_acs_channel 0
	    wifitool ath1 block_acs_channel "36,40,44,48,52,56,60,64,165"
	    cfg80211tool ath1 channel 0 5g

	else
	    wifitool ath1 block_acs_channel 0
	    wifitool ath1 block_acs_channel "36,52,56,60,64,149,153,157,161,165"
	    cfg80211tool ath1 channel 0 5g
	fi
    fi

    # for 5G2 networking with device(as X90) only support 5G2 band4
    if [ "$model" == "X75" ] && [ "$device" == "wifi1" ] && [ "$role" == "AP" ]; then
	if [ "$disable_5g2_ht160" == "1" ]; then
	    wifitool ath22 block_acs_channel 0
	    wifitool ath22 block_acs_channel "36,40,44,48,52,56,60,64,100,104,108,112,116,120,124,128,132,136,140,144,165"
	    cfg80211tool ath22 channel 0 5g

	else
	    wifitool ath22 block_acs_channel 0
	    wifitool ath22 block_acs_channel "36,40,44,48,52,56,60,64"
	    cfg80211tool ath22 channel 0 5g
	fi
    fi
}

wifi_quick_mode() {
    tpdbg "wifi_quick_mode:$1"
    local dev vif
    local hwmode htmode channel txpower
    for dev in $1; do
        local vifs=""
		for vif in $(config_get "$dev" vifs); do 
            [ -d /sys/class/net/$vif ] && append vifs "$vif"
        done;
        config_get hwmode "$dev" hwmode auto
        config_get htmode "$dev" htmode auto
        for vif in $vifs; do config_vap_quick_mode "$dev" "$vif" "$hwmode:$htmode"&>$STDOUT; done
    done;
}

wifi_mode() {
    tpdbg "wifi_mode:$1" 
    local dev vif
    local mode hwmode htmode channel txpower rCACEn
    local ht160_no_zerowaitDFS
    ht160_no_zerowaitDFS=$(uci get profile.@wireless[0].ht160_no_zerowaitDFS -c /etc/profile.d)
    [ -z "$ht160_no_zerowaitDFS" ] && ht160_no_zerowaitDFS=1
    for dev in $1; do
        config_get disabled "$dev" disabled 0
        if [ "$disabled" = "1" ]; then
            for vif in $(config_get "$dev" vifs); do 
                [ -d /sys/class/net/$vif ]  && down_vap "$vif" &>$STDOUT
            done;
            continue
        fi

        #if [ "$ht160_no_zerowaitDFS" != 1 ]; then
            #config_get rCACEn "$dev" rCACEn
            #[ -n "$rCACEn" ] && cfg80211tool "$dev" rCACEn "$rCACEn" &>$STDOUT
        #fi
        local vifs=""
        for vif in $(config_get "$dev" vifs); do 
            [ -d /sys/class/net/$vif ] && append vifs "$vif"
            config_get mode "$vif" mode
            #wifi mode changed, reload hostapd/wpa_supplicant configure for both ap and sta
            if [ "$mode" = "sta" ]; then
                down_vap "$vif" &>$STDOUT
            fi
        done;

        config_get hwmode "$dev" hwmode auto
        config_get htmode "$dev" htmode auto
        config_get channel "$dev" channel 0
        config_get txpower "$dev" txpower
        [ -n "$2" -o "$1" = "country" ] && config_country "$dev" &>$STDOUT
        for vif in $vifs; do config_vap_mode "$dev" "$vif" "$hwmode:$htmode" "$channel" "$txpower" &>$STDOUT; done
        [ -n "$tpscale" ] && cfg80211tool "$dev" tpscale "$tpscale" &>$STDOUT

    done;
}


__wifi_disconnect_vap() {
    local vap=$1
    local mac
    local macfilter_sec
    tpdbg "disconnect_vap: $vap" 
	config_get macfilter_sec "$vap" macfilter_sec
    [ -n "$macfilter_sec" ] && {

        #flush vap
        cfg80211tool $vap maccmd_sec 3
        #while list
        cfg80211tool $vap maccmd_sec 1

        for mac in $(/usr/sbin/wlanconfig $vap list | grep -v ADDR | awk '{print $1}' | grep "\(..[:-]\)\{5\}.." ); do
            cfg80211tool $vap kickmac $mac
            tpdbg "disconnect_mac: $mac"
        done

    }

}


wifi_vap() {
    tpdbg "wifi_vap:$1" 
    local device vifs disabled dev_disabled dev_disabled_all
	#get maclist_sec from blacklist.
	config_load blacklist
	maclist_sec=""
	config_foreach getmaclist_sec client 
	
    for vap in $1; do
        config_get device "$vap" device
        config_get vifs "$device" vifs
        config_get disabled "$vap" disabled
        #[ "$disabled" = "1" ] && down_vap "$vap" && continue
        if [ "$disabled" = "1" ]; then
            tpdbg "vap disable"
            __wifi_disconnect_vap "$vap"
            down_vap "$vap" 
            continue
        fi
        #for vif in $vifs; do ifconfig "$vif" down &>$STDOUT; done
        config_vap "$vap" &>$STDOUT
    done
}

wifi_reroam() {
    tpdbg "wifi_reroaming:$1"
    local wifi_cmd
    wifi_cmd="$(wifi_config_inspect)"
    [ -n "$wifi_cmd" ] && {
        tpdbg "wifi config change(is different from /var/state/wifi). wifi_cmd:$wifi_cmd" >/dev/console
    }
    for vap in $1; do
        reroam_vap "$vap"
    done
}


wifi_update() {
    local action="${1//,/ }"
    local device="${2//,/ }"
    local vap="${3//,/ }"

    #action=${1%% *} && action=${action//,/ }
    #device=${1#* } && device=${device%% *} && device=${device//,/ } 
    #vap=${1##* } && vap=${vap//,/ }
    
    brchanged=0
    
    for cmd in $action; do
        if [ "$cmd" == "vap" ]; then
            [ -z "$vap" ] && vap=$device
            wifi_$cmd "$vap"
        else
            wifi_$cmd "$device"       
        fi
    done

    if [ "$cmd" != "quick_mode" ]; then
        up_all_vap &>$STDOUT
    fi
}
