#!/bin/sh
# Copyright (c) 2020 Shenzhen TP-LINK Technologies Co.Ltd.
# Author		Song Tianhao<songtianhao@tp-link.com.cn>
# Run this shell to get the current WAN port speed and compare it with the max speed
# that was stored in the configuration.
# After that, store the result in /etc/profie.d/interfaces
. /lib/functions.sh

uci_p="uci -c /etc/profile.d/"

#exit 0 :确定不需要速率诊断
#exit 1 :确定需要速率诊断
#exit 2 :获取速率失败，无法判断速率是否达到最大
#exit 3 :程序内变量出现异常（不太可能出现）

get_max_speed()
{
    local section=$1
    local switch_wan_port=$2
    local switch_port

    config_get port $section port
    if [ "$port" = "$switch_wan_port" ]; then
        config_get wan_port $section name
        config_get max_speed $section max_speed
        config_get diag_speed $section diag_speed
        return 1
    fi
}

#获取wan口与最大速度
wan_status=$(cat /tmp/wanDetection)

if [ "$wan_status" = 1 ]; then
    echo "no wan port!">>/dev/console
    echo -n "0"
fi

switch_wan_port=$(cat /tmp/switch_wan_port)
wan_port=""
max_speed=""
diag_speed=""
UCI_CONFIG_DIR=/etc/profile.d/
config_load interfaces
config_foreach get_max_speed interface $switch_wan_port

echo "max speed is $max_speed , diag_speed is $diag_speed ,wan_port is $wan_port" >>/dev/console

#通过不同工具，获取wan口速度与最大速度字符串
if [ -e /proc/rtk_gsw ]; then
    if [ -e /proc/rtk_gsw/linkspeed ]; then
        switch_wan_port=$((switch_wan_port+1))
        port_speed=$(cat /proc/rtk_gsw/linkspeed |grep speed | cut -d ":" -f 3 | sed -n "$switch_wan_port"p )
    else
        port_speed=$(swconfig dev switch1 port $switch_wan_port get link | cut -d ' ' -f 3 | tr -cd 0-9)
    fi
    MAX_SPEED=$max_speed
elif [ -f /usr/bin/switch ]; then
    # MTK机型支持
    port_speed=$(switch phy_link_status | grep "port $switch_wan_port" | cut -d " " -f 5 | tr -cd "[0-9]")
    MAX_SPEED="${max_speed}"
else
    echo "tools do not exist!">>/dev/console
    echo -n "2"
fi

#对比
echo ${port_speed},and ${diag_speed} >>/dev/console
if [ "$port_speed" -lt "$diag_speed" ]; then
    echo "wan speed is ${port_speed}">>/dev/console
    echo -n "1"
else
    echo "no need to speed diagnose">>/dev/console
    echo -n "0"
fi
