#!/bin/sh
#
#
#
wan_detect_mode="$(uci get wanDetect.settings.mode)"
if [ "$wan_detect_mode" = "test1" ]; then
	factoryLanMac=$(getfirm MAC)
else
	factoryLanMac="00:0A:EB:AB:25:00"
fi
mainssid=""
mainssid_6g=""
guestssid=""
guestssid_6g=""
iotssid=""
bkssid=""
mainkey=""
mainkey_6g=""
guestkey=""
guestkey_6g=""
iotkey=""
bkkey=""
cfgssid=""
cfgkey=""
dftssid=""
dftkey=""
stassid=""
stakey=""

__wifi_get_defaultmac() {
	rm -f /tmp/default-mac >/dev/null 2>&1
        nvrammanager -r /tmp/default-mac -p default-mac >/dev/null 2>&1
        if [ -s "/tmp/default-mac" ];then
                echo $(grep 'MAC'  /tmp/default-mac | cut -d : -f 2-)
        else
                echo  $factoryLanMac
        fi
}

wifi_get_default_suffix(){
    local mac=""
	mac="$(__wifi_get_defaultmac)"
    echo $(echo $mac | tail -c 6 | sed 's/[- ]//g')
}

wifi_init_wifi_mac() {
	local mac=""

	config_load wifi
	mac="$(__wifi_get_defaultmac)"
	mac=${mac//-/:}
	mac=$(lua /usr/sbin/wifimac $mac)
	mac=$(lua /usr/sbin/wifimac $mac)
	mac="$(echo $mac | tr 'a-f' 'A-F')"
	uci_toggle_state wifi radio_2g bssid $mac

	#generate 5G mac
	mac=$(lua /usr/sbin/wifimac $mac)
	mac="$(echo $mac | tr 'a-f' 'A-F')"
	uci_toggle_state wifi radio_5g bssid $mac

    #generate 6G mac
    mac=$(lua /usr/sbin/wifimac $mac)
    mac="$(echo $mac | tr 'a-f' 'A-F')"
    uci_toggle_state wifi radio_6g bssid $mac

	uci_commit wifi
}

WIFICOMMON_DEBUG=1
WIFICOMMON_DEBUG_LEVEL=6

wificommon_echo() {
    if [ "$WIFICOMMON_DEBUG" -gt 0 ]; then
        logger -p $WIFICOMMON_DEBUG_LEVEL "wificommon(repacd): $1"
    fi
}

__wifi_config_wireless_vap() {
	local section=$1
	local apenable=$2
	local staenable_2g=$3
    local staenable_5g=$4	
	local aphidessid=$5
	local apencry=$6
	local guestenable=$7
	local guestencry=$8
	local rootapbssid_2g=$9
	local rootapbssid_5g=$10
	local bkhaulenable=$11
	local bkhaulencry=$12
	local bkhaulhidessid=$13
    local cfgenable=$14
    local cfgencry=$15
    local cfghidessid=$16
    local dftenable=$17
    local dftencry=$18
    local dfthidessid=$19
    local staencry=$20
    local factory_mode=$21
    local support11r=$22
    local enable11r_host=$23
    local enable11r_guest=$24
    local apenable_2g=$25
    local apenable_5g=$26
    local guestenable_2g=$27
    local guestenable_5g=$28
    local enablebf=$29
    local supportwpa3=$30
    local enablewpa3_host=$31
    local enablewpa3_guest=$32
    local enablewpa3_backhaul=$33
    local enablewpa3_config=$34
    local host_enc_type=$35
    local guest_enc_type=$36
    local host_isolate=$37
    local staenable_6g=$38
    local rootapbssid_6g=$39
    local apenable_6g=$40
    local guestenable_6g=$41
	local apencry_6g=$42
	local host_enc_type_6g=$43
	local guestencry_6g=$44
	local guest_enc_type_6g=$45
	local aphidessid_6g=$46
	local iotenable=$47
	local iotencry=$48
	local iot_enc_type=$49
	local iotenable_2g=$50
	local iotenable_5g=$51
    local enableowe_host enableowe_guest
	local mode vaptype network suffix tmpssid
    local owe_trans_ifname
	local vap_device device_band
	config_get vap_device "$section" device "wifi0"
	config_get device_band "$vap_device" band "0"

    config_get mode "$section" mode "ap"
    config_get vaptype "$section" type "lan"
    config_get owe_transition_ifname "$section" owe_transition_ifname

    if [ "$supportwpa3" = "yes" ]; then
        if [ "$enablewpa3_host" = "1" ]; then
            if [ "$apencry" = "0" ]; then
                enableowe_host="1"
                #wificommon_echo "Host OWE mode enabled"
            #else
                #wificommon_echo "Host WPA3 mode enabled"
            fi
        fi
        if [ "$enablewpa3_guest" = "1" ]; then
            if [ "$guestenable" = "1" ]; then
                if [ "$guestencry" = "0" ]; then
                    enableowe_guest="1"
                    #wificommon_echo "Guest OWE mode enabled"
                #else
                    #wificommon_echo "Guest WPA3 mode enabled"
                fi
            fi
        fi
    fi
    
    if [ "$vaptype" = "backhaul" -a "$mode" = "ap" ]; then
        uci_set wireless $section rept_spl 0
        if [ "$bkhaulenable" = 1 ] ; then
            uci_set wireless $section disabled 0
        else
            uci_set wireless $section disabled 1
        fi
        
        if [ "$bkssid" = "none" ]; then
            uci_set wireless $section ssid ""        
        else
            uci_set wireless $section ssid "$bkssid"
        fi
        uci_set wireless $section hidden $bkhaulhidessid
        if [ "$bkhaulencry" = "0" ]; then
            uci_set wireless $section encryption "none"
            if [ "$supportwpa3" = "yes" ]; then
                uci_set wireless $section sae
                uci_set wireless $section ieee80211w
            fi
        else
			if [ "$device_band" = "3" ]; then
				#6G backhaul use wpa3
				uci_set wireless $section encryption "ccmp"
				uci_set wireless $section key "$bkkey"
				uci_set wireless $section sae "1"
				uci_set wireless $section ieee80211w "2"
				uci delete wireless.$section.sae_password
				uci add_list wireless.$section.sae_password="$bkkey"
			else
            uci_set wireless $section encryption "psk2+ccmp"
            uci_set wireless $section key "$bkkey"
            if [ "$supportwpa3" = "yes" ]; then
                if [ "$enablewpa3_backhaul" = "1" ]; then
                    uci_set wireless $section sae $enablewpa3_backhaul
                    uci_set wireless $section ieee80211w "1"
                else
                    uci_set wireless $section sae
                    uci_set wireless $section ieee80211w
                fi
                #uci_set wireless $section sae "$enablewpa3"
                #if [ "$enablewpa3" = "1" ]; then
                #    uci_set wireless $section ieee80211w "1"
                #else
                #    uci_set wireless $section ieee80211w
                #fi
            fi
			fi
        fi
        
        uci_set wireless $section sko_max_xretries "0"
    elif [ "$vaptype" = "backhaul" -a "$mode" = "sta" ]; then
        config_get device $section device
        if [ "$device" = "wifi0" ]; then
            if [ "$staenable_2g" = 1 ]; then
                uci_set wireless $section disabled 0              
            else
                uci_set wireless $section disabled 1
            fi                
            if [ "$rootapbssid_2g" = "none" ]; then
                uci_set wireless $section bssid ""              
            else
                uci_set wireless $section bssid "$rootapbssid_2g"
            fi
        elif [ "$device" = "wifi2" ]; then
            if [ "$staenable_5g" = 1 ]; then
                uci_set wireless $section disabled 0              
            else
                uci_set wireless $section disabled 1
            fi             
            if [ "$rootapbssid_5g" = "none" ]; then
                uci_set wireless $section bssid ""              
            else
                uci_set wireless $section bssid "$rootapbssid_5g"
            fi          
        elif [ "$device" = "wifi1" ]; then
            if [ "$staenable_6g" = 1 ]; then
                uci_set wireless $section disabled 0
            else
                uci_set wireless $section disabled 1
            fi
            if [ "$rootapbssid_6g" = "none" ]; then
                uci_set wireless $section bssid ""
            else
                uci_set wireless $section bssid "$rootapbssid_6g"
            fi
        fi    
        
        if [ "$stassid" = "none" ]; then
            uci_set wireless $section ssid ""        
        else
            uci_set wireless $section ssid "$stassid"
        fi
        if [ "$staencry" = "0" ]; then
            uci_set wireless $section encryption "none"
            if [ "$supportwpa3" = "yes" ]; then
                uci_set wireless $section sae
                uci_set wireless $section ieee80211w
            fi
        else
			if [ "$device_band" = "3" ]; then
				#6G backhaul use wpa3
				uci_set wireless $section encryption "ccmp"
				uci_set wireless $section key "$stakey"
				uci_set wireless $section sae "1"
				uci_set wireless $section ieee80211w "2"
				uci delete wireless.$section.sae_password
				uci add_list wireless.$section.sae_password="$stakey"
			else
            uci_set wireless $section encryption "psk2+ccmp"
            uci_set wireless $section key "$stakey"
            if [ "$supportwpa3" = "yes" ]; then
                if [ "$enablewpa3_backhaul" = "1" ]; then
                    uci_set wireless $section sae $enablewpa3_backhaul
                    uci_set wireless $section ieee80211w "1"
                else
                    uci_set wireless $section sae
                    uci_set wireless $section ieee80211w
                fi
                #uci_set wireless $section sae "$enablewpa3"
                #if [ "$enablewpa3" = "1" ]; then
                #    uci_set wireless $section ieee80211w "1"
                #else
                #    uci_set wireless $section ieee80211w
                #fi
            fi
			fi
        fi        
    elif [ "$mode" = "ap" -a "$vaptype" = "lan" ]; then
        config_get device $section device
		if [ "$apenable" = 1 -a "$mode" = "ap" ] ; then
            if [ "$device" = "wifi0" ]; then
                if [ "$apenable_2g" = 0 ]; then
                    wificommon_echo "ap disabled 2g" 
                    uci_set wireless $section disabled 1
                else 
                    wificommon_echo "ap enabled 2g" 
                    uci_set wireless $section disabled 0
                fi
            elif [ "$device" = "wifi2" ]; then
                if [ "$apenable_5g" = 0 ]; then
                    wificommon_echo "ap disabled 5g" 
                    uci_set wireless $section disabled 1
                else 
                    wificommon_echo "ap enabled 5g" 
                    uci_set wireless $section disabled 0
                fi
            elif [ "$device" = "wifi1" ]; then
                if [ "$apenable_6g" = 0 ]; then
                    wificommon_echo "ap disabled 6g"
                    uci_set wireless $section disabled 1
                else 
                    wificommon_echo "ap enabled 6g"
                    uci_set wireless $section disabled 0
                fi
            fi
		else
            wificommon_echo "ap disabled " 
			uci_set wireless $section disabled 1
		fi
		
		if [ "$factorymode" = 1 ]; then
			if [ "$device" = "wifi0" ]; then 
				suffix="_2G"
			elif [ "$device" = "wifi2" ]; then
				suffix="_5G"
			elif [ "$device" = "wifi1" ]; then
				suffix="_6G"
			fi
			tmpssid="$mainssid""$suffix"
			uci_set wireless $section ssid "$tmpssid"
		else
			uci_set wireless $section ssid "$mainssid"
		fi
		if [ "$device_band" = "3" ]; then
			uci_set wireless $section hidden $aphidessid_6g
		else
		uci_set wireless $section hidden $aphidessid
		fi

		if [ "$device_band" = "3" ]; then
			#6G band
			uci_set wireless $section ssid "$mainssid_6g"
			uci_set wireless $section encryption "ccmp"
			uci_set wireless $section ieee80211w "2"
            uci delete wireless.$section.owe
            uci delete wireless.$section.key
            uci delete wireless.$section.sae
            uci delete wireless.$section.sae_password
			if [ "$apencry_6g" = "0" ]; then
				uci_set wireless $section owe "1"
			else
				if [ "$host_enc_type_6g" = "wpa3" ]; then
					uci_set wireless $section key "$mainkey_6g"
					uci_set wireless $section sae "1"
					uci add_list wireless.$section.sae_password="$mainkey_6g"
				else
					wificommon_echo "ap 6G only encrypt type support wpa3"
				fi
			fi
		else
		if [ "$apencry" = "0" ]; then
			uci_set wireless $section encryption "none"
            if [ "$supportwpa3" = "yes" ]; then
                uci_set wireless $section ieee80211w
                uci_set wireless $section sae
                if [ "$enableowe_host" != "1" ]; then
                    uci_set wireless $section owe_transition_ifname
                fi
            fi
		else
			uci_set wireless $section key "$mainkey"
            if [ "$supportwpa3" = "yes" ]; then
                uci_set wireless $section sae "$enablewpa3_host"
                uci_set wireless $section owe_transition_ifname
                if [ "$enablewpa3_host" = "1" ]; then
                    if [ "$host_enc_type" = "wpa3" ]; then
                        uci_set wireless $section encryption "ccmp"
                        uci_set wireless $section ieee80211w "2"
                    else
                        uci_set wireless $section encryption "psk2+ccmp"
                        uci_set wireless $section ieee80211w "1"
                    fi
                else
                    uci_set wireless $section ieee80211w
                    case $host_enc_type in
                    "wpa2")
                        uci_set wireless $section encryption "psk2+ccmp";;
                    "wpa2+wpa")
                        uci_set wireless $section encryption "psk-mixed/ccmp+tkip";;
                    "none")
                        uci_set wireless $section encryption "none";;
                    *)
                        wificommon_echo "unsupported enc type $host_enc_type, set to default"
                        uci_set wireless $section encryption "psk2+ccmp"
                    esac
                fi
            else
                case $host_enc_type in
                "wpa2")
                    uci_set wireless $section encryption "psk2+ccmp";;
                "wpa2+wpa")
                    uci_set wireless $section encryption "psk-mixed/ccmp+tkip";;
                "none")
                    uci_set wireless $section encryption "none";;
                *)
                    wificommon_echo "unsupported enc type $host_enc_type, set to default"
                    uci_set wireless $section encryption "psk2+ccmp"
                esac
            fi
		fi
		# if wireless.ap.ieee80211r does not exist, it means that :
        # there is no wireless.ap.ieee80211r in the old version,but it is available in the new version.
        # So, if device supports ieee80211r, we need to configure these below.
        config_get wireless_11r "$section" ieee80211r 
        if [ -z "$wireless_11r" ]; then
            if [ "$support11r" = "yes" ]; then
                uci_set wireless $section mobility_domain "5348"
                uci_set wireless $section nasid "r0kh.tp-link.com"
                uci_set wireless $section r0_key_lifetime "10000"
                uci_set wireless $section reassociation_deadline "1000"
                uci_set wireless $section pmk_r1_push "0"
                uci_set wireless $section ft_over_ds "0"
                uci_set wireless $section ft_resource_req_supp "1"
                uci_set wireless $section ft_psk_generate_local "1"            			
            fi
        fi
        if [ "$support11r" = "yes" ]; then
            uci_set wireless $section ieee80211r $enable11r_host
        else
            uci_set wifi ap ieee80211r 0
            uci_set wifi guest ieee80211r 0 
            uci_set wireless $section ieee80211r '0'
            uci_commit wifi
        fi

        if [ -n "$enablebf" ]; then
            if [ "$enablebf" = '1' ]; then
                uci_set wireless $section vhtsubfer '1'
                uci_set wireless $section vhtmubfer '1'
                uci_set wireless $section vhtsubfee '1'
                uci_set wireless $section vhtmubfee '1'
                uci_set wireless $section he_subfer '1'
                uci_set wireless $section he_mubfer '1'
                uci_set wireless $section he_subfee '1'
                uci_set wireless $section he_mubfee '1'
            else
                uci_set wireless $section vhtsubfer '0'
                uci_set wireless $section vhtmubfer '0'
                uci_set wireless $section vhtsubfee '0'
                uci_set wireless $section vhtmubfee '0'
                uci_set wireless $section he_subfer '0'
                uci_set wireless $section he_mubfer '0'
                uci_set wireless $section he_subfee '0'
                uci_set wireless $section he_mubfee '0'
            fi
        fi
		fi

    
	elif [ "$mode" = "ap" -a "$vaptype" = "guest" ]; then
		uci_set wireless $section ssid "$guestssid"
        uci_set wireless $section network "lan"
        config_get device $section device
		if [ "$guestenable" = 1 -a "$apenable" = 1 ]; then
            if [ "$device" = "wifi0" ]; then
                if [ "$guestenable_2g" = 0 ]; then
                    wificommon_echo "guest disabled 2g" 
                    uci_set wireless $section disabled 1
                else 
                    wificommon_echo "guest enabled 2g"
                    uci_set wireless $section disabled 0
                fi
            elif [ "$device" = "wifi2" ]; then
                if [ "$guestenable_5g" = 0 ]; then
                    wificommon_echo "guest disabled 5g"
                    uci_set wireless $section disabled 1
                else 
                    wificommon_echo "guest enabled 5g"
                    uci_set wireless $section disabled 0
                fi
            elif [ "$device" = "wifi1" ]; then
                if [ "$guestenable_6g" = 0 ]; then
                    wificommon_echo "guest disabled 6g"
                    uci_set wireless $section disabled 1
                else
                    wificommon_echo "guest enabled 6g"
                    uci_set wireless $section disabled 0
                fi
            fi
		else
            wificommon_echo "guest disabled " 
			uci_set wireless $section disabled 1		
		fi
		if [ "$device_band" = "3" ]; then
			#6G band
			uci_set wireless $section ssid "$guestssid_6g"
			uci_set wireless $section encryption "ccmp"
			uci_set wireless $section ieee80211w "2"
            uci delete wireless.$section.owe
            uci delete wireless.$section.key
            uci delete wireless.$section.sae
            uci delete wireless.$section.sae_password
			if [ "$guestencry_6g" = "0" ]; then
				uci_set wireless $section owe "1"
			else
				if [ "$guest_enc_type_6g" = "wpa3" ]; then
					uci_set wireless $section key "$guestkey_6g"
					uci_set wireless $section sae "1"
					uci add_list wireless.$section.sae_password="$guestkey_6g"
				else
					wificommon_echo "guest 6G only encrypt type support wpa3"
				fi
			fi
		else
		if [ "$guestencry" = "0" ]; then
			uci_set wireless $section encryption "none"
            if [ "$supportwpa3" = "yes" ]; then
                uci_set wireless $section sae
                uci_set wireless $section ieee80211w
                if [ "$enableowe_guest" != "1" ]; then
                    uci_set wireless $section owe_transition_ifname
                fi
            fi
		else
			uci_set wireless $section key "$guestkey"
            if [ "$supportwpa3" = "yes" ]; then
                uci_set wireless $section sae "$enablewpa3_guest"
                uci_set wireless $section owe_transition_ifname
                if [ "$enablewpa3_guest" = "1" ]; then
                    if [ "$guest_enc_type" = "wpa3" ]; then
                        uci_set wireless $section encryption "ccmp"
                        uci_set wireless $section ieee80211w "2"
                    else
                        uci_set wireless $section encryption "psk2+ccmp"
                        uci_set wireless $section ieee80211w "1"
                    fi
                else
                    uci_set wireless $section ieee80211w
                    case $guest_enc_type in
                    "wpa2")
                        uci_set wireless $section encryption "psk2+ccmp";;
                    "wpa2+wpa")
                        uci_set wireless $section encryption "psk-mixed/ccmp+tkip";;
                    "none")
                        uci_set wireless $section encryption "none";;
                    *)
                        wificommon_echo "unsupported enc type $guest_enc_type, set to default"
                        uci_set wireless $section encryption "psk2+ccmp"
                    esac
                fi
            else
                case $guest_enc_type in
                "wpa2")
                    uci_set wireless $section encryption "psk2+ccmp";;
                "wpa2+wpa")
                    uci_set wireless $section encryption "psk-mixed/ccmp+tkip";;
                "none")
                    uci_set wireless $section encryption "none";;
                *)
                    wificommon_echo "unsupported enc type $guest_enc_type, set to default"
                    uci_set wireless $section encryption "psk2+ccmp"
                esac
            fi
		fi
        config_get wireless_11r "$section" ieee80211r 
        if [ -z "$wireless_11r" ]; then
            if [ "$support11r" = "yes" ]; then
                uci_set wireless $section mobility_domain "5348"
                uci_set wireless $section nasid "r0kh.tp-link.com"
                uci_set wireless $section r0_key_lifetime "10000"
                uci_set wireless $section reassociation_deadline "1000"
                uci_set wireless $section pmk_r1_push "0"
                uci_set wireless $section ft_over_ds "0"
                uci_set wireless $section ft_resource_req_supp "1"
                uci_set wireless $section ft_psk_generate_local "1"                     
            fi
        fi
        if [ "$support11r" = "yes" ]; then
            uci_set wireless $section ieee80211r $enable11r_guest
        else
            uci_set wifi ap ieee80211r 0
            uci_set wifi guest ieee80211r 0 
            uci_set wireless $section ieee80211r '0'
            uci_commit wifi
        fi		
		fi

        if [ "$host_isolate" = "1" ]; then
            uci_set wireless $section isolate "1"
        else
            uci_set wireless $section isolate "0"
        fi

    elif [ "$mode" = "ap" -a "$vaptype" = "iot" ]; then
        uci_set wireless $section ssid "$iotssid"
        uci_set wireless $section network "lan"
        config_get device $section device
        if [ "$iotenable" = 1 ]; then
            if [ "$device" = "wifi0" ]; then
                if [ "$iotenable_2g" = 0 ]; then
                    wificommon_echo "iot disabled 2g"
                    uci_set wireless $section disabled 1
                else
                    wificommon_echo "iot enabled 2g"
                    uci_set wireless $section disabled 0
                fi
            elif [ "$device" = "wifi2" ]; then
                if [ "$iotenable_5g" = 0 ]; then
                    wificommon_echo "iot disabled 5g"
                    uci_set wireless $section disabled 1
                else
                    wificommon_echo "iot enabled 5g"
                    uci_set wireless $section disabled 0
                fi
            fi
        else
            wificommon_echo "iot disabled "
            uci_set wireless $section disabled 1
        fi

        if [ "$iotencry" = "0" ]; then
            uci_set wireless $section encryption "none"
        else
            uci_set wireless $section key "$iotkey"
            case $iot_enc_type in
            "wpa2")
                uci_set wireless $section encryption "psk2+ccmp";;
            "wpa2+wpa")
                uci_set wireless $section encryption "psk-mixed/ccmp+tkip";;
            "none")
                uci_set wireless $section encryption "none";;
            *)
                wificommon_echo "unsupported enc type $iot_enc_type, set to default"
                uci_set wireless $section encryption "psk2+ccmp"
            esac
        fi

	elif [ "$mode" = "ap" -a "$vaptype" = "owe_host" ]; then
        config_get device $section device
        if [ "$enableowe_host" = 1 ]; then
            uci_set wireless $section ssid "${mainssid}_OWE"
            if [ "$device" = "wifi0" -a "$apenable_2g" = "1" ]; then
                uci_set wireless $section disabled 0
                uci_set wireless $owe_transition_ifname owe_transition_ifname $section
                wificommon_echo "set ${owe_transition_ifname} owe_transition ${section}"
            elif [ "$device" = "wifi2" -a "$apenable_5g" = "1" ]; then
                uci_set wireless $section disabled 0
                uci_set wireless $owe_transition_ifname owe_transition_ifname $section
                wificommon_echo "set ${owe_transition_ifname} owe_transition ${section}"
            elif [ "$device" = "wifi1" -a "$apenable_6g" = "1" ]; then
                uci_set wireless $section disabled 0
                uci_set wireless $owe_transition_ifname owe_transition_ifname $section
                wificommon_echo "set ${owe_transition_ifname} owe_transition ${section}"
            else
                uci_set wireless $section disabled 1
            fi
        else
            uci_set wireless $section disabled 1
        fi
	elif [ "$mode" = "ap" -a "$vaptype" = "owe_guest" ]; then
        config_get $device $section device
        if [ "$enableowe_guest" = 1 ]; then
            uci_set wireless $section ssid "${guestssid}_OWE"
            if [ "$device" = "wifi0" -a "$guestenable_2g" = "1" ]; then
                uci_set wireless $section disabled 0
                uci_set wireless $owe_transition_ifname owe_transition_ifname $section
                wificommon_echo "set ${owe_transition_ifname} owe_transition ${section}"
            elif [ "$device" = "wifi2" -a "$guestenable_5g" = "1" ]; then
                uci_set wireless $section disabled 0
                uci_set wireless $owe_transition_ifname owe_transition_ifname $section
                wificommon_echo "set ${owe_transition_ifname} owe_transition ${section}"
            elif [ "$device" = "wifi1" -a "$guestenable_6g" = "1" ]; then
                uci_set wireless $section disabled 0
                uci_set wireless $owe_transition_ifname owe_transition_ifname $section
                wificommon_echo "set ${owe_transition_ifname} owe_transition ${section}"
            else
                uci_set wireless $section disabled 1
            fi
        else
            uci_set wireless $section disabled 1
        fi
    elif [ "$mode" = "ap" -a "$vaptype" = "config" ]; then
        uci_set wireless $section rept_spl 0
        if [ "$cfgenable" = 1 ] ; then
            uci_set wireless $section disabled 0
        else
            uci_set wireless $section disabled 1
        fi
        
        if [ "$cfgssid" = "none" ]; then
            uci_set wireless $section ssid ""        
        else
            uci_set wireless $section ssid "$cfgssid"
        fi
        uci_set wireless $section hidden $cfghidessid
	if [ "$device_band" = "3" ]; then
		#6G band
		uci_set wireless $section encryption "ccmp"
		uci_set wireless $section ieee80211w "2"
		uci delete wireless.$section.owe
		uci delete wireless.$section.key
		uci delete wireless.$section.sae
		uci delete wireless.$section.sae_password
		if [ "$cfgencry" = "0" ]; then
			uci_set wireless $section owe "1"
		else
			uci_set wireless $section key "$cfgkey"
			uci_set wireless $section sae "1"
			uci add_list wireless.$section.sae_password="$cfgkey"
		fi
	else
		if [ "$cfgencry" = "0" ]; then
			uci_set wireless $section encryption "none"
		else
			uci_set wireless $section encryption "psk2+ccmp"
			uci_set wireless $section key "$cfgkey"
		fi
	fi
    elif [ "$mode" = "ap" -a "$vaptype" = "default" ]; then
        if [ "$dftenable" = 1 ] ; then
            uci_set wireless $section disabled 0
        else
            uci_set wireless $section disabled 1
        fi
        
        if [ "$dftssid" = "none" ]; then
            uci_set wireless $section ssid ""        
        else
            suffix="$(wifi_get_default_suffix)"
			tmpssid="$dftssid""_""$suffix"
            uci_set wireless $section ssid "$tmpssid"
        fi
        uci_set wireless $section hidden $dfthidessid
	if [ "$device_band" = "3" ]; then
		#6G band
		uci_set wireless $section encryption "ccmp"
		uci_set wireless $section ieee80211w "2"
		uci delete wireless.$section.owe
		uci delete wireless.$section.key
		uci delete wireless.$section.sae
		uci delete wireless.$section.sae_password
		if [ "$dftencry" = "0" ]; then
			uci_set wireless $section owe "1"
		else
			uci_set wireless $section key "$dftkey"
			uci_set wireless $section sae "1"
			uci add_list wireless.$section.sae_password="$dftkey"
		fi
	else
		if [ "$dftencry" = "0" ]; then
			uci_set wireless $section encryption "none"
		else
			uci_set wireless $section encryption "psk2+ccmp"
			uci_set wireless $section key "$dftkey"
		fi
        fi       
    fi
}

