#!/bin/ash

DEBUG_OUTOUT=1

. /lib/guest-eth/guest-eth.sh
. /lib/netifd/netifd-proto.sh
. /usr/lib/eth-encap/eth_encap.sh

LINUX_VERSION=$(uname -r)

SWITCH_CPU_PORT=$(get_cpu_port_id)

eth_num=$(get_eth_port_num)
eth_num_seq=$((eth_num - 1))

iptv_port_name_seq="$(get_all_eth_names)"
iptv_port_num_seq="$(get_all_eth_port)"

real_dev_name=$(get_sgmac_eth_name)

plc_enable=$(uci get plc.config.Enabled -c /etc/config)
[ -z "$plc_enable" ] && {
    plc_enable="0"
}


iptv_echo() {
    if [ "$DEBUG_OUTOUT" -gt 0 ]; then
            echo "${1}: ""$2"> /dev/console
    fi
}

mv_iface_bridge() {

    local iface="$1"
    local src_br="$2"
    local dst_br="$3"
    local exist_if

    if [ "$src_br" = "none" ]; then
        src_br="br-lan"
        exist_if=$(brctl show $src_br  2>&1 | grep -wE "$iface" | awk '{print $NF}' | tr -d '[ \t]')

        if [ -z "$exist_if" ]; then
            src_br="br-iptv"
        fi
    fi

    exist_if=$(brctl show $src_br  2>&1 | grep -wE "$iface" | awk '{print $NF}' | tr -d '[ \t]')
    if [ -n "$exist_if" ] && [ "$exist_if" = "$iface" ]; then
        iptv_echo iptv_shell "move $iface from $src_br to $dst_br bridge"
        brctl delif $src_br $iface
        brctl addif $dst_br $iface
        replug_port_by_eth $iface
    fi 

}

mv_iface_to_lan_except_wan() {
    local index=-1
    local wan_port_vid=""
    local switch_wan_port=$(cat /tmp/switch_wan_port)

    while true
    do
        index=$(($index + 1))
        vlan_name=$(uci -c /etc/vlan.d show vlan.@switch_vlan[$index] | head -n1 | cut -d = -f 1 | cut -d . -f 2 | cut -c 1-4)
        if [ "$vlan_name" == "vlan" ]; then
            ports=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$index].ports | awk '{print $2}' | tr -d 't')
            echo "!!!!!!we get ports:$ports" > /dev/console
            if [ "$ports" = "$switch_wan_port" ]; then
                wan_port_vid=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$index].vid)
                echo "!!!!!!we get wan_port_vid:$wan_port_vid" > /dev/console
            else
                continue
            fi
            if [ -n "$wan_port_vid" ]; then
                break
            fi
        else
            continue
        fi
    done
    echo "!!!!!!we get wan_port_vid:$wan_port_vid" > /dev/console

    all_eth_names=$(get_all_eth_names)
    for _eth_ifname in $all_eth_names
    do
        if [ "$_eth_ifname" != "$real_dev_name.$wan_port_vid" ]; then
            mv_iface_bridge "$_eth_ifname" "br-iptv" "br-lan"
            mv_iface_bridge "$_eth_ifname" "br-wan" "br-lan"
            echo "!!!!!! mv $_eth_ifname to br-lan" > /dev/console
        fi

    done

}
add_iptv_br_iface() {

    local iface="$1"
    local iptv_vid="$2"
    local iptv_prio="$3"
    local eth_vlan_ifaces
    local eth_iface

    local is_port_exist=$(ifconfig -a | grep -wE "$iface\.$iptv_vid")

    if [ -z "$is_port_exist" ]; then
        iptv_echo iptv_shell "add eth if $iface.$iptv_vid, prio: $iptv_prio"
        vlan_add $iface $iptv_vid
    fi
    vlan_set_prio "$iface" "$iptv_vid" "$iptv_prio"
    
    #���iptv vlan id��br-lan�����е�vlan id��591��ͻ
    #�򲻻Ὣeth1.591�ƶ���br-iptv����Ҫ�Ƚ�eth1.591����br-lan
    eth_vlan_ifaces=$(brctl show br-lan | grep "$iface\.")
    for eth_iface in $eth_vlan_ifaces; do
        if [ "$eth_iface" = "$iface.$iptv_vid" ]; then
            iptv_echo iptv_shell "del $eth_iface from br-lan"
            brctl delif "br-lan" "$iface.$iptv_vid"
        fi
    done
    
    brctl addif "br-iptv" "$iface.$iptv_vid"
    ifconfig $iface.$iptv_vid mtu 1500
    ifconfig $iface.$iptv_vid up

    echo 2 > /sys/devices/virtual/net/$iface.$iptv_vid/brport/multicast_router
}

