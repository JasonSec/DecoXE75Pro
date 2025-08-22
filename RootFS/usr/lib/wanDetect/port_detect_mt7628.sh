#!/bin/sh
# created by XJF, 2018.01.02, this file is used to detect the switch port.

phyID=$1

local switch_mtk
local port_num
local str
local phy_status
local port_status
local tmp

switch_mtk=$(lsmod|grep -o raeth)

if [ -n "$switch_mtk" ]; then
#        if [ -n "$phyID" ]; then
#				port_num=$(($phyID-1))
#                str=$(switch reg r 0x3${port_num}08)
#                phy_status=0x${str#*value=}
#                port_status=$(($phy_status&0x1))
#        else
#                port_status=0
#                for port_num in 0 1 2 3
#                do
#                        str=$(switch reg r 0x3${port_num}08)
#                        phy_status=0x${str#*value=}
#                        port_status=$(($port_status | $(echo $phy_status $port_num |awk '{print lshift(and($1, 0x1), $2)}')))
#                done
#        fi
        port_status=0
	str=$(switch reg r 0x80)
        phy_status=0x${str#*value=}
#	echo "===== $str!" > /dev/console
#        echo "===== $phy_status!" > /dev/console
        for port_num in 0 1 2 3 4
        do
               tmp=$((25+$port_num))
               port_status=$(($port_status | $(echo $phy_status $tmp $port_num |awk '{print lshift(and(rshift($1, $2), 0x1), $3)}')))
        done
#	echo "===== $port_status!" > /dev/console
        printf $port_status
else
        echo "ERROR raeth is not loaded!" > /dev/console
fi