__wifi_config_wireless_radio() {                                                        
        local section=$1                                                
        local channel=$2                                                                                                         
        local bssid=$3
	local ax_hwmode=$4
	local hwmode=$5
	local htmode=$6                                                
	local country=$7 
	local enable=$8
	local rCACEn=$9

	[ "$ax_hwmode" != "none" ] && hwmode="$ax_hwmode"                                              
                                                                                                                                    
        uci_set wireless $section channel $channel                      
        uci_set wireless $section macaddr $bssid
	uci_set wireless $section hwmode $hwmode
	uci_set wireless $section htmode $htmode
#   enable band2 in factory mode and user mode for 160M support	
#    if [ $section = "wifi2" ]; then
#		if [ "$htmode" = "HT160" ]; then
#			uci_set wireless $section blockdfslist 0
#		else
#			uci_set wireless $section blockdfslist 1
#		fi
#	fi
	uci_set wireless $section country $country
	if [ "$enable" = 1 ]; then
		uci_set wireless $section disabled 0
	else 
		uci_set wireless $section disabled 1
	fi                    
}

wifi_config_wireless() {
	local aphidessid apencry apenable
	local guestenable guestencry
	local channel_2g channel_5g bssid_2g bssid_5g country_2g country_5g
	local htmode_2g htmode_5g hwmode_2g hwmode_5g radio_2g_enable radio_5g_enable
	local rootapbssid_2g rootapbssid_5g
	local bkhaulenable bkhaulencry bkhaulhidessid
    local cfgenable cfgencry cfghidessid	
    local dftenable dftencry dfthidessid
    local staencry         
	local factorymode
    local enablewpa3_host enablewpa3_guest enablewpa3_backhaul enablewpa3_config
	local support11r
    local supportwpa3
    local host_enc_type guest_enc_type
    local rCACEn_5g
    #local ht160_no_zerowaitDFS
    local channel_6g bssid_6g country_6g htmode_6g hwmode_6g radio_6g_enable rootapbssid_6g
    local apenable_6g guestenable_6g ax_hwmode_6g staenable_6g apencry_6g host_enc_type_6g mainssid_6g mainkey_6g
	local guestencry_6g guest_enc_type_6g guestssid_6g guestkey_6g aphidessid_6g
    local iotenable iotencry iot_enc_type


	config_get mainssid ap ssid
	config_get aphidessid ap hidessid
	config_get apencry ap encryption
	config_get mainkey ap password
	config_get apenable ap enable
	config_get apenable_2g ap enable_2g '1'
	config_get apenable_5g ap enable_5g '1'
	config_get guestenable guest enable
	config_get guestenable_2g guest enable_2g '1'
	config_get guestenable_5g guest enable_5g '1'
	config_get guestssid guest ssid
	config_get guestencry guest encryption
	config_get guestkey guest password
	config_get channel_2g radio_2g channel '0'     
	config_get bssid_2g radio_2g bssid 
	config_get hwmode_2g radio_2g hwmode
	config_get ax_hwmode_2g radio_2g ax_hwmode 'none'
	config_get htmode_2g radio_2g htmode                   
	config_get country_2g radio_2g country
	config_get radio_2g_enable radio_2g enable '1'
	config_get channel_5g radio_5g channel '0'                                                 
	config_get rCACEn_5g radio_5g rCACEn '1' 
	config_get bssid_5g radio_5g bssid
	config_get hwmode_5g radio_5g hwmode
	config_get ax_hwmode_5g radio_5g ax_hwmode 'none'
	config_get htmode_5g radio_5g htmode  
	config_get country_5g radio_5g country
	config_get radio_5g_enable radio_5g enable '1'
	config_get rootapbssid_2g sta_2g bssid 'none'
	config_get rootapbssid_5g sta_5g bssid 'none'
	config_get bkhaulenable backhaul enable '1'
	config_get bkssid backhaul ssid 'none'
	config_get bkhaulencry backhaul encryption
	config_get bkkey backhaul password
	config_get bkhaulhidessid backhaul hidessid
    config_get cfgenable config enable '1'
    config_get cfgssid config ssid 'none'
    config_get cfgencry config encryption
    config_get cfgkey config password
    config_get cfghidessid config hidessid
    config_get dftenable default enable '1'
    config_get dftssid default ssid 'none'
    config_get dftencry default encryption
    config_get dftkey default password
    config_get dfthidessid default hidessid
    config_get stassid sta ssid 'none'
    config_get staencry sta encryption
    config_get stakey sta password    
	config_get factorymode ap factorymode '0'
    config_get staenable_2g sta_2g enable '0'
    config_get staenable_5g sta_5g enable '0'
    config_get enable11r_host ap ieee80211r
    config_get enable11r_guest ap ieee80211r
    config_get enablebf ap beamforming '1'
    config_get enableht160 ap enable_ht160 '0'
    config_get host_isolate guest host_isolation '1'
    config_get enablewpa3_host ap wpa3 '0'
    config_get enablewpa3_guest guest wpa3 '0'
    config_get enablewpa3_backhaul backhaul wpa3 '0'
    config_get enablewpa3_config config wpa3 '0'
    config_get host_enc_type ap enc_type "wpa2"
    config_get guest_enc_type guest enc_type "wpa2"
    support11r=$(uci get profile.@wireless[0].11r_support -c /etc/profile.d)
    [ -z "$support11r" ] && support11r="no"
    supportwpa3=$(uci get profile.@wireless[0].wpa3_support -c /etc/profile.d)
    [ -z "$supportwpa3" ] && supportwpa3="no"
    #ht160_no_zerowaitDFS=$(uci get profile.@wireless[0].ht160_no_zerowaitDFS -c /etc/profile.d)
    #[ -z "$ht160_no_zerowaitDFS" ] && ht160_no_zerowaitDFS=1
	config_get apenable_6g ap enable_6g '1'
	config_get apencry_6g ap encryption_6g
	config_get host_enc_type_6g ap enc_type_6g 'wpa3'
	config_get mainssid_6g ap ssid_6g
	config_get aphidessid_6g ap hidessid_6g
	config_get mainkey_6g ap password_6g
	config_get guestenable_6g guest enable_6g '0'
	config_get guestencry_6g guest encryption_6g
	config_get guest_enc_type_6g guest enc_type_6g 'wpa3'
	config_get guestssid_6g guest ssid_6g
	config_get guestkey_6g guest password_6g
	config_get channel_6g radio_6g channel '0' 
	config_get bssid_6g radio_6g bssid 
	config_get htmode_6g radio_6g htmode 
	config_get hwmode_6g radio_6g hwmode
	config_get ax_hwmode_6g radio_6g ax_hwmode 'none'
	config_get country_6g radio_6g country
	config_get radio_6g_enable radio_6g enable '1'
	config_get rootapbssid_6g sta_6g bssid 'none'
	config_get staenable_6g sta_6g enable '0'
	config_get iotenable iot enable
	config_get iotenable_2g iot enable_2g '1'
	config_get iotenable_5g iot enable_5g '0'
	config_get iotssid iot ssid
	config_get iotencry iot encryption
	config_get iot_enc_type iot enc_type "wpa2+wpa"
	config_get iotkey iot password
    if [ "$enableht160" = 1 ]; then
        htmode_5g="HT160"
    fi

    #deco products which DO NOT support zero wait DFS such as Spruce X55 should disable rCACEn
    #if [ "$ht160_no_zerowaitDFS" = 1 ]; then
        rCACEn_5g=0
    #fi

    wificommon_echo "enablewpa3_host: $enablewpa3_host enablewpa3_guest: $enablewpa3_guest"
    [ "$enablewpa3_host" = "1" ] && enable11r_host='0'
    [ "$enablewpa3_guest" = "1" ] && enable11r_guest='0'

    #bug 574072: XE200（RE）与XE75(FAP)有线组网，XE200重启时，6g接口启动配置acs阶段与sync-server 信道同步配置信道冲突，导致6g acs中断，接口配置异常。
    #此处对将做acs的RE模式样机暂设置默认初始信道，以此关闭acs，后续RE再同步到FAP的信道
	local role=$(cat /tmp/group-info)
	[ -n "$role" ] && role=${role:9:2}
	if [ "$role" == "RE" ] && [ $channel_2g == 0 ] && [ $channel_5g == 0 ] && [ $channel_6g == 0 ]; then
		channel_2g=6
		channel_5g=40
		channel_6g=37
	fi

	config_load wireless

	__wifi_config_wireless_radio wifi0 $channel_2g $bssid_2g $ax_hwmode_2g $hwmode_2g $htmode_2g $country_2g $radio_2g_enable
	__wifi_config_wireless_radio wifi2 $channel_5g $bssid_5g $ax_hwmode_5g $hwmode_5g $htmode_5g $country_5g $radio_5g_enable $rCACEn_5g
	__wifi_config_wireless_radio wifi1 $channel_6g $bssid_6g $ax_hwmode_6g $hwmode_6g $htmode_6g $country_6g $radio_6g_enable
	config_foreach __wifi_config_wireless_vap wifi-iface $apenable $staenable_2g $staenable_5g $aphidessid $apencry \
			$guestenable  $guestencry $rootapbssid_2g $rootapbssid_5g $bkhaulenable \
			$bkhaulencry $bkhaulhidessid $cfgenable $cfgencry $cfghidessid $dftenable $dftencry \
			$dfthidessid $staencry $factorymode $support11r $enable11r_host $enable11r_guest $apenable_2g $apenable_5g $guestenable_2g $guestenable_5g $enablebf \
            $supportwpa3 $enablewpa3_host $enablewpa3_guest $enablewpa3_backhaul $enablewpa3_config \
            $host_enc_type $guest_enc_type $host_isolate \
            $staenable_6g $rootapbssid_6g $apenable_6g $guestenable_6g $apencry_6g $host_enc_type_6g \
			$guestencry_6g $guest_enc_type_6g $aphidessid_6g \
            $iotenable $iotencry $iot_enc_type $iotenable_2g $iotenable_5g
						

	uci_commit wireless
}