add_del_guest_eth() {

    local exist_if
    local iface

    [ -z "$1" ] && return

    guest_enable=$(uci get wifi.guest.vlan_enable -c /etc/config)
    guest_vid=$(uci get wifi.guest.vlan_id -c /etc/config)

    if [ "$guest_enable" = "0" ] || [ "$guest_vid" = "0" ]; then
        return
    fi

    iface="$real_dev_name.$guest_vid"

    exist_if=$(brctl show br-lan 2>&1 | grep -wE "$iface" | awk '{print $NF}' | tr -d '[ \t]')

    if [ "$1" = "add" ] && [ -z "$exist_if" ]; then
        brctl addif br-lan $iface
    elif [ "$1" == "del" ] && [ -n "$exist_if" ]; then
        brctl delif br-lan $iface
    fi

}

swconfig_set_vlan() {

    local switch_rtl8367s
    switch_rtl8367s=$(lsmod|grep -o "rtl8367s_gsw")
    if [ -n "$switch_rtl8367s" ]; then
        swconfig dev $1 load /etc/vlan.d/vlan
        return
    elif [ -n "$switch_mtk" ]; then
        swconfig_mtk load
        return
    else
        local port_3_check=`ssdk_sh portVlan ingress get 3 | grep CHECK`
        local port_5_check=`ssdk_sh portVlan ingress get 5 | grep CHECK`
     
        swconfig dev $1 load /etc/vlan.d/vlan
    
        if [ -n "$port_3_check" ]; then
            ssdk_sh portVlan ingress set 3 check
        fi
    
        if [ -n "$port_5_check" ]; then
            ssdk_sh portVlan ingress set 5 check
        fi
    
        ssdk_sh portVlan ingress set 2 check
    
        hnat_restart
    fi
}

swconfig_set_vlan_with_reset() {
    #reset vlan and phy
    
    #set reset flag
    cp /etc/vlan.d/vlan  /etc/vlan.d/vlan_reset
    uci -c /etc/vlan.d set vlan_reset.@switch[0].reset="1"
    uci commit -c /etc/vlan.d vlan_reset

    if [ -n "$switch_mtk" ]; then
        swconfig_mtk load vlan_reset
    else
        swconfig dev $1 load /etc/vlan.d/vlan_reset
    fi
    
    return
}

add_iptv_vlan_entry() {
    local vlan_id
    local switch_name
    local wan_eth
    local wan_vid
    local wan_vlan_enable
    local iptv_ports
    local mod_exist
    local vid_test

    vlan_id=$1
    switch_name=$(uci -c /etc/vlan.d get vlan.@switch[0].name)
    wan_eth=$(brctl show br-wan | grep $real_dev_name | awk '{print $NF}')
    wan_vid=${wan_eth#*.}
    wan_vlan_enable=$(uci get network.vlan.enable)
    iptv_ports="${SWITCH_CPU_PORT}t"
    mod_exist=$(lsmod | grep iptv_v2)

    echo "we get wan_eth:$wan_eth wan_vid:$wan_vid" > /dev/console

    local vid=-1
    while true
    do
        vid=$((vid + 1))
        vid_tmp=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].vid)
        echo "we get vid_tmp:$vid_tmp" > /dev/console
        if [ -z "$vid_tmp" ]; then
            break
        elif [ "$vid_tmp" == "$wan_vid" ]; then
            vlan_port=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].ports | awk '{print $2}' | tr -d 't')
        else
            continue
        fi

        if [ -n "$vlan_port" ]; then
            break
        fi
    done

    echo "we get vlan_port:$vlan_port" > /dev/console

    iptv_ports="${SWITCH_CPU_PORT}t ${vlan_port}t"
    uci -c /etc/vlan.d set vlan.iptv="switch_vlan"
    uci -c /etc/vlan.d set vlan.iptv.device="$switch_name"
    uci -c /etc/vlan.d set vlan.iptv.vlan="$vlan_id"
    uci -c /etc/vlan.d set vlan.iptv.vid="$vlan_id"
    uci -c /etc/vlan.d set vlan.iptv.ports="$iptv_ports"

    uci commit -c /etc/vlan.d

    swconfig_set_vlan $switch_name
}

delete_iptv_vlan_entry() {
    local iptv_vlan_info
    local switch_name
    local reset="$1"

    iptv_vlan_info=$(uci -c /etc/vlan.d get vlan.iptv 2>/dev/null)
    switch_name=$(uci -c /etc/vlan.d get vlan.@switch[0].name)
    if [ -n "$iptv_vlan_info" ]; then
        uci -c /etc/vlan.d delete vlan.iptv
        uci commit -c /etc/vlan.d
        if [ -n "${reset}" ] && [ "${reset}" = "1" ]; then
            swconfig_set_vlan_with_reset $switch_name
        else
            swconfig_set_vlan $switch_name
        fi
    fi

}

