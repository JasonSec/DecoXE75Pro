#!/bin/sh

. /usr/lib/eth-encap/eth_encap.sh
[ -f "/lib/switch/core.sh" ] && . /lib/switch/core.sh

switch_rtl8367s=$(lsmod|grep -o "rtl8367s_gsw")
switch_mtk=$(lsmod|grep -o "raeth")
# FIXME: This has been totally screwed up now!
if [ -n "$switch_rtl8367s" ] || [ -n "$switch_mtk" ]; then

    plc_support=$(get_product_plc_support)
    eth_num=$(get_eth_port_num)
    
    if [ "$1"x = "-1"x ]; then
        src_port="$(get_all_eth_port)"
    elif [ "$1"x = "-1t"x ]; then
        src_port="$(get_all_eth_port_with_tag)"
    else
        src_port=$1
    fi
    
    
    if [ $3 -eq -1 ]; then
        if [ -n "$switch_rtl8367s" ]; then
            oth_port="3"
        elif [ -n "$switch_mtk" ]; then
            oth_port="4"
        fi
    else
        oth_port=$3
    fi
    
    if [ $5 -eq -1 ]; then
        oth_port2="4"
    else
        oth_port2=$5
    fi
    SWITCH_DEV=$(uci -c /etc/vlan.d get vlan.@switch[0].name)
    
    lock /var/run/vlan.lock
    
    # uci -c /etc/vlan.d set vlan.@switch[0].reset='1'
    
    uci -c /etc/vlan.d set vlan.@switch_vlan[0].ports="6t $src_port"
    uci -c /etc/vlan.d set vlan.@switch_vlan[0].device="$SWITCH_DEV"
    uci -c /etc/vlan.d set vlan.@switch_vlan[0].vlan="$2"
    uci -c /etc/vlan.d set vlan.@switch_vlan[0].vid="$2"
    
    uci -c /etc/vlan.d set vlan.@switch_vlan[1].ports="6t $oth_port"
    uci -c /etc/vlan.d set vlan.@switch_vlan[1].device="$SWITCH_DEV"
    uci -c /etc/vlan.d set vlan.@switch_vlan[1].vlan="$4"
    uci -c /etc/vlan.d set vlan.@switch_vlan[1].vid="$4"
    
    # FIXME: this might not work with mtk
    if [ "$eth_num" == "3" ]; then
        section_name=$(uci -c /etc/vlan.d/ get vlan.vlan2)
        switch_name=$(uci -c /etc/vlan.d get vlan.@switch[0].name)
        if [ "$section_name" != "switch_vlan" ]; then
            uci -c /etc/vlan.d set vlan.vlan2="switch_vlan"
            uci -c /etc/vlan.d set vlan.vlan2.device="$switch_name"
        fi
    
        uci -c /etc/vlan.d set vlan.vlan2.ports="6t $oth_port2"
        uci -c /etc/vlan.d set vlan.vlan2.device="$SWITCH_DEV"
        uci -c /etc/vlan.d set vlan.vlan2.vlan="$6"
        uci -c /etc/vlan.d set vlan.vlan2.vid="$6"
    fi

    uci commit -c /etc/vlan.d
    
    if [ -n "$plc_support" ] && [ "yes" == "$plc_support" ] && [ -z "$switch_rtl8367s" ]; then
    	if [ "$2" == "1" ] || [ "$2" == "2" ]; then
    		if [ "$src_port" == "3t 5t" ]; then
    			ssdk_sh vlan member add $2 3 tagged
            		ssdk_sh vlan member add $2 5 tagged
        		elif [ "$src_port" == "3t" ]; then
            		ssdk_sh vlan member add $2 3 tagged
        		else
            		ssdk_sh vlan member add $2 5 tagged
        		fi
    	fi
    
    	ssdk_sh fdb portLearn set 0 disable
    	ssdk_sh fdb portLearn set 2 disable
    	ssdk_sh fdb portLearn set 3 disable
    	ssdk_sh fdb portLearn set 5 disable
    	ssdk_sh fdb entry flush 1
    
    	ssdk_sh debug reg set 0x620 0x88004f0 4
    	ssdk_sh debug reg set 0x98 0x1AAAA 4
    	ssdk_sh debug reg set 0x9c 0x2 4
        
    	ssdk_sh portVlan ingress set 2 check
    elif [ -n "$switch_mtk" ]; then
        eth_id=-1
        while true
        do
            eth_id=$(($eth_id + 1))
            eth_type=$(uci -c /etc/profile.d get interfaces.@interface[$eth_id].type)

            if [ $eth_id -eq $eth_num ]; then
                break
            elif [ "$eth_type" == "eth" ]; then
                if [ $eth_id -eq 0 ]; then
                    eth_1=$(uci -c /etc/profile.d get interfaces.@interface[$eth_id].name)
                elif [ $eth_id -eq 1 ]; then
                    eth_2=$(uci -c /etc/profile.d get interfaces.@interface[$eth_id].name)
                elif [ $eth_id -eq 2 ]; then
                    eth_3=$(uci -c /etc/profile.d get interfaces.@interface[$eth_id].name)
                fi
            else
                continue
            fi
        done

        eth_vid_1="${eth_1:5}"
        eth_vid_2="${eth_2:5}"
        eth_vid_3="${eth_3:5}"
        echo "eth_vid_1 is $eth_vid_1" > /dev/console
        echo "eth_vid_2 is $eth_vid_2" > /dev/console
        echo "eth_vid_3 is $eth_vid_3" > /dev/console

        # 每次配置交换机之前，先清除三个默认的vlan的port设置
        swconfig_mtk reset $eth_vid_1
        swconfig_mtk reset $eth_vid_2
        swconfig_mtk reset $eth_vid_3

        # echo 1 > /tmp/wanDetect_swconfig_flag    
    elif [ -f /usr/sbin/ssdk_sh ]; then
    	ssdk_sh fdb entry flush 1
    	ssdk_sh fdb portLearn set 0 disable
    	ssdk_sh fdb portLearn set 3 disable
    	ssdk_sh fdb portLearn set 5 disable
    
    fi
    
    # FIXME: all version of swconfig should be combined
    if [ -n "$switch_mtk" ]; then
        # Switch configuration function of MTK solution (MT7621)
        swconfig_mtk load
    else
        swconfig dev $SWITCH_DEV load /etc/vlan.d/vlan
    fi
    lock -u /var/run/vlan.lock

