#!/bin/sh

config_load wifi
config_get factory_mode ap factorymode '0'
[ "1" = "$factory_mode" ] && {
	return 0
}

#local lan_eth=
local wan_eth=
local lan_vid=""
local wan_vid=


#lan_eth="$(brctl show br-lan 2>&1 | grep -E "eth1" | awk '{print $NF}')"
wan_eth="$(brctl show br-wan 2>&1 | grep -E "eth1" | awk '{print $NF}')"

#lan_vid="${lan_eth:5}"
wan_vid="${wan_eth:5}"

eth_num=$(uci -c /etc/profile.d/ get profile.@DEVINFO[0].eth_port_num)
[ -z "$eth_num" ] && { eth_num=2; }
eth_num_seq=$((eth_num-1))

eth_vid=-1
while true
do
	eth_vid=$(($eth_vid + 1))
	vlan_name=$(uci -c /etc/vlan.d show vlan.@switch_vlan[$eth_vid] | head -n1 | cut -d = -f 1 | cut -d . -f 2 | cut -c 1-4)
	if [ "$vlan_name" == "vlan" ]; then
		vid_tmp=$(uci -c /etc/vlan.d get vlan.@switch_vlan[$eth_vid].vid)
		if [ "$vid_tmp" != "$wan_vid" ]; then
			lan_vid="$lan_vid $vid_tmp"
		fi
		break
	else
		continue
	fi
done

echo "we get lan_vid:$lan_vid wan_vid:$wan_vid" > /dev/console 

if [ -e "/proc/wandetect/lan_vid" ]; then
	echo $lan_vid > /proc/wandetect/lan_vid
else
	echo "lan_vid file is not exist!!!!!!!!!!!!!" > /dev/console
fi

if [ -e "/proc/wandetect/wan_vid" ]; then
	echo $wan_vid > /proc/wandetect/wan_vid
else
	echo "wan_vid file is not exist!!!!!!!!!!!!!" > /dev/console
fi