delete_iptv_vlan_backhaul_entry() {
    local iptv_vlan_info
    local switch_name
    local reset="$1"

    iptv_vlan_info=$(uci -c /etc/vlan.d get vlan.iptv_eth_backhaul 2>/dev/null)
    switch_name=$(uci -c /etc/vlan.d get vlan.@switch[0].name)
    if [ -n "$iptv_vlan_info" ]; then
        uci -c /etc/vlan.d delete vlan.iptv_eth_backhaul
        uci commit -c /etc/vlan.d
        if [ -n "${reset}" ] && [ "${reset}" = "1" ]; then
            swconfig_set_vlan_with_reset $switch_name
        else
            if [ -n "$switch_mtk" ]; then
                local iptv_backhaul_vid
                iptv_backhaul_vid=$(uci -c /etc/vlan.d get vlan.iptv_eth_backhaul.vid 2>/dev/null)
                swconfig_mtk reset $iptv_backhaul_vid
            fi
            swconfig_set_vlan $switch_name
        fi
    fi

}

delete_invalid_iptv_wan_iface() {
    local valid_iface="$1"
    local iptv_vid="$2"
    local iface="$real_dev_name"
    local eth_vlan_ifaces
    local eth_iface
    local bridges="iptv wan"

    local all_eths=""
    local all_vif=""
    all_eths=$(get_all_eth_names)

    config_load network
    config_get internet_vlan_enable vlan enable 0
    config_get internet_vlan_id vlan id
    config_clear
    
    if [ "$internet_vlan_enable" = "1" ] && [ -n "$internet_vlan_id" ] && [ "$internet_vlan_id" != "0" ]; then
        local internet_vlan_if="${iface}\.${internet_vlan_id}"
        all_vif="$all_eths $internet_vlan_if"
    else
        all_vif="$all_eths"
    fi

    eth_vlan_ifaces=$(ifconfig -a | grep "$iface\." | cut -d ' ' -f1)

    for vif in $all_vif; do
        eth_vlan_ifaces=$(echo "$eth_vlan_ifaces" | sed "s/\<${vif}\>//g")
    done

    echo "delete invalid iptv iface, eth_vlan_ifaces:$eth_vlan_ifaces" > /dev/console

    for eth_iface in $eth_vlan_ifaces; do
        #check whether ethiface valid
        # ethiface not valid, delete
        for bridge in $bridges; do
        [ -d "/sys/class/net/br-$bridge/brif/$eth_iface" ] && {

            [ "$valid_iface.$iptv_vid" = "$eth_iface" ] || {
                iptv_echo iptv_shell "delete_invalid_iptv_wan_iface del eth if $eth_iface"
                ifconfig $eth_iface down
                brctl delif "br-$bridge" $eth_iface
                tag=$(echo $eth_iface | awk -F . '{print $NF}')
                vlan_del $iface $tag

                if [ -n "$switch_mtk" ]; then
                    local invalid_vid="${eth_iface:5}"
                    swconfig_mtk reset $invalid_vid
                fi
            } 

        }
        done
    done

}

delete_invalid_lan_vlan_ifaces() {
    local valid_iface="$1"
    local iptv_vid="$2"
    local iface="$real_dev_name"
    local eth_vlan_ifaces
    local eth_iface
    local bridge="lan"

    local all_eths=""
    all_eths=$(get_all_eth_names)

    eth_vlan_ifaces=$(ifconfig -a | grep "$iface\." | cut -d ' ' -f1)
    for vif in $all_eths; do
        eth_vlan_ifaces=$(echo "$eth_vlan_ifaces" | sed "s/\<${vif}\>//g")
    done

    #eth_vlan_ifaces=$(ifconfig -a | grep "$iface\." | cut -d ' ' -f1 | sed "s/\<${eth0}\>//g" | sed "s/\<${eth1}\>//g")

    echo "delete invalid iptv iface, eth_vlan_ifaces:$eth_vlan_ifaces" > /dev/console

    for eth_iface in $eth_vlan_ifaces; do
        #check whether ethiface valid
        # ethiface not valid, delete
        [ -d "/sys/class/net/br-$bridge/brif/$eth_iface" ] && {

            [ "$valid_iface.$iptv_vid" = "$eth_iface" ] || {
                iptv_echo iptv_shell "delete_invalid_lan_vlan_ifaces del eth if $eth_iface"
                ifconfig $eth_iface down
                brctl delif "br-$bridge" $eth_iface
                tag=$(echo $eth_iface | awk -F . '{print $NF}')
                vlan_del $iface $tag

            } 

        }
    done

}

set_brwan_unisolate()
{
    local if_name=""
    local all_eths=""
    all_eths=$(get_all_eth_names)

    for if_name in $all_eths
    do
        if [ -d "/sys/class/net/br-wan/brif/${if_name}" ]; then
            echo 0 > /sys/class/net/br-wan/brif/${if_name}/isolate_mode
        fi
    done
}

