# Copyright(c) 2012-2019 Shenzhen TP-LINK Technologies Co.Ltd.
# file     vpn.init
# brief    
# author   Zhu Haiming
# version  1.0.0
# date     8Apr19
# histry   arg 1.0.0, 8Apr19, Zhu Haiming, Create the file. 

. /lib/functions.sh
. /lib/functions/network.sh

VPN_CLIENT_MARK=262144
VPN_CLIENT_MASK=262144
BRIDGE_NAME="br-lan"

mode_list_add_client()
{
	local mac
	config_get mac "$1" "mac"
	vpn_mgmt "client" add "$mac"
}

mode_list_del_client()
{
	local mac
	config_get mac "$1" "mac"
	vpn_mgmt "client" del "$mac"
}

mode_all_on()
{
	config_load vpn

	iptables -t mangle -N postrouting_rule_vpn_client
	iptables -t mangle -I POSTROUTING -j postrouting_rule_vpn_client
	iptables -t mangle -F postrouting_rule_vpn_client

	sfe_v2=$(lsmod | grep shortcut_fe_v2)
	if [ -n "sfe_v2" ];then
		iptables -t mangle -I POSTROUTING -j postrouting_rule_vpn_client
	fi

	# Clear the currently configured rules for the 'client list'
	config_foreach mode_list_del_client user

	# del old ip rules
	vpn_rule=$(ip rule list | grep vpn)
	if [ -n "$vpn_rule" ]; then
		ip rule del table vpn
	fi

	# check if vpn status is connected
	network_get_device vpn_inf "vpn"
	if [ -n "$vpn_inf" ]; then
		# set new policy routing
		ip rule add iif "$BRIDGE_NAME" table vpn

		# mark skb at POSTROUTING
		iptables -t mangle -A postrouting_rule_vpn_client -i $vpn_inf -j MARK --set-xmark $VPN_CLIENT_MARK/$VPN_CLIENT_MASK
		iptables -t mangle -A postrouting_rule_vpn_client -o $vpn_inf -j MARK --set-xmark $VPN_CLIENT_MARK/$VPN_CLIENT_MASK
		iptables -t mangle -A postrouting_rule_vpn_client -m mark --mark $VPN_CLIENT_MARK/$VPN_CLIENT_MASK -j CONNMARK --save-mark
	fi
}

load_openvpn_cert() {
	nvrammanager -r /tmp/openvpn-cert.cry -p certificate
	local cert_file="/tmp/openvpn-cert.cry"
	local size=`stat -c %s $cert_file`
	local ovpn_fileName=$(uci get network.vpn.name -c /etc/config)

	if [ "$size" = "0" ]; then
		echo "no valid certificate file" > /dev/console
		rm -f $cert_file >/dev/null 2>&1
		return
	fi

	lua -e 'require("luci.model.crypto").dec_file_entry("/tmp/openvpn-cert.cry", "/tmp/openvpn-cert.tar")'
	
	tar -xzf /tmp/openvpn-cert.tar -C /etc/openvpn

	if [ -f "/etc/openvpn/${ovpn_fileName}.ovpn" -a -f "/etc/openvpn/crt.sed" ]; then
		echo "certificate file is successfully decompressed" > /dev/console
	else
		echo "no valid certificate file, try another way" > /dev/console
		tar -xf /tmp/openvpn-cert.tar -C /etc/openvpn
	fi

	rm -f /tmp/openvpn-cert.cry  /tmp/openvpn-cert.tar
}

mode_all_off()
{
	config_load vpn

	# del old ip rules
	vpn_rule=$(ip rule list | grep vpn)
	if [ -n "$vpn_rule" ]; then
		ip rule del table vpn
	fi

	# set new policy routing if vpn status is connected
	network_get_device vpn_inf "vpn"
	if [ -n "$vpn_inf" ]; then
		ip rule add fwmark $VPN_CLIENT_MARK/$VPN_CLIENT_MASK iif "$BRIDGE_NAME" table vpn
	fi

	iptables -t mangle -D POSTROUTING -j postrouting_rule_vpn_client
	iptables -t mangle -F postrouting_rule_vpn_client
	iptables -t mangle -X postrouting_rule_vpn_client

	sfe_v2=$(lsmod | grep shortcut_fe_v2)
	if [ -n "sfe_v2" ];then
		iptables -t mangle -D POSTROUTING -j postrouting_rule_vpn_client
	fi

	# Recovery rules for the 'client list'
	config_foreach mode_list_add_client user
}