ACT_RE_LOAD=1
ACT_COUNTRY=2
ACT_DEV_CFG=4
ACT_DEVMODE=8
ACT_VAP_CFG=16
ACT_QUICK_DEVMODE=32

CFG_HST_2G=1
CFG_HST_5G=2
CFG_HST_6G=4
CFG_GST_2G=8
CFG_GST_5G=16
CFG_GST_6G=32
CFG_BHL_2G=64
CFG_BHL_5G=128
CFG_BHL_6G=256
CFG_STA_2G=512
CFG_STA_5G=1024
CFG_STA_6G=2048
CFG_CFG_2G=4096
CFG_CFG_5G=8192
CFG_CFG_6G=16384
CFG_DFT_2G=32768
CFG_DFT_5G=65536
CFG_DFT_6G=131072
CFG_OWE_2G=262144
CFG_OWE_5G=524288
CFG_OWE_6G=1048576
# GWE for guest owe
CFG_GWE_2G=2097152
CFG_GWE_5G=4194304
CFG_GWE_6G=8388608
CFG_IOT_2G=16777216
CFG_IOT_5G=33554432
CFG_DEV_2G=67108864
CFG_DEV_5G=134217728
CFG_DEV_6G=268435456


CFG_VAP_2G=$((CFG_STA_2G | CFG_GST_2G | CFG_HST_2G | CFG_CFG_2G | CFG_DFT_2G | CFG_OWE_2G | CFG_GWE_2G | CFG_IOT_2G))
CFG_VAP_5G=$((CFG_HST_5G | CFG_GST_5G | CFG_STA_5G | CFG_CFG_5G | CFG_DFT_5G | CFG_OWE_5G | CFG_GWE_5G | CFG_IOT_5G))
#CFG_VAP_AL=$((CFG_VAP_2G | CFG_VAP_5G))
CFG_VAP_AL=$((CFG_VAP_2G | CFG_VAP_5G | CFG_VAP_6G))
#CFG_DEV_AL=$((CFG_DEV_2G | CFG_DEV_5G))
CFG_DEV_AL=$((CFG_DEV_2G | CFG_DEV_5G | CFG_DEV_6G))
CFG_HEM_2G=$((CFG_HST_2G | CFG_OWE_2G))
CFG_HEM_5G=$((CFG_HST_5G | CFG_OWE_5G))
CFG_GEM_2G=$((CFG_GST_2G | CFG_GWE_2G))
CFG_GEM_5G=$((CFG_GST_5G | CFG_GWE_5G))
CFG_HST_AL=$((CFG_HST_2G | CFG_HST_5G | CFG_OWE_2G | CFG_OWE_5G))
#CFG_HST_AL=$((CFG_HST_2G | CFG_HST_5G | CFG_HST_6G | CFG_OWE_2G | CFG_OWE_5G | CFG_OWE_6G))
#CFG_BHL_AL=$((CFG_BHL_2G | CFG_BHL_5G))
CFG_BHL_AL=$((CFG_BHL_2G | CFG_BHL_5G | CFG_BHL_6G))
CFG_GST_AL=$((CFG_GST_2G | CFG_GST_5G | CFG_GWE_2G | CFG_GWE_5G))
CFG_IOT_AL=$((CFG_IOT_2G | CFG_IOT_5G))
#CFG_GST_AL=$((CFG_GST_2G | CFG_GST_5G | CFG_GST_6G | CFG_GWE_2G | CFG_GWE_5G | CFG_GWE_6G))
#CFG_STA_AL=$((CFG_STA_2G | CFG_STA_5G))
CFG_STA_AL=$((CFG_STA_2G | CFG_STA_5G | CFG_STA_6G))
#CFG_CFG_AL=$((CFG_CFG_2G | CFG_CFG_5G))
CFG_CFG_AL=$((CFG_CFG_2G | CFG_CFG_5G | CFG_CFG_6G))
#CFG_DFT_AL=$((CFG_DFT_2G | CFG_DFT_5G))
CFG_DFT_AL=$((CFG_DFT_2G | CFG_DFT_5G | CFG_DFT_6G))
CFG_USR_AL=$((CFG_HST_AL | CFG_GST_AL | CFG_IOT_AL))
CFG_VAP_6G=$((CFG_HST_6G | CFG_GST_6G | CFG_STA_6G | CFG_CFG_6G | CFG_DFT_6G | CFG_OWE_6G | CFG_GWE_6G))
CFG_HEM_6G=$((CFG_HST_6G | CFG_OWE_6G))
CFG_GEM_6G=$((CFG_GST_6G | CFG_GWE_6G))