get_port_vid(){
    local dest_port="$1"
    local port_tmp
    local vlan_id=""

    local vid=-1
    while true
    do
        vid=$((vid + 1))
        port_tmp=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].ports | awk '{print $2}' | tr -d 't')
        echo "!!!!!!we get port_tmp:$port_tmp" > /dev/console
        if [ -z "$port_tmp" ]; then
            break
        elif [ "$port_tmp" = "$dest_port" ]; then
            vlan_id=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].vid)
            break
        else
            continue
        fi

        if [ -n "$vlan_id" ]; then
            break
        fi
    done
    eval "$2='$vlan_id'"
}

# iptv enable change 0->1 or 1->1
set_iptv_interface() {

    local vlan_id=$1
    local vlan_prio=$2
    local mode=$3
    #FIXME add port params in which used
    local port=$4

    local lan_vids="$(echo $@ | awk '{$1=$2=$3=$4=""; print $0}')"

    wan_detect=$(cat /tmp/wanDetection)

    local port_vid

    if [ "$wan_detect" = "0" ]; then
        delete_invalid_iptv_wan_iface "$real_dev_name" "$vlan_id" #delete invalid vlan interface under br-iptv

        mv_iface_to_lan_except_wan

        if [ "$mode" = "normal" ]; then
            add_iptv_br_iface "$real_dev_name" "$vlan_id" "$vlan_prio"
            if [ -n "$port" ] && [ "$port" != "other" ]; then
                if [ $eth_num -eq 2 ]; then
                    for lan_vid in $lan_vids
                    do
                        if [ -n "$lan_vid" ] && [ "$lan_vid" != "0" ]; then
                            echo "start to mv $real_dev_name.$lan_vid to br-iptv" > /dev/console
                            mv_iface_bridge "$real_dev_name.$lan_vid" "br-lan" "br-iptv"
                            mv_iface_bridge "$real_dev_name.$lan_vid" "br-wan" "br-iptv"
                        fi
                    done

                else
                    for i in $(seq 0 1 $eth_num_seq)
                    do
                        port_mask=$((1<<i))
                        port_index=0
                        for port_num in $iptv_port_num_seq
                        do
                            if [ "$i" = "$port_index" ]; then
                                dst_port="$port_num"
                                break
                            fi
                            port_index=$((port_index+1))
                        done
                        get_port_vid "$dst_port" port_vid
                        if [ $((port_mask&port)) -gt 0 ]; then
                            mv_iface_bridge "$real_dev_name.$port_vid" "br-lan" "br-iptv"
                        else
                            mv_iface_bridge "$real_dev_name.$port_vid" "br-iptv" "br-lan"
                        fi
                    done
                fi                

            elif [ "$port" = "other" ] || [ -z "$port" ]; then
                local iptv_bridge_port
                local device_id=$(getfirm DEV_ID)
                count_all_iptv_ports "$device_id" iptv_bridge_port

                for lan_vid in $lan_vids
                do
                    mv_iface_bridge "$real_dev_name.$lan_vid" "br-wan" "br-lan"
                    if [ "$iptv_bridge_port" == "other" ] || [ -z "$iptv_bridge_port" ]; then
                        mv_iface_bridge "$real_dev_name.$lan_vid" "br-lan" "br-iptv"
                    fi
                done
            fi

            add_iptv_vlan_entry $vlan_id

            hyctl detach br-wan

        elif [ "$mode" = "bridge" ]; then
            echo "!!!!!! BRIDGE MODE , port is $port" > /dev/console
            if [ -n "$port" ] && [ "$port" != "other" ]; then
                echo "!!!!!! BRIDGE MODE , try to move eth1.2/eth1.3/eth1.4 to br-wan" > /dev/console
                if [ $eth_num -eq 2 ]; then
                    for lan_vid in $lan_vids
                    do
                        mv_iface_bridge "$real_dev_name.$lan_vid" "br-iptv" "br-lan"
                        mv_iface_bridge "$real_dev_name.$lan_vid" "br-lan" "br-wan"
    
                    done

                else
                    for i in $(seq 0 1 $eth_num_seq)
                    do
                        port_mask=$((1<<i))
                        port_index=0
                        for port_num in $iptv_port_num_seq
                        do
                            if [ "$i" = "$port_index" ]; then
                                dst_port="$port_num"
                                break
                            fi
                            port_index=$((port_index+1))
                        done
                        get_port_vid "$dst_port" port_vid
                        if [ $((port_mask&port)) -gt 0 ]; then
                            mv_iface_bridge "$real_dev_name.$port_vid" "none" "br-wan"
                        fi
                    done
                fi        

            elif [ "$port" = "other" ] || [ -z "$port" ]; then
                local iptv_bridge_port
                local device_id=$(getfirm DEV_ID)
                count_all_iptv_ports "$device_id" iptv_bridge_port

                for lan_vid in $lan_vids
                do
                    mv_iface_bridge "$real_dev_name.$lan_vid" "br-iptv" "br-lan"
                    if [ "$iptv_bridge_port" == "other" ] || [ -z "$iptv_bridge_port" ]; then
                        mv_iface_bridge "$real_dev_name.$lan_vid" "br-lan" "br-wan"
                    fi
                done
            fi

            set_brwan_unisolate

            delete_iptv_vlan_entry

            hyctl attach br-wan
            ubus send apsd.configure "{}"
        fi

    else

        delete_invalid_iptv_wan_iface "none" "$vlan_id" #delete all vlan interface under br-iptv

        if [ "$mode" = "normal" ]; then
            delete_iptv_vlan_entry
        fi
        hyctl detach br-wan
    fi

}