vpn_main() {
	local enabled="off"
	local vpntype="none"
	local ipsec="0"
	local client_access="list"
	
	config_load vpn
	config_get enabled "client" "enabled"
	config_get vpntype "client" "vpntype"
	config_get ipsec "client" "ipsec"
	config_get client_access "client" "client_access"
    
	if [ "$enabled" = "off" -o "$vpntype" = "none" ]; then
		echo "vpn client if off, exit" > /dev/console
		return;
	fi
	
	if [ "$vpntype" = "openvpn" -a ! -f "/etc/openvpn/ca.crt" ]; then
		load_openvpn_cert
	fi

	#init iptables rules
	iptables -t mangle -N prerouting_rule_vpn_client
	iptables -t mangle -I PREROUTING -j prerouting_rule_vpn_client
	iptables -t nat -N prerouting_rule_vpn_client
	iptables -t nat -I PREROUTING -j prerouting_rule_vpn_client
	iptables -t mangle -N output_rule_vpn_client
	iptables -t mangle -I OUTPUT -j output_rule_vpn_client
	iptables -t filter -N zone_wan_vpnc_access
	iptables -t filter -I zone_wan -j zone_wan_vpnc_access
	
	#prepare client mark
	iptables -t mangle -F prerouting_rule_vpn_client

	# client_access: all/list
	#  -all: Allow all devices connected to Deco to access VPN.
	#  -list: Only allow devices on the list to access VPN.
	if [ "$client_access" = "all" ]; then
		mode_all_on
	else
		config_foreach mode_list_add_client user
	fi

	#init accelskip rule
	fw vpnc_accelskip_add $vpntype

	#save skb mark to ct, to jump hnat
	iptables -t mangle -A prerouting_rule_vpn_client -m mark --mark $VPN_CLIENT_MARK/$VPN_CLIENT_MASK -j CONNMARK --save-mark
	
	#connect
	ubus call network.interface.vpn disconnect
	ubus call network reload
	ubus call network.interface.vpn connect

	if [ "$vpntype" = "l2tpvpn" -a "$ipsec" = "1" ];then
		ipsec_client_tunnel_monitor &
	fi
    return
}

vpn_event() {
    vpn_main "$@"
}

vpn_start() {
	vpn_main "$1"
}

vpn_stop() {
	ubus call network.interface.vpn disconnect
	ubus call network reload
	
    ip rule del table vpn
	ip route flush table vpn
	ip route flush cache
	
	killall vpnDnsproxy
	iptables -t mangle -D PREROUTING -j prerouting_rule_vpn_client
	iptables -t mangle -F prerouting_rule_vpn_client
	iptables -t mangle -X prerouting_rule_vpn_client
	iptables -t nat -D PREROUTING -j prerouting_rule_vpn_client
	iptables -t nat -F prerouting_rule_vpn_client
	iptables -t nat -X prerouting_rule_vpn_client
	iptables -t mangle -D OUTPUT -j output_rule_vpn_client
	iptables -t mangle -F output_rule_vpn_client
	iptables -t mangle -X output_rule_vpn_client
	iptables -t mangle -D POSTROUTING -j postrouting_rule_vpn_client
	iptables -t mangle -F postrouting_rule_vpn_client
	iptables -t mangle -X postrouting_rule_vpn_client
	iptables -t filter -D zone_wan -j zone_wan_vpnc_access
	iptables -t filter -F zone_wan_vpnc_access
	iptables -t filter -X zone_wan_vpnc_access

	fw vpnc_accelskip_del pptp
	fw vpnc_accelskip_del l2tp
	# for brcm fcache bug: openvpn can not access the internet
	local enabled="off"
	config_load openvpn
	config_get enabled "server" "enabled"
	if [ "$enabled" = "off" ]; then
		fw vpnc_accelskip_del openvpn
	fi


	killall -9 ipsec_client_tunnel_monitor
}

vpn_check_add_rules() {
	local enabled="off"
	local vpntype="none"
	local ipsec="0"
	local client_access="list"
	
	config_load vpn
	config_get enabled "client" "enabled"
	config_get vpntype "client" "vpntype"
	config_get ipsec "client" "ipsec"
	config_get client_access "client" "client_access"
    
	if [ "$enabled" = "off" -o "$vpntype" = "none" ]; then
		echo "vpn client if off, exit" > /dev/console
		return;
	fi
	
	#init iptables rules
	exist=$(iptables -nvL -t mangle | grep prerouting_rule_vpn_client)
	if [ -z "$exist" ]; then
		echo "===========$0 suplement vpnc mark rule in mangle==========" > /dev/console
		iptables -t mangle -N prerouting_rule_vpn_client
		iptables -t mangle -I PREROUTING -j prerouting_rule_vpn_client

		#prepare client mark
		iptables -t mangle -F prerouting_rule_vpn_client

		if [ "$client_access" = "all" ]; then
			mode_all_on
		else
			config_foreach mode_list_add_client user
		fi
	fi

	if [ -e /proc/fcache/ ]; then
		if [ "$vpntype" = "pptp" -o "$vpntype" = "pptpvpn" ];then
			exist=$(iptables -nvL| grep -i BLOGSKIP | grep "pptp-vpn")
			if [ -z "$exist" ]; then
				fw vpnc_accelskip_add pptp
			fi
		elif [ "$vpntype" = "l2tp" -o "$vpntype" = "l2tpvpn" ];then	
			exist=$(iptables -nvL| grep -i BLOGSKIP | grep "l2tp-vpn")
			if [ -z "$exist" ]; then
				fw vpnc_accelskip_add l2tp 
			fi
		# for brcm fcache bug: openvpn can not access the internet
		elif [ "$vpntype" = "openvpn" ];then	
			exist=$(iptables -nvL| grep -i BLOGSKIP | grep "tun")
			if [ -z "$exist" ]; then
				fw vpnc_accelskip_add openvpn 
			fi
		fi
	fi
}

vpn_restart() {
	vpn_stop
	vpn_main
}

vpn_reload() {
	vpn_restart $1
}

