#!/bin/sh

. /usr/lib/eth-encap/eth_encap.sh

local vlan_port

vlan_id=${1#*.}

local vlan_match="0"
local eth_vids=$(get_sgmac_eth_vids)

for eth_vid in $eth_vids
do
    if [ "$vlan_id" == "$eth_vid" ]; then
        vlan_match="1"
        break
    fi
done

if [ "$vlan_match" == "0" ]; then
    exit 0
fi

local vid=-1
while true
do
    vid=$(($vid + 1))
    vid_tmp=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].vid)
    echo "we get vid_tmp:$vid_tmp" > /dev/console
    if [ -z "$vid_tmp" ]; then
        break
    elif [ "$vid_tmp" == "$vlan_id" ]; then
        vlan_port=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$vid].ports | awk '{print $2}')
    else
        continue
    fi
done

local switch_rtl8367s
switch_rtl8367s=$(lsmod|grep -o "rtl8367s_gsw")
local switch_mtk
switch_mtk=$(lsmod|grep -o "raeth")

echo "we get vlan_port:$vlan_port" > /dev/console

	[ $(brctl show br-lan 2>&1 | grep -E "$1") == "$1" ] && [ ${#vlan_port} -eq 1 ] && {

	if [ -n "$switch_rtl8367s" ]; then
		vlan_phy="$vlan_port"
		echo "we get vlan_phy:$vlan_phy and down" > /dev/console

		echo "$vlan_phy 0" >/proc/rtk_gsw/phylink
		sleep 1
		echo "$vlan_phy 1" >/proc/rtk_gsw/phylink
	elif [ -n "$switch_mtk" ]; then
		vlan_phy="$vlan_port"
		echo "we get vlan_phy:$vlan_phy and down" > /dev/console

		switch phy_power $vlan_phy off
		sleep 1
		switch phy_power $vlan_phy on
	else
		vlan_phy=$(expr $vlan_port - 1)
		echo "we get vlan_phy:$vlan_phy and down" > /dev/console
		ssdk_sh debug phy set $vlan_phy  0 0x840 2>&1 1>/dev/null
        	sleep 1
 		ssdk_sh debug phy set $vlan_phy 0 0x1240 2>&1 1>/dev/null
	fi
	}

