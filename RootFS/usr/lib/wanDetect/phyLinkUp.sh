#!/bin/sh
# Copyright (c) 2016 Shenzhen TP-LINK Technologies Co.Ltd.
# Author		Wang Hao<wanghao@tp-link.com.cn>

. /usr/lib/eth-encap/eth_encap.sh

local switch_rtl8367s
local switch_mtk

local phy_ports=$(get_all_eth_port)

switch_rtl8367s=$(lsmod|grep -o "rtl8367s_gsw")
switch_mtk=$(lsmod|grep -o "raeth")

for phy_port in $phy_ports; do
	echo "set port $phy_port link up" >/dev/console
	if [ -n "$switch_rtl8367s" ]; then
		echo "$phy_port 1" >/proc/rtk_gsw/phylink
	elif [ -n "$switch_mtk" ]; then
		switch phy_power $phy_port on
	else
		ssdk_sh debug phy set $phy_port 0 0x1240 1>/dev/null 2>&1 &
	fi
done

touch /tmp/phyup_file