touch_section() {
## TODO: Do not use static index number, name it.
    local section_name
    section_name=$(uci -c /etc/vlan.d get vlan.iptv_eth_backhaul 2>/dev/null)
    switch_name=$(uci -c /etc/vlan.d get vlan.@switch[0].name)
    if [ "$section_name" != "switch_vlan" ]; then
        uci -c /etc/vlan.d set vlan.iptv_eth_backhaul="switch_vlan"
        uci -c /etc/vlan.d set vlan.iptv_eth_backhaul.device="$switch_name"
   fi
}

get_vid_port(){
    local dest_vid="$1"
    local vid_tmp
    local vlan_port=""

    local vid=-1
    while true
    do
        vid=$((vid + 1))
        vid_tmp=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].vid)
        echo "!!!!!!we get vid_tmp:$vid_tmp" > /dev/console
        if [ -z "$vid_tmp" ]; then
            break
        elif [ "$vid_tmp" = "$dest_vid" ]; then
            vlan_port=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].ports | awk '{print $2}' | tr -d 't')
        else
            continue
        fi

        if [ -n "$vlan_port" ]; then
            break
        fi
    done
	eval "$2='$vlan_port'"
}

set_iptv_backhaul_vlan() {
    #FIXME add params
    local iptv_enable=$1
    local role=$2
    local vlan_id=$3
    #TODO bridge mode del the backhaul iptv vlan
    local mode=$4
    local port=$5
	local plc_iptv_backhaul_vid=$6
    local lan_vids

    if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
        lan_vids="$(echo $@ | awk '{$1=$2=$3=$4=$5=$6=""; print $0}')"
    else
        lan_vids="$(echo $@ | awk '{$1=$2=$3=$4=$5=""; print $0}')"
    fi

    local port_str
    local lan_port
    if [ "$role" = "ap" ]; then
        port_str="${SWITCH_CPU_PORT}t"
        for lan_vid in $lan_vids
        do
            get_vid_port "$lan_vid" lan_port

            for i in $(seq 0 1 $eth_num_seq)
            do
                port_index=0
                port_mask=$((1<<i))
                if [ $((port_mask&port)) -eq 0 ]; then
                    for port_num in $iptv_port_num_seq
                    do
                        if [ "$i" = "$port_index" ]; then
                            if [ "$port_num" = "$lan_port" ]; then
                                append port_str "${port_num}t"
                                break
                            fi
                        fi
                        port_index=$((port_index+1))
                    done
                fi
            done
        done
    else
        if [ "$port" != "other" ]; then
            port_str="${SWITCH_CPU_PORT}t"
            for i in $(seq 0 1 $eth_num_seq)
            do
                port_mask=$((1<<i))
                if [ $((port_mask&port)) -eq 0 ]; then
                    port_index=0
                    for port_num in $iptv_port_num_seq
                    do
                        if [ "$i" = "$port_index" ]; then
                            append port_str "${port_num}t"
                            break
                        fi
                        port_index=$((port_index+1))
                    done
                fi
            done
        elif [ "$iptv_enable" = "1" ] || [ "$mode" = "bridge" ]; then
            port_str="${SWITCH_CPU_PORT}t"
            for port_num in $iptv_port_num_seq
            do
                append port_str "${port_num}t"
            done
        fi
    fi
    echo "!!!!!!!! iptv_backhaul_vlan port_str is ${port_str}" > /dev/console
    local vlan_support=$(get_switch_vlan_enable)

    if [ "$vlan_support" == "yes" ] && [ -n "${port_str}" ] && [ -n "$vlan_id" ]; then
        touch_section
        uci -c /etc/vlan.d set vlan.iptv_eth_backhaul.vid="$vlan_id"
        uci -c /etc/vlan.d set vlan.iptv_eth_backhaul.vlan="$vlan_id"
        if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
            echo "set plc vlan.d/vlan" > /dev/console
            uci -c /etc/vlan.d set vlan.plc_iptv.vid="$plc_iptv_backhaul_vid"
            uci -c /etc/vlan.d set vlan.plc_iptv.vlan="$plc_iptv_backhaul_vid"
        fi
        #FIXME do not use fix port
        uci -c /etc/vlan.d set vlan.iptv_eth_backhaul.ports="$port_str"
        uci commit -c /etc/vlan.d
        #FIXME do not use swconfig
        #swconfig dev $switch_name load /etc/vlan.d/vlan
        if [ "$role" = "re" ]; then
            swconfig_set_vlan_with_reset ${switch_name}
        else
            swconfig_set_vlan ${switch_name}
        fi
    fi
}

