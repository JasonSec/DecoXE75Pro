#!/bin/sh

. /lib/functions.sh
. /lib/guest-eth/guest-eth.sh

LINUX_VERSION=$(uname -r)
local switch_rtl8367s

switch_rtl8367s=$(lsmod|grep -o "rtl8367s_gsw")
switch_mtk=$(lsmod|grep -o "raeth")

SWITCH_CPU_PORT=$(get_cpu_port_id)

eth_num=$(get_eth_port_num)

set_guest_vlan() {

    local guest_enable
    local guest_vid
    local master_vid=$1
    local master_port=$2

    local wan_detect
    local wan_dev
    local wan_id
    local guest_ports="${SWITCH_CPU_PORT}t"
    local real_dev_name=

    guest_enable=$(uci get wifi.guest.vlan_enable -c /etc/config)
    guest_vid=$(uci get wifi.guest.vlan_id -c /etc/config)

    real_dev_name=$(get_sgmac_eth_name)

    if [ "$guest_enable" == "0" -o "$guest_vid" == "0" ]; then
        return 0
    fi

    echo "set port $master_port to check param:[$guest_vid] [$master_vid]" > /dev/console 

    if [ -n "$switch_rtl8367s" ] || [ -n "$switch_mtk" ]; then
        ifname=$(ifconfig 2>&1 | grep "$real_dev_name.$guest_vid" | cut -d ' ' -f1)
        if [ -z "$ifname" ]; then
            echo "add eth if" "$real_dev_name.$guest_vid" > /dev/console
            vlan_add $real_dev_name $guest_vid
            brctl addif "br-lan" "$real_dev_name.$guest_vid"
            ifconfig "$real_dev_name.$guest_vid" mtu 1500
            ifconfig "$real_dev_name.$guest_vid" up
            
            wan_detect=$(cat /tmp/wanDetection)

            if [ "$wan_detect" == "0" ]; then
                wan_dev=$(brctl show br-wan | grep $real_dev_name)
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

#                    if [ -n "$guest_ports" ]; then
#                        break
#                    fi
                    fi
                done
            fi
            echo "we get guest_ports $guest_ports" > /dev/console
            add_guest_vlan_entry $guest_vid "$guest_ports"
        fi
    else
        if [ "$master_port" == "0" ]; then
            if [ -f "/usr/sbin/ssdk_sh" ]; then
                ssdk_sh portVlan ingress set 3 check
                ssdk_sh portVlan ingress set 5 check
            fi
    
            device_mode=$(uci get wanDetect.settings.mode)
            if [ "$device_mode" == "apmode" ]; then
                br_name="br-ap" 
            else
                br_name="br-lan"
            fi
            echo "!!!guest-network mode:$device_mode br_name:$br_name !!!!!!!!!!!" > /dev/console
        else 
            if [ -f "/usr/sbin/ssdk_sh" ]; then
                ssdk_sh portVlan ingress set $master_port check
            fi
    
            br_name="br-wan"
            tmp_cal=$(($master_vid * 16))
            master_vid=`expr $master_port + $tmp_cal`
            echo "!!!!set mastervid: $master_vid to guest network" > /dev/console
    
            ifname=`ifconfig 2>&1 | grep "eth0.$guest_vid" | cut -d ' ' -f1`
            if [ -z "$ifname" ]; then
                echo "add eth if" "eth0.$guest_vid" > /dev/console
                vlan_add eth0 $guest_vid
                brctl addif "br-lan" "eth0.$guest_vid"
                ifconfig "eth0.$guest_vid" mtu 1500
                ifconfig "eth0.$guest_vid" up
            fi
        fi
    
        if [ -f "/usr/sbin/ssdk_sh" ]; then
            ssdk_sh portVlan ingress set 2 check
        fi
    
        if [ -f "/lib/modules/3.3.8/guest_network.ko" ]; then
            rmmod /lib/modules/3.3.8/guest_network.ko
            insmod /lib/modules/3.3.8/guest_network.ko br_name=$br_name
            echo "$guest_vid" > /proc/guest_network/guest_vid
            echo "$master_vid" > /proc/guest_network/master_vid
        fi
#	wanDetect=$(cat /tmp/wanDetection)
#	if [ "$wanDetect" == "0" ]; then
#		wan_vid=$(brctl show br-wan | grep eth0 | awk '{print $NF}' | cut -d '.' -f2)
#		echo "$wan_vid" > /proc/sfe/sfe_vid
#	else
#		echo "0" > /proc/sfe/sfe_vid
#	fi
    fi
}

set_guest_vlan $1 $2
