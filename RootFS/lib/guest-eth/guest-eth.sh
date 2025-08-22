#!/bin/sh

. /usr/lib/eth-encap/eth_encap.sh
[ -f "/lib/switch/core.sh" ] && . /lib/switch/core.sh

DEBUG_OUTOUT=1

LINUX_VERSION=$(uname -r)

local switch_rtl8367s

switch_rtl8367s=$(lsmod|grep -o "rtl8367s_gsw")
switch_mtk=$(lsmod|grep -o "raeth")

SWITCH_CPU_PORT=$(get_cpu_port_id)

eth_num=$(get_eth_port_num)

guest_echo() {
    if [ "$DEBUG_OUTOUT" -gt 0 ]; then
            echo "${1}: ""$2"> /dev/console
        fi
}

add_guest_vlan_entry() {

    if [ -n "$switch_rtl8367s" ] || [ -n "$switch_mtk" ]; then

        local vlan_id=$1
        local guest_port=$2
        local wan_detect=$(cat /tmp/wanDetection)
    
        switch_name=$(uci -c /etc/vlan.d get vlan.@switch[0].name)
    
        config_load repacd
        config_get device_type repacd DeviceType 'RE'
    
        uci -c /etc/vlan.d set vlan.guest=switch_vlan
        uci -c /etc/vlan.d set vlan.guest.device="$switch_name"
        uci -c /etc/vlan.d set vlan.guest.vlan="$vlan_id"
        uci -c /etc/vlan.d set vlan.guest.vid="$vlan_id"
    
        echo "!!!!!! device_type is $device_type, wan_detect is $wan_detect" > /dev/console
    
        port_with_tag=$(get_all_eth_port_with_tag)
    
        if [ "$device_type" == "RE" ] && [ "$wan_detect" == "1" ]; then
            uci -c /etc/vlan.d set vlan.guest.ports="${SWITCH_CPU_PORT}t $port_with_tag"
        else
            uci -c /etc/vlan.d set vlan.guest.ports="$guest_port"
        fi
    
        uci commit -c /etc/vlan.d
    
        if [ -n "$switch_mtk" ]; then
            swconfig_mtk load
        elif [ -x "/sbin/swconfig" ]; then
            swconfig dev $switch_name load /etc/vlan.d/vlan
        fi
    else

        local vlan_id=$1

        switch_name=$(uci -c /etc/vlan.d get vlan.@switch[0].name)

        uci -c /etc/vlan.d set vlan.guest=switch_vlan
        uci -c /etc/vlan.d set vlan.guest.device="$switch_name"
        uci -c /etc/vlan.d set vlan.guest.vlan="3"
        uci -c /etc/vlan.d set vlan.guest.vid="$vlan_id"
        uci -c /etc/vlan.d set vlan.guest.ports="0t"

        uci commit -c /etc/vlan.d
        swconfig dev $switch_name load /etc/vlan.d/vlan

    fi
}

del_invalid_guest_eth() {

    local ifnames
    local vlan_id
    local eth_vlan_ifaces
    local eth_iface
    local iface
    
    ifnames=$(get_all_eth_names)

    config_load wifi
    config_get vlan_id guest vlan_id    #vlan for guest
    config_clear

    config_load network
    config_get wan_vid vlan id "0"   #vlan for dial
    config_clear

    config_load iptv_v2
    config_get iptv_enable info enable "0"
    config_get iptv_vid info iptv_vid "0"
    config_get iptv_backhaul_vid info iptv_backhaul_vid "491"
    config_clear

    real_dev_name=$(get_sgmac_eth_name)

    config_load plc
    config_get plc_enable config Enabled "0"
    config_clear

    if [ "$wan_vid" != "0" ]; then
        ifnames="$ifnames $real_dev_name.$wan_vid"
    fi

    if [ "$vlan_id" != "0" ]; then
        ifnames="$ifnames $real_dev_name.$vlan_id"
    fi

    if [ "$iptv_enable" != "0" ] && [ "$iptv_vid" != "0" ]; then
        ifnames="$ifnames $real_dev_name.$iptv_vid"
    fi

    if [ "$iptv_backhaul_vid" != "0" ]; then
        ifnames="$ifnames $real_dev_name.$iptv_backhaul_vid"
    fi

    if [ -n "$switch_rtl8367s" ] && [ "$plc_enable" != "0" ]; then
        config_load plc_sync
        config_get plc_vlan_id vlan vlan_id "5"
        config_get hst_vlan_id vlan backhaul_vlan_id "191"
        config_get gst_vlan_id vlan guest_vlan_id "291"
        config_get iptv_vlan_id vlan iptv_vlan_id "391"
        config_clear
        ifnames="$ifnames eth1.$plc_vlan_id"
        ifnames="$ifnames eth1.$hst_vlan_id"
        ifnames="$ifnames eth1.$gst_vlan_id"
        ifnames="$ifnames eth1.$iptv_vlan_id"
    fi

    eth_vlan_ifaces=$(ifconfig -a| grep "$real_dev_name\." | cut -d ' ' -f1 | tr "\n" " ")

    echo "!!!!!!!!!!!!!! ifnames:" "$ifnames" > /dev/console
    echo "!!!!!!!!!!!!!! eth_vlan_ifaces:" "$eth_vlan_ifaces" > /dev/console

    for eth_iface in $eth_vlan_ifaces; do
        result=$(echo $ifnames | grep "$eth_iface")
        echo "!!!!!!!! result" "$result" > /dev/console
        if [ -z "$result" ]; then
            echo "!!!!!!!! del eth if" "$eth_iface" > /dev/console
            ifconfig $eth_iface down
            brctl delif br-lan $eth_iface
            tag=$(echo $eth_iface | awk -F . '{print $NF}')
            vlan_del $real_dev_name $tag
        fi
    done
}