add_backhaul_eth_iptv() {
    local ethiface="$real_dev_name"
    local id=$1
    local mode=$2
    local plc_iptv_id=$3
    local interface
    local ifname
    local vlan_support
    local br_name

    if [ "$mode" = "bridge" ]; then
	br_name="br-wan"
    else
	br_name="br-iptv"
    fi

    vlan_support=$(get_switch_vlan_enable)
    if [ "$id" != "0" ]; then 
        if [ -n "$ethiface" ]; then
            for interface in $ethiface; do
                ifname=`ifconfig 2>&1 | grep "$interface.$id" | cut -d ' ' -f1`
                plc_ifname=`ifconfig 2>&1 | grep "$interface.$plc_iptv_id" | cut -d ' ' -f1`
                if [ -z "$ifname" ]; then
                    iptv_echo iptv_shell  "add eth if $interface.$id"
                    vlan_add $interface $id
                    brctl addif "$br_name" "$interface.$id"
                    ifconfig $interface.$id mtu 1500
                    ifconfig $interface.$id allmulti
                    ifconfig $interface.$id up

                else
                    local is_port_exist=$(ifconfig -a | grep "$interface\.$id")
                    if [ -z "$is_port_exist" ]; then
                        vlan_add $interface $id
                        brctl addif "$br_name" "$interface.$id"
                        ifconfig $interface.$id mtu 1500
                        ifconfig $interface.$id allmulti
                        ifconfig $interface.$id up
                    else
                        local is_port_exist_iptv=$(brctl show $br_name | grep "$interface\.$id")
                        if [ -z "$is_port_exist_iptv" ]; then
                            brctl addif "$br_name" "$interface.$id"
                        fi
                        iptv_echo iptv_shell "$interface.$id exist, do not add iptv backhaul iface" 
                    fi
                fi

                #workaround
                local need_add_plc_iptv="1"
                config_load repacd
                config_get device_type repacd DeviceType
                config_get plc_active repacd TrafficPlcActive
                config_get eth_active repacd TrafficEthActive
                config_clear

                echo "!!!!!device_type is $device_type, plc_active is $plc_active, eth_active is $eth_active" > /dev/console
                if [ "$device_type" = "RE" ] && [ "$plc_active" = "0" ] && [ "$eth_active" = "1" ];then
                    echo "!!!!!is RE and is eth backhaul,donot add eth1.391" > /dev/console
                    need_add_plc_iptv="0"
                fi

                if [ "$plc_enable" = "1" ] && [ "$need_add_plc_iptv" = "1" ]; then
                    if [ -z "$plc_ifname" ]; then
                        iptv_echo iptv_shell  "add plc eth if $interface.$plc_iptv_id"
                        vconfig add $interface $plc_iptv_id
                        brctl addif "$br_name" "$interface.$plc_iptv_id"
                        ifconfig $interface.$plc_iptv_id mtu 1500
                        ifconfig $interface.$plc_iptv_id allmulti
                        ifconfig $interface.$plc_iptv_id up
                    else
                        local is_port_exist_plc=$(ifconfig -a | grep "$interface\.$plc_iptv_id")
                        if [ -z "$is_port_exist_plc" ]; then
                            vconfig add $interface $plc_iptv_id
                            brctl addif "$br_name" "$interface.$plc_iptv_id"
                            ifconfig $interface.$plc_iptv_id mtu 1500
                            ifconfig $interface.$plc_iptv_id allmulti
                            ifconfig $interface.$plc_iptv_id up
                        else
                            local is_port_exist_plc_iptv=$(brctl show $br_name | grep "$interface\.$plc_iptv_id")
                            if [ -z "$is_port_exist_plc_iptv" ]; then
                                brctl addif "$br_name" "$interface.$plc_iptv_id"
                            fi
                            iptv_echo iptv_shell "$interface.$plc_iptv_id exist, do not add plc iptv backhaul iface" 
                        fi
                    fi
                    vconfig set_egress_map "$interface.$plc_iptv_id" 0 $iptv_prio
                fi
                vlan_set_prio $interface $id $iptv_prio
            done
        fi
    fi
}


