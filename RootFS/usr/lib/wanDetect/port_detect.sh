#!/bin/sh
# created by XJF, 2018.01.02, this file is used to detect the switch port.

flag=0
phyID=$1

local switch_rtl8367s
local switch_mtk
local port_num
local str
local phy_status
local port_status

switch_rtl8367s=$(lsmod|grep -o "rtl8367s_gsw")
switch_mtk=$(lsmod|grep -o raeth)

if [ -n "$switch_rtl8367s" ]; then
	phy_status=$(cat /proc/rtk_gsw/phylink)
	port_num=$(($phyID-1))
	phyID_status=$(($phy_status>>$port_num))
	port_status=$(($phyID_status&0x1))
elif [ -n "$switch_mtk" ]; then
	if [ -n "$phyID" ]; then
		port_num=$(($phyID-1))
		str=$(switch reg r 0x3${port_num}08)
		phy_status=0x${str#*value=}
		port_status=$(($phy_status&0x1))
	else
		port_status=0
		for port_num in 0 1 2 3
		do
				str=$(switch reg r 0x3${port_num}08)
				phy_status=0x${str#*value=}
				port_status=$(($port_status | $(echo $phy_status $port_num |awk '{print lshift(and($1, 0x1), $2)}')))
		done
		printf $port_status
		exit 0
	fi
	# FIXME: not sure this should be reserved
	# printf $port_status
	# return
else
	ssdk_sh debug phy get $phyID  0x11 > /tmp/switch_port_states
	phy_status=`cat /tmp/switch_port_states | grep ":" | cut -d ":" -f2`
	port_status=$((${phy_status}&0x0400))
fi

if [ "$port_status" != "0" ]; then
    flag=1
fi

printf $flag