hnat_restart()
{
    started=$(ssdk_sh ip intfentry show | grep mac_addr)
    if [ -n "$started" ]; then
        /usr/sbin/qca-hnat stop
        /usr/sbin/qca-hnat start
        sh /usr/lib/wanDetect/cp_dir.sh /tmp/qca_switch/ /proc/qca_switch/
    fi
}

switch_guest_config() {
    local device_type=$1
    local vlan_enable=$2
    local vlan_id=$3
    local guest_enable=$4

    local port_3_check
    local port_5_check
    local mod_exist
    local master_vid

    local wan_detect
    local guest_ports="${SWITCH_CPU_PORT}t"
    local wan_id

    config_load sysmode
    config_get system_mode sysmode mode "Router"

    config_load iptv_v2
    config_get iptv_enable info enable "0"
    config_get iptv_vid info iptv_vid "0"
    config_clear

    guest_echo guest-eth "guest-eth start vlan_enable:$vlan_enable, vlan_id:$vlan_id"

    if [ "$vlan_enable" == '0' -o "$vlan_id" == '0' ]; then
        return 0;
    fi

    real_dev_name=$(get_sgmac_eth_name)

    wan_detect=$(cat /tmp/wanDetection)

    if [ -n "$switch_rtl8367s" ] || [ -n "$switch_mtk" ]; then
        wan_dev=$(brctl show br-wan | grep "$real_dev_name")
        if [ "$wan_detect" == "0" ]; then
            del_invalid_guest_eth
            add_eth_guest "$real_dev_name"
            wan_id=${wan_dev#*$real_dev_name.}
            local vid=-1
            local vlan_num=0
            while true
            do
                vid=$(($vid + 1))
                vlan_name=$(uci -c /etc/vlan.d show vlan.@switch_vlan[$vid] | head -n1 | cut -d = -f 1 | cut -d . -f 2 | cut -c 1-4)
                if [ -z "$vlan_name" ] || [ $vlan_num -ge $eth_num ]; then
                    break
                fi
                if [ "$vlan_name" == "vlan" ]; then
                    vlan_num=$(($vlan_num + 1))
                    vid_tmp=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].vid)
                    echo "we get vid_tmp:$vid_tmp" > /dev/console
                    if [ -z "$vid_tmp" ]; then
                        break
                    elif [ "$vid_tmp" != "$wan_id" ]; then
                        g_ports=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].ports)
                        g_port=$(echo "$g_ports" | cut -d ' ' -f2)
                        guest_ports="${guest_ports} ${g_port}t"
                    else
                        continue
                    fi