wifi_config_list="ap.ssid:$CFG_HST_AL,$ACT_VAP_CFG \
             ap.ssid_6g:$CFG_HEM_6G,$ACT_VAP_CFG \
             ap.ieee80211r:$CFG_USR_AL,$ACT_VAP_CFG\
             ap.beamforming:$CFG_HST_AL,$ACT_VAP_CFG\
             ap.enable_ht160:$CFG_DEV_5G,$ACT_QUICK_DEVMODE\
             ap.encryption:$CFG_HST_AL,$ACT_VAP_CFG \
			 ap.encryption_6g:$CFG_HEM_6G,$ACT_VAP_CFG \
             ap.password:$CFG_HST_AL,$ACT_VAP_CFG \
			 ap.password_6g:$CFG_HEM_6G,$ACT_VAP_CFG \
             ap.hidessid:$CFG_HST_AL,$ACT_VAP_CFG \
             ap.hidessid_6g:$CFG_HEM_6G,$ACT_VAP_CFG \
             ap.enable:$CFG_HST_AL,$ACT_VAP_CFG \
             ap.wpa3:$CFG_HST_AL,$ACT_VAP_CFG \
             ap.enc_type:$CFG_HST_AL,$ACT_VAP_CFG \
			 ap.enc_type_6g:$CFG_HEM_6G,$ACT_VAP_CFG \
             ap.enable_2g:$CFG_HEM_2G,$ACT_VAP_CFG \
             ap.enable_5g:$CFG_HEM_5G,$ACT_VAP_CFG \
			 ap.enable_6g:$CFG_HEM_6G,$ACT_VAP_CFG \
             guest.ssid:$CFG_GST_AL,$ACT_VAP_CFG \
			 guest.ssid_6g:$CFG_GST_6G,$ACT_VAP_CFG \
             guest.encryption:$CFG_GST_AL,$ACT_VAP_CFG \
			 guest.encryption_6g:$CFG_GST_6G,$ACT_VAP_CFG \
             guest.password:$CFG_GST_AL,$ACT_VAP_CFG \
			 guest.password_6g:$CFG_GST_6G,$ACT_VAP_CFG \
             guest.enable:$CFG_GST_AL,$ACT_VAP_CFG \
             guest.wpa3:$CFG_GST_AL,$ACT_VAP_CFG \
             guest.enc_type:$CFG_GST_AL,$ACT_VAP_CFG \
			 guest.enc_type_6g:$CFG_GST_6G,$ACT_VAP_CFG \
             guest.enable_2g:$CFG_GEM_2G,$ACT_VAP_CFG \
             guest.enable_5g:$CFG_GEM_5G,$ACT_VAP_CFG \
			 guest.enable_6g:$CFG_GST_6G,$ACT_VAP_CFG \
             guest.host_isolation:$CFG_GST_AL,$ACT_VAP_CFG \
             backhaul.ssid:$CFG_BHL_AL,$ACT_VAP_CFG \
             backhaul.encryption:$CFG_BHL_AL,$ACT_VAP_CFG \
             backhaul.password:$CFG_BHL_AL,$ACT_VAP_CFG \
             backhaul.hidessid:$CFG_BHL_AL,$ACT_VAP_CFG \
             backhaul.enable:$CFG_BHL_AL,$ACT_VAP_CFG \
             backhaul.wpa3:$CFG_BHL_AL,$ACT_VAP_CFG \
             config.ssid:$CFG_CFG_AL,$ACT_VAP_CFG \
             config.encryption:$CFG_CFG_AL,$ACT_VAP_CFG \
             config.password:$CFG_CFG_AL,$ACT_VAP_CFG \
             config.hidessid:$CFG_CFG_AL,$ACT_VAP_CFG \
             config.enable:$CFG_CFG_AL,$ACT_VAP_CFG \
             default.ssid:$CFG_DFT_AL,$ACT_VAP_CFG \
             default.encryption:$CFG_DFT_AL,$ACT_VAP_CFG \
             default.password:$CFG_DFT_AL,$ACT_VAP_CFG \
             default.hidessid:$CFG_DFT_AL,$ACT_VAP_CFG \
             default.enable:$CFG_DFT_AL,$ACT_VAP_CFG \
             sta.ssid:$CFG_STA_AL,$ACT_VAP_CFG \
             sta.encryption:$CFG_STA_AL,$ACT_VAP_CFG \
             sta.password:$CFG_STA_AL,$ACT_VAP_CFG \
             sta_2g.enable:$CFG_STA_2G,$ACT_VAP_CFG \
             sta_2g.bssid:$CFG_STA_2G,$ACT_VAP_CFG \
             sta_5g.enable:$CFG_STA_5G,$ACT_VAP_CFG \
             sta_5g.bssid:$CFG_STA_5G,$ACT_VAP_CFG \
             sta_6g.enable:$CFG_STA_6G,$ACT_VAP_CFG \
             sta_6g.bssid:$CFG_STA_6G,$ACT_VAP_CFG \
             radio_2g.enable:$CFG_DEV_2G,$ACT_RE_LOAD \
             radio_2g.ax_hwmode:$CFG_DEV_2G,$ACT_DEVMODE \
             radio_2g.htmode:$CFG_DEV_2G,$ACT_DEVMODE \
             radio_2g.channel:$CFG_DEV_2G,$ACT_DEVMODE \
             radio_2g.bssid:$CFG_DEV_2G,$ACT_RE_LOAD \
             radio_2g.country:$CFG_DEV_AL,$ACT_RE_LOAD \
             radio_5g.enable:$CFG_DEV_5G,$ACT_RE_LOAD \
             radio_5g.ax_hwmode:$CFG_DEV_5G,$ACT_DEVMODE \
             radio_5g.htmode:$CFG_DEV_5G,$ACT_DEVMODE \
             radio_5g.channel:$CFG_DEV_5G,$ACT_DEVMODE \
             radio_5g.bssid:$CFG_DEV_5G,$ACT_RE_LOAD \
             radio_5g.country:$CFG_DEV_AL,$ACT_RE_LOAD \
             radio_6g.enable:$CFG_DEV_6G,$ACT_RE_LOAD \
             radio_6g.ax_hwmode:$CFG_DEV_6G,$ACT_DEVMODE \
             radio_6g.htmode:$CFG_DEV_6G,$ACT_DEVMODE \
             radio_6g.channel:$CFG_DEV_6G,$ACT_DEVMODE \
             radio_6g.bssid:$CFG_DEV_6G,$ACT_RE_LOAD \
             radio_6g.country:$CFG_DEV_AL,$ACT_RE_LOAD\
             iot.ssid:$CFG_IOT_AL,$ACT_VAP_CFG \
             iot.encryption:$CFG_IOT_AL,$ACT_VAP_CFG \
             iot.password:$CFG_IOT_AL,$ACT_VAP_CFG \
             iot.enable:$CFG_IOT_AL,$ACT_VAP_CFG \
             iot.enc_type:$CFG_IOT_AL,$ACT_VAP_CFG \
             iot.enable_2g:$CFG_IOT_AL,$ACT_VAP_CFG \
             iot.enable_5g:$CFG_IOT_AL,$ACT_VAP_CFG"