count_self_iptv_ports() {
	local device_id="$1"
	local self_iptv_portmap=0
	uci_load iptv_v2

        [ -z "$CONFIG_SECTIONS" ] && {
		eval "$2='other'"
		return 
	}

        for section in ${CONFIG_SECTIONS}; do
                config_get cfgtype "$section" TYPE
                [ "$cfgtype" != "ports" ] && continue
                
		config_get entry_devid "$section" "device_id"
		config_get entry_enable "$section" "enable" "0"
		config_get entry_port "$section" "port" "-1"
		if [ "$entry_enable" = "1" ] && [ "$device_id" = "$entry_devid" ] && [ "$entry_port" -ge 0 ]; then
			local port_mask=$((1<<entry_port))
			self_iptv_portmap=$((self_iptv_portmap|port_mask))
		fi
        done

	if [ "$self_iptv_portmap" -eq "0" ]; then
		eval "$2='other'"
		return 
	fi

	# self_iptv_portmap=$((self_iptv_portmap-1))
	eval "$2='$self_iptv_portmap'"
	return 
}

count_all_iptv_ports() {
	local device_id="$1"
	local self_iptv_portmap=0
	uci_load iptv_v2

        [ -z "$CONFIG_SECTIONS" ] && {
		eval "$2='other'"
		return 
	}

        for section in ${CONFIG_SECTIONS}; do
                config_get cfgtype "$section" TYPE
                [ "$cfgtype" != "ports" ] && continue
                
		config_get entry_devid "$section" "device_id"
		config_get entry_enable "$section" "enable" "0"
		config_get entry_port "$section" "port" "-1"
		if [ "$entry_enable" = "1" ] && [ "$entry_port" -ge 0 ]; then
			local port_mask=$((1<<entry_port))
			self_iptv_portmap=$((self_iptv_portmap|port_mask))
		fi
        done

	if [ "$self_iptv_portmap" -eq "0" ]; then
		eval "$2='other'"
		return 
	fi

	# self_iptv_portmap=$((self_iptv_portmap-1))
	eval "$2='$self_iptv_portmap'"
	return 
}

__iptv_check_device_mode() {
    local config="$1"
    local enabled devid
    local role

   config_get enabled "$config" enable
   if [ "$enabled" != "0" ]; then
	config_get devid "$config" device_id
	config_load bind_device_list
	config_get role $devid role
	if [ "$role" = "RE" ]; then
		eval "$2='0'"
	fi

   fi
}


check_iptv_only_on_ap() {
    local is_iptv_ap_only="1"

    config_load iptv_v2
    config_foreach __iptv_check_device_mode ports is_iptv_ap_only

    if [ "$is_iptv_ap_only" = "1" ];then
	return 0
    else
	return 1
    fi
}


add_fap_backhaul_eth() {
    local backhaul_id=$1
    local prio=$2
    local mode=$3
    local port=$4
    #FIXME please insert the lan_vid
	local plc_iptv_backhaul_vid=$5
    local lan_vids

    if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
        lan_vids="$(echo $@ | awk '{$1=$2=$3=$4=$5=""; print $0}')"
    else
        lan_vids="$(echo $@ | awk '{$1=$2=$3=$4=""; print $0}')"
    fi

    if check_iptv_only_on_ap ; then
	iptv_echo iptv_shell "ALL iptv port are on FAP, on nedd to add eth iptv backhaul. "
	return
    fi

    if [ $eth_num -eq 2 ] && [ "$port" != "other" ]; then
        iptv_echo iptv_shell "one eth in br-wan and another in br-iptv, no eth iptv backhaul"
    else
        if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
            add_backhaul_eth_iptv  "$backhaul_id" "$mode" "$plc_iptv_backhaul_vid"
            set_iptv_backhaul_vlan "1" "ap" "$backhaul_id" "$mode" "$port" "$plc_iptv_backhaul_vid" $lan_vids 
        else
            add_backhaul_eth_iptv  "$backhaul_id" "$mode"
            set_iptv_backhaul_vlan "1" "ap" "$backhaul_id" "$mode" "$port" $lan_vids
        fi
    fi
}


set_re_iptv_interface() {
    local vlan_id=$1
    local mode=$2
    local port=$3
    local plc_iptv_backhaul_vid=$4

    local reset="1"

    echo "!!!!!! set_re_iptv_interface, port : $port" > /dev/console
    for i in $(seq 0 1 $eth_num_seq)
    do
        if_index=0
        for iface_name in $iptv_port_name_seq
        do
            if [ "$i" = "$if_index" ]; then
                dst_port="$iface_name"
                break
            fi
            if_index=$((if_index+1))
        done
        port_mask=$((1<<i))
        if [ $((port_mask&port)) -gt 0 ]; then
            mv_iface_bridge "$dst_port" "br-lan" "br-iptv"
        else
            mv_iface_bridge "$dst_port" "br-iptv" "br-lan"
        fi
    done
    if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
        add_backhaul_eth_iptv "$vlan_id" "$mode" "$plc_iptv_backhaul_vid"
    else
        add_backhaul_eth_iptv "$vlan_id" "$mode"
    fi
    add_del_guest_eth "add"

    lock /var/run/vlan.lock

    delete_iptv_vlan_entry "${reset}"

    lock -u /var/run/vlan.lock

}