else
    if [ "$1"x = "0"x ]; then
        src_port="3 5"
    elif [ "$1"x = "0t"x ]; then
        src_port="3t 5t"
    else
        src_port=$1
    fi
    
    if [ $3 -eq 0 ]; then
        oth_port="1 4"
    else
        oth_port=$3
    fi
    
    lock /var/run/vlan.lock
    
    uci -c /etc/vlan.d set vlan.@switch_vlan[0].ports="0t $src_port"
    uci -c /etc/vlan.d set vlan.@switch_vlan[0].vlan="2"
    uci -c /etc/vlan.d set vlan.@switch_vlan[0].vid="$2"
    
    uci -c /etc/vlan.d set vlan.@switch_vlan[1].ports="0t $oth_port"
    uci -c /etc/vlan.d set vlan.@switch_vlan[1].vlan="1"
    uci -c /etc/vlan.d set vlan.@switch_vlan[1].vid="$4"
    
    uci commit -c /etc/vlan.d
    
    swconfig dev eth0 load /etc/vlan.d/vlan
    
    plc_support=$(uci -c /etc/profile.d get profile.switch.plc_support)
    if [ -n "$plc_support" ] && [ "yes" == "$plc_support" ]; then
    	if [ "$2" == "1" ] || [ "$2" == "2" ]; then
    		if [ "$src_port" == "3t 5t" ]; then
    			ssdk_sh vlan member add $2 3 tagged
            		ssdk_sh vlan member add $2 5 tagged
        		elif [ "$src_port" == "3t" ]; then
            		ssdk_sh vlan member add $2 3 tagged
        		else
            		ssdk_sh vlan member add $2 5 tagged
        		fi
    	fi
    
    	ssdk_sh fdb portLearn set 0 disable
    	ssdk_sh fdb portLearn set 2 disable
    	ssdk_sh fdb portLearn set 3 disable
    	ssdk_sh fdb portLearn set 5 disable
    	ssdk_sh fdb entry flush 1
    
    	ssdk_sh debug reg set 0x620 0x88004f0 4
    	ssdk_sh debug reg set 0x98 0x1AAAA 4
    	ssdk_sh debug reg set 0x9c 0x2 4
        
    	ssdk_sh portVlan ingress set 2 check
    else
    	ssdk_sh fdb entry flush 1
    	ssdk_sh fdb portLearn set 0 disable
    	ssdk_sh fdb portLearn set 3 disable
    	ssdk_sh fdb portLearn set 5 disable
    
    fi
    
    lock -u /var/run/vlan.lock

fi