wifi_act_list="reload country dev mode vap quick_mode"
#wifi_device_list="dev2g dev5g dev6g"
wifi_device_list="wifi0 wifi2 wifi1"
wifi_vap_list="ath0 ath1 ath2 ath01 ath11 ath21 ath02 ath12 ath22 ath03 ath13 ath23 ath04 ath14 ath24 ath05 ath15 ath25 ath06 ath16 ath26 ath07 ath17 ath27 ath08 ath18"

WIFI_CFG='/etc/config/wifi'             
WIFI_BACK_CFG='/tmp/etc/config/wifi'
TMP_CFG_DIR='/tmp/etc/config' 


wifi_config_inspect() { 
    local key val cfg act
    local section option new_value old_value 
    local vapcfg devcfg vaplist devlist
    local wificfg= 
    local wifiact=
    local cmd=
    
    config_load wifi
    config_load iot_wifi
    if [ ! -f $WIFI_BACK_CFG ]; then
        mkdir -p $TMP_CFG_DIR
        uci -P /var/state export wifi > $WIFI_BACK_CFG
        uci -P /var/state export iot_wifi >> $WIFI_BACK_CFG
        wificfg=$CFG_DEV_AL
        wifiact=$ACT_RE_LOAD

    else
        for param in $wifi_config_list; do
            key=${param%%:*}
            val=${param#*:}
            section=${key%%.*}
            option=${key#*.}
            cfg=${val%%,*}
            act=${val#*,}
            #echo "section:$section, option:$option, cfg:$cfg, act:$act" >/dev/console
            
            config_get new_value $section "$option"           
            old_value=$(uci get wifi.$section.$option -c $TMP_CFG_DIR)
            if [ ! "$new_value" = "$old_value" ]; then
                uci set wifi.$section.$option="$new_value" -c $TMP_CFG_DIR
                if [ -z $wificfg ]; then
                    wificfg=$cfg
                else
                    wificfg=$((wificfg | cfg))
                fi
                
                if [ -z $wifiact ]; then
                    wifiact=$act
                else
                    wifiact=$((wifiact | act))                
                fi
                wificommon_echo "new_value:$new_value, old_value:$old_value"
                wificommon_echo "change:$wificfg, action:$wifiact"
            fi
        done

        uci commit -c $TMP_CFG_DIR

    fi
    
    vapcfg=$((wificfg % CFG_DEV_2G))
    devcfg=$((wificfg / CFG_DEV_2G))
    index=1
    for vap in $wifi_vap_list; do
        tmp1=$((vapcfg & index))
        if [ "$tmp1" != "0" ]; then
             vaplist="$vaplist$vap,"
        fi
        index=$((index * 2))
        
    done
    vaplist=${vaplist%,*}
    wificommon_echo "vaplist:$vaplist"
    
    index=1
    for dev in $wifi_device_list; do
        tmp1=$((devcfg & index))
        if [ "$tmp1" != "0" ]; then
             devlist="$devlist$dev,"
        fi
        index=$((index * 2))
    done
    devlist=${devlist%,*}
    wificommon_echo "devlist:$devlist"
    
    index=1
    for item in $wifi_act_list; do
        tmp1=$((wifiact & index))
        if [ "$tmp1" != "0" ]; then
             cmd="$cmd$item,"
        fi
        index=$((index * 2))
    done
    cmd=${cmd%,*}  
    cmd="$cmd $devlist"
    cmd="$cmd $vaplist"
    [ -n "$(echo $cmd | sed s/[[:space:]]//g)" ] && wifi_config_wireless
    echo $cmd
    
}




