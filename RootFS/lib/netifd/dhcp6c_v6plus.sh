#!/bin/sh
. /lib/functions.sh
. /lib/netifd/netifd-proto.sh
. /usr/share/libubox/jshn.sh

config_load /etc/config/network
config_get wan_type wan wan_type
config_get ip_config wanv6 ip_config
json_load "`ubus call network.interface.wanv6 status`"
json_get_var ifname "l3_device"


mbit=`cat /proc/sys/net/ipv6/conf/$ifname/ndisc_mbit`

[ "$wan_type" == "v6_plus" -a $mbit -eq 1 ]  && {
		old_ip6addr=`cat /tmp/old_ip6addr`
		new_ip6addr=`cat /tmp/new_ip6addr`

		if [ -n "$old_ip6addr" -a -n "$new_ip6addr" -a "$old_ip6addr" != "$new_ip6addr" ]; then
				echo "old_ip6addr: $old_ip6addr;    new_ip6addr: $new_ip6addr" > /dev/console
				echo "PD change !!!!!" > /dev/console
				echo $new_ip6addr > /tmp/old_ip6addr

				ubus call network.interface.wanv6 down
				ubus call network.interface.wanv6 up
			
		fi

		[ -z "$old_ip6addr" ] && echo $new_ip6addr > /tmp/old_ip6addr
}

exit 0