__setup_re_iptv() {
    #id means backhaul_id
    local backhaul_id="$1"
    local prio="$2"
    local mode="$3"
    local port="$4"
    local iptv_enable="$5"
    local plc_iptv_backhaul_vid="$6"

    if [ -n "$backhaul_id" ]; then
        if [ "$iptv_enable" = "1" ] || [ "$mode" = "bridge" ]; then
            if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
                set_re_iptv_interface "$backhaul_id" "normal" "$port" "$plc_iptv_backhaul_vid"
            else
                set_re_iptv_interface "$backhaul_id" "normal" "$port"
            fi
        else
            if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
                set_re_iptv_interface "$backhaul_id" "normal" "other" "$plc_iptv_backhaul_vid"
            else
                set_re_iptv_interface "$backhaul_id" "normal" "other"
            fi
        fi
        if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
            set_iptv_backhaul_vlan "$iptv_enable" "re" "$backhaul_id" "$mode" "$port" "$plc_iptv_backhaul_vid" ""
        else
            set_iptv_backhaul_vlan "$iptv_enable" "re" "$backhaul_id" "$mode" "$port" ""
        fi
    else
        iptv_echo iptv_shell "backhaul_id is null, invaild input in setup_iptv function"
    fi
}

#clear_re_bridge() {
#    local iface=$1
#    is_iface_at_lan=`brctl show br-lan | grep $iface | grep -v $iface.`
#    is_iface_at_iptv=`brctl show br-iptv | grep $iface | grep -v $iface.`
#    
#}

clear_iptv() {

    local mode="$1"
    local reset="1"

    lock /var/run/vlan.lock

    delete_iptv_vlan_backhaul_entry
    delete_iptv_vlan_entry "${reset}"

    lock -u /var/run/vlan.lock
}

destroy_iptv() {

    trap "" INT TERM ABRT QUIT ALRM

    local id="$1"
    local mode="$2"
    local lan_vids=
    local br

    br=$(brctl show | grep br-iptv)

    if [ -n "$br" ] && [ "$mode" = "normal" ]; then
        echo "!!!!!! destroy_iptv, move eth1.2/eth1.3/eth1.4 from br-iptv->br-lan" > /dev/console
        for iface_name in $iptv_port_name_seq
        do
            mv_iface_bridge "$iface_name" "br-iptv" "br-lan"
        done

        delete_invalid_iptv_wan_iface "none" "$vlan_id" #delete all vlan interface under br-iptv
        rmmod /lib/modules/$LINUX_VERSION/iptv_v2.ko
    fi

    wan_detect=$(cat /tmp/wanDetection)
    if [ "$wan_detect" = "0" ]; then
        local lan_vids="$(echo $@ | awk '{$1=$2=""; print $0}')"
        for lan_vid in $lan_vids
        do
            mv_iface_bridge "$real_dev_name.$lan_vid" "br-wan" "br-lan"
        done
    fi

    lock /var/run/vlan.lock

    delete_iptv_vlan_entry

    lock -u /var/run/vlan.lock

    add_del_guest_eth "add"

    hyctl detach br-wan

}

setup_iptv() {

    local id="$1"
    local prio="$2"
    local mode="$3"
    local port="$4"
    local backhaul_id="$5"
	local plc_iptv_backhaul_vid="$6"

    local lan_vids
    if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
        lan_vids="$(echo $@ | awk '{$1=$2=$3=$4=$5=$6=""; print $0}')"
    else
        lan_vids="$(echo $@ | awk '{$1=$2=$3=$4=$5=""; print $0}')"
    fi
    local wan_detect=$(cat /tmp/wanDetection)

    local br=$(brctl show | grep br-iptv)

    if [ -z "$br" ]; then
        brctl addbr br-iptv
        ifconfig br-iptv mtu 1500
        ifconfig br-iptv up
    fi

	echo 0 > /sys/devices/virtual/net/br-iptv/bridge/multicast_snooping
    
    echo "start to set iptv interface id:$id prio:$prio mode:$mode port: $port lan_vids:$lan_vids" > /dev/console
    
    add_del_guest_eth "del"
    rmmod /lib/modules/$LINUX_VERSION/guest_network.ko

    lock /var/run/vlan.lock

    set_iptv_interface "$id" "$prio" "$mode" "$port" $lan_vids

    if [ "$wan_detect" = "0" ]; then
        add_fap_backhaul_eth "$backhaul_id" "$prio" "$mode" "$port" $lan_vids
		if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
			add_fap_backhaul_eth "$backhaul_id" "$prio" "$mode" "$port" "$plc_iptv_backhaul_vid" $lan_vids 
		else
			add_fap_backhaul_eth "$backhaul_id" "$prio" "$mode" "$port" $lan_vids
		fi
    fi

    lock -u /var/run/vlan.lock

    add_del_guest_eth "add"
    
}