#                if [ -n "$guest_ports" ]; then
#                    break
#                fi
                fi
            done
        fi
	echo "we get guest_ports $guest_ports" > /dev/console
        add_guest_vlan_entry $vlan_id "$guest_ports"
        
        if [ -z "$wan_dev" ] && [ "$system_mode" != "AP" ]; then
            del_invalid_guest_eth
            add_eth_guest "$real_dev_name"
        fi
    else
        if [ "$wan_detect" == "0" ]; then
            port_3_check=`ssdk_sh portVlan ingress get 3 | grep CHECK`
            port_5_check=`ssdk_sh portVlan ingress get 5 | grep CHECK`
            master_vid=0
    
            if [ "$iptv_enalbe" == "0" ]; then
                mod_exist=`lsmod | grep guest_network`
                if [ -z "$mod_exist" ]; then
                    guest_echo guest-eth "insmod $vlan_id and 0"
                    insmod /lib/modules/3.3.8/guest_network.ko br_name=br-wan
                    sleep 1
                    echo "$vlan_id to guest_vid" > /dev/console
                    echo "$vlan_id" > /proc/guest_network/guest_vid
                    echo "$master_vid" > /proc/guest_network/master_vid
                else
                    echo "$vlan_id to guest_vid" > /dev/console
                    echo "$vlan_id" > /proc/guest_network/guest_vid
                fi
            fi
    
            del_invalid_guest_eth
            add_eth_guest "eth0"
    
        elif [ "$wan_detect" == "1" ]; then
    
            wan_dev=$(brctl show br-wan | grep eth0)
            if [ -z "$wan_dev" ]; then
                port_3_check="CHECK"
                port_5_check="CHECK"
                master_vid=0
    
                device_mode=$(uci get wanDetect.settings.mode)
                echo "!!!guest_network mode:$device_mode !!!!!!!!!!!" > /dev/console
                if [ "$device_mode" == "apmode" ]; then
                    br_name=br-ap
    	    else
                    br_name=br-lan
                fi
    
                mod_exist=`lsmod | grep guest_network`
                if [ -z "$mod_exist" ]; then
                    guest_echo guest-eth "insmod $vlan_id and 0"
                    insmod /lib/modules/3.3.8/guest_network.ko br_name=$br_name
                    sleep 1
                    echo "$vlan_id to guest_vid" > /dev/console
                    echo "$vlan_id" > /proc/guest_network/guest_vid
                    echo "$master_vid" > /proc/guest_network/master_vid
                else
                    echo "$vlan_id to guest_vid" > /dev/console
                    echo "$vlan_id" > /proc/guest_network/guest_vid
                    echo "$master_vid" > /proc/guest_network/master_vid
                fi
            else
                port_3_check=`ssdk_sh portVlan ingress get 3 | grep CHECK`
                port_5_check=`ssdk_sh portVlan ingress get 5 | grep CHECK`
                mod_exist=`lsmod | grep guest_network`
                if [ -n "$mod_exist" ]; then
                    guest_echo guest-eth "rmmod guest-network"
                    rmmod /lib/modules/3.3.8/guest_network.ko
                fi
    
            fi
    
        fi 
    
        lock /var/run/vlan.lock
        
        if [ -f "/etc/init.d/plc_vlan" ]; then
            . /etc/init.d/plc_vlan
            plc_vlan_reload
            #add_guest_vlan_entry $vlan_id
            #hnat_restart
            #ssdk_sh fdb portLearn set 0 disable
            #ssdk_sh fdb portLearn set 2 disable
            #ssdk_sh fdb portLearn set 3 disable
            #ssdk_sh fdb portLearn set 5 disable
            #ssdk_sh fdb entry flush 1
            wan_dev=$(brctl show br-wan | grep eth0)
            if [ -z "$wan_dev" ]; then
                if [ "$system_mode" != "AP" ]; then
                    ssdk_sh debug reg set 0x620 0x88004f0 4
                    ssdk_sh debug reg set 0x98 0x1aaaa 4
                    ssdk_sh debug reg set 0x9c 0x2 4
                fi
                del_invalid_guest_eth
                add_eth_guest "eth0"
                echo "$vlan_id" > /proc/guest_network/guest_vid
            fi
    
            ssdk_sh portVlan ingress set 2 check
        else
            add_guest_vlan_entry $vlan_id
            hnat_restart
            ssdk_sh fdb entry flush 1
            ssdk_sh fdb portLearn set 0 disable
            ssdk_sh fdb portLearn set 3 disable
            ssdk_sh fdb portLearn set 5 disable
            wan_dev=$(brctl show br-wan | grep eth0)
            if [ -z "$wan_dev" -a "$system_mode" != "AP" ]; then
                ssdk_sh debug reg set 0x620 0x88004f0 4
                ssdk_sh debug reg set 0x98 0x1aaaa 4
                ssdk_sh debug reg set 0x9c 0x2 4
                del_invalid_guest_eth
                add_eth_guest "eth0"
                echo "$vlan_id" > /proc/guest_network/guest_vid
            fi	
        fi
    
    
        if [ -n "$port_3_check" ]; then
            guest_echo guest-eth "set port 3 to check"
            ssdk_sh portVlan ingress set 3 check
        fi
    
        if [ -n "$port_5_check" ]; then
            guest_echo guest-eth "set port 5 to check"
            ssdk_sh portVlan ingress set 5 check
        fi
    
        lock -u /var/run/vlan.lock

    fi    
}

switch_guest_clear() {
    
    switch_name=$(uci -c /etc/vlan.d get vlan.@switch[0].name)

    lock /var/run/vlan.lock

    uci -c /etc/vlan.d delete vlan.guest

    uci commit -c /etc/vlan.d
    if [ -n "$switch_mtk" ]; then
        swconfig_mtk load
    else
        swconfig dev $switch_name load /etc/vlan.d/vlan
    fi
    del_invalid_guest_eth "lan" "none"

    lock -u /var/run/vlan.lock
}

add_eth_guest () {
    local interface=$1
    local network
    local id
    local ifname

    id=$(uci get wifi.guest.vlan_id -c /etc/config)

    config_load repacd
    config_get network repacd ManagedNetwork 'lan'

    if [ -z "$interface" ]; then
        return 0;
    fi

    ifname=$(ifconfig 2>&1 | grep "$interface.$id" | cut -d ' ' -f1)
    if [ -z "$ifname" ]; then
        echo "add eth if" "$interface.$id" > /dev/console
        vlan_add $interface $id
	#guest_mac=$(ifconfig br-guest | grep HWaddr | cut -d ' ' -f 7)
	#ifconfig $interface.$id hw ether $guest_mac
        brctl addif "br-$network" "$interface.$id"
        ifconfig $interface.$id mtu 1500
        ifconfig $interface.$id up
    fi
}
