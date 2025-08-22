#!/bin/sh

. /usr/lib/eth-encap/eth_encap.sh

replug_lan_eth_sgmac() {

    local switch_rtl8367s
    switch_rtl8367s=$(lsmod|grep -o "rtl8367s_gsw")

    if [ -n "$switch_rtl8367s" ]; then

        local all_eth_names=$(get_all_eth_names)
        for eth_name in $all_eth_names
        do
            eth_vid=${eth_name#*.}
            local vid=-1
            while true
            do
                vid=$(($vid + 1))
                vid_tmp=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].vid)
                echo "we get vid_tmp:$vid_tmp" > /dev/console
                if [ -z "$vid_tmp" ]; then
                    break
                elif [ "$vid_tmp" == "$eth_vid" ]; then
                    eth_port=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].ports | awk '{print $2}')
                else
                    continue
                fi
            done
        
            echo "we get eth_port:$eth_port" > /dev/console
        
            [ $(brctl show br-lan  2>&1 | grep -E "$eth_name") == "$eth_name" ] && [ ${#eth_port} -eq 1 ] && {

                echo "we get phy:$eth_port and down" > /dev/console
                echo "$eth_port 0" >/proc/rtk_gsw/phylink
                sleep 1
                echo "$eth_port 1" >/proc/rtk_gsw/phylink

            }
        
        done
    # FIXME: this is a mess, everything should follow the procedure above
    else
        local v1_port
        local v2_port
        local v3_port

        local eth0
        local eth1
        local eth2
        local vlan_0
        local vlan_1
        local vlan_2
        eth0=$(uci -c /etc/profile.d get interfaces.@interface[0].name)
        eth1=$(uci -c /etc/profile.d get interfaces.@interface[1].name)
        eth2=$(uci -c /etc/profile.d get interfaces.@interface[2].name)
        vlan_0=${eth0#*.}
        vlan_1=${eth1#*.}
        vlan_2=${eth2#*.}
        
        local eth_num=$(uci -c /etc/profile.d get profile.@DEVINFO[0].eth_port_num)
        
        local vid=-1
        while true
        do
            vid=$(($vid + 1))
            vid_tmp=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].vid)
            echo "we get vid_tmp:$vid_tmp" > /dev/console
            if [ -z "$vid_tmp" ]; then
                break
            elif [ "$vid_tmp" == "$vlan_0" ]; then
                v1_port=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].ports | awk '{print $2}')
            elif [ "$vid_tmp" == "$vlan_1" ]; then
                v2_port=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].ports | awk '{print $2}')
            elif [ "$vid_tmp" == "$vlan_2" ]; then
                v3_port=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].ports | awk '{print $2}')
            else
                continue
            fi
        done

        ssdk_do="undone"

        local switch_mtk
        switch_mtk=$(lsmod|grep -o "raeth")

        echo "we get v1_port:$v1_port and v2_port:$v2_port and v3_port:$v3_port" > /dev/console

        [ -n "$(brctl show br-lan  2>&1 | grep -Ew "$eth0")" ] && [ ${#v1_port} -eq 1 ] && {
            if [ -n "$switch_mtk" ]; then
                echo "we get v1 phy:$v1_port and down" > /dev/console
                switch phy_power $v1_port off
                sleep 1
                switch phy_power $v1_port on
                
            # For mt7621, "else" is invalid !!!
            else
                v1_phy=$(($v1_port - 1))
                echo "we get v1 phy:$v1_phy and down" > /dev/console
                ssdk_sh debug phy set $v1_phy  0 0x840 1>/dev/null 2>&1 
                sleep 1
                ssdk_sh debug phy set $v1_phy 0 0x1240 1>/dev/null 2>&1 
                ssdk_do="done"
            fi
        }

        [ $ssdk_do == "undone" ] && [ ${#v2_port} -eq 1 ] && [ -n "$(brctl show br-lan  2>&1 | grep -Ew "$eth1")" ] && {
            if [ -n "$switch_mtk" ]; then
                echo "we get v2 phy:$v2_port and down" > /dev/console
                switch phy_power $v2_port off
                sleep 1
                switch phy_power $v2_port on
            else
                v2_phy=$(($v2_port - 1))
                echo "we get v2 phy:$v2_phy and down" > /dev/console
                ssdk_sh debug phy set $v2_phy 0 0x840 1>/dev/null 2>&1 
                sleep 1
                ssdk_sh debug phy set $v2_phy 0 0x1240 1>/dev/null 2>&1
            fi
        }
        
        [ $ssdk_do == "undone" ] && [ ${#v3_port} -eq 1 ] && [ -n "$(brctl show br-lan  2>&1 | grep -Ew "$eth2")" ] && {
            if [ -n "$switch_mtk" ]; then
                echo "we get v3 phy:$v3_port and down" > /dev/console
                switch phy_power $v3_port off
                sleep 1
                switch phy_power $v3_port on
            else
                v3_phy=$(($v3_port - 1))
                echo "we get v3 phy:$v3_phy and down" > /dev/console
                ssdk_sh debug phy set $v3_phy 0 0x840 1>/dev/null 2>&1 
                sleep 1
                ssdk_sh debug phy set $v3_phy 0 0x1240 1>/dev/null 2>&1
            fi
        }    
    fi
}
