#!/bin/sh
# Copyright (C) 2009-2010 OpenWrt.org
. /lib/functions.sh
. /lib/functions/network.sh

MODULE=parental_ctrl

fw_config_load_mac()
{
	config_get mac $1 mac
	config_get id  $1 owner_id
	
	if [ "$id" == "$2" ]; then
		append $3 $mac
	fi
}

fw_add_web_filter_all()
{
	echo "[PCTL_DEBUG]: fw_add_web_filter_all start" > /dev/console
	local wan_type=$(uci get network.wan.wan_type)
	
	fw add i f web_filter_all
	fw add 4 m web_filter_all
	
	fw s_add i f zone_lan_forward web_filter_all 1
	if [ "$wan_type" == "v6_plus" -o "$wan_type" == "dslite" ] && network_get_ipaddr6 ip6addr "wanv6"; then
		fw s_add 4 m INPUT web_filter_all 1 { "-i br-lan -p udp --dport 53" }
	fi

	fw s_add i f web_filter_all DROP { "-m pctl --id 65534" }
	fw s_add 4 m web_filter_all DROP { "-m pctl --id 65534" }

	fw s_add i f web_filter_all RETURN
	echo "[PCTL_DEBUG]: fw_add_web_filter_all end" > /dev/console

}

fw_del_web_filter_all()
{
	echo "[PCTL_DEBUG]: fw_del_web_filter_all start" > /dev/console
	fw s_del i f zone_lan_forward web_filter_all
	fw s_del 4 m INPUT web_filter_all { "-i br-lan -p udp -m udp --dport 53" }	
	
	fw flush i f web_filter_all
	fw del i f web_filter_all
	
	fw flush 4 m web_filter_all
	fw del 4 m web_filter_all
	
}

fw_config_get_owner()
{
	fw_config_get_section "$1" owner { \
		string profile_id     	 "" \
		string owner_id     	 "" \
		string available     	 "" \
		string name     	 "" \
		string blocked      	 "0" \
		string workdays      	 "0" \
		string today_bonus_time      	 "0" \
		string tl_mode      	 "" \
		string tl_enable      	 "0" \
		string tl_daily_time      	 "0" \
		string tl_enable_workday      	 "0" \
		string tl_workday_time      	 "0" \
		string tl_enable_weekend      	 "0" \
		string tl_weekend_time      	 "0" \
		string tl_enable_custom_day      	 "0" \
		string tl_sun_time      	 "0" \
		string tl_mon_time      	 "0" \
		string tl_tue_time      	 "0" \
		string tl_wed_time      	 "0" \
		string tl_thu_time      	 "0" \
		string tl_fri_time      	 "0" \
		string tl_sat_time      	 "0" \
		string bt_mode      	 "" \
		string bt_enable      	 "0" \
		string bt_begin      	 "0" \
		string bt_end      	 "0" \
		string bt_workday_enable      	 "0" \
		string bt_workday_begin      	 "0" \
		string bt_workday_end      	 "0" \
		string bt_weekend_enable      	 "0" \
		string bt_weekend_begin      	 "0" \
		string bt_weekend_end      	 "0" \
		string bt_sun_enable      	 "0" \
		string bt_sun_begin      	 "0" \
		string bt_sun_end      	 "0" \
		string bt_mon_enable      	 "0" \
		string bt_mon_begin      	 "0" \
		string bt_mon_end      	 "0" \
		string bt_tue_enable      	 "0" \
		string bt_tue_begin      	 "0" \
		string bt_tue_end      	 "0" \
		string bt_wed_enable      	 "0" \
		string bt_wed_begin      	 "0" \
		string bt_wed_end      	 "0" \
		string bt_thu_enable      	 "0" \
		string bt_thu_begin      	 "0" \
		string bt_thu_end      	 "0" \
		string bt_fri_enable      	 "0" \
		string bt_fri_begin      	 "0" \
		string bt_fri_end      	 "0" \
		string bt_sat_enable      	 "0" \
		string bt_sat_begin      	 "0" \
		string bt_sat_end      	 "0" \
		string ot_mode      	 "" \
		string ot_enable      	 "0" \
		string ot_daily_forenoon      	 "0" \
		string ot_daily_afternoon      	 "0" \
		string ot_workday_enable      	 "0" \
		string ot_workday_forenoon      	 "0" \
		string ot_workday_afternoon      	 "0" \
		string ot_weekend_enable      	 "0" \
		string ot_weekend_forenoon      	 "0" \
		string ot_weekend_afternoon      	 "0" \
		string ot_enable_custom_day      	 "0" \
		string ot_sun_forenoon      	 "0" \
		string ot_sun_afternoon      	 "0" \
		string ot_mon_forenoon      	 "0" \
		string ot_mon_afternoon      	 "0" \
		string ot_tue_forenoon      	 "0" \
		string ot_tue_afternoon      	 "0" \
		string ot_wed_forenoon      	 "0" \
		string ot_wed_afternoon      	 "0" \
		string ot_thu_forenoon      	 "0" \
		string ot_thu_afternoon      	 "0" \
		string ot_fri_forenoon      	 "0" \
		string ot_fri_afternoon      	 "0" \
		string ot_sat_forenoon      	 "0" \
		string ot_sat_afternoon      	 "0" \
		string website           "" \
		string website_white           "" \
		string filter_categories_list           "0" \
		string bonus_begin				 "0" \
		string bonus_end				 "0" \
		string cross_day                 "0" \
    } || return	
}

fw_load_device_info()  #get the device type in xt_pctl
{
	fw add i f parental_ctrl_device_info
	fw s_add i f FORWARD parental_ctrl_device_info 1 { "-i br-lan -p tcp -m tcp --dport 80" }
	fw s_add i f parental_ctrl_device_info DROP { "-m pctl --id 65535" }
}

fw_unload_device_info()
{
	fw s_del i f FORWARD parental_ctrl_device_info { "-i br-lan -p tcp -m tcp --dport 80" }
	fw flush i f parental_ctrl_device_info
	fw del i f parental_ctrl_device_info
}


#add by wanghao
fw_load_dns_resp()
{
	fw add i m parental_ctrl_dns_resp  # 'm' means mangle table
	fw s_add i m FORWARD parental_ctrl_dns_resp 1 { "-p udp -m udp --sport 53" }
	fw s_add 4 m OUTPUT parental_ctrl_dns_resp 1 { "-o br-lan -p udp -m udp --sport 53" }
	fw s_add i m parental_ctrl_dns_resp DROP { "-m pctl --id 61166" }
}

fw_unload_dns_resp()
{
	fw s_del i m FORWARD parental_ctrl_dns_resp { "-p udp -m udp --sport 53" }
	fw s_del 4 m OUTPUT parental_ctrl_dns_resp 1 { "-o br-lan -p udp -m udp --sport 53" }
	fw flush i m parental_ctrl_dns_resp
	fw del i m parental_ctrl_dns_resp
}
#add end

fw_load_owner()
{
	fw_config_get_owner $1 owner
	#add by wanghao
	available=${owner_available}
	if [ "$available" == "false" ]; then
		return
	fi
	#add end
	owner_mac=""
    owner_id=${owner_owner_id}

	config_foreach fw_config_load_mac client ${owner_id} owner_mac  #client means client-mgmt?
	
	owner_mac=${owner_mac//-/:}
	owner_mac=$(echo $owner_mac | tr [a-z] [A-Z])
	

	owner_website=${owner_website// /,}
    owner_website=$(echo "$owner_website" | tr [A-Z] [a-z])
    #add by wanghao
	owner_website_white=${owner_website_white// /,}
    owner_website_white=$(echo "$owner_website_white" | tr [A-Z] [a-z])
	#add end
	

	#echo $owner_id $owner_name $owner_mac
	
	ids=$(uci_get_state homecare_avira core ids)
	append ids ${owner_id}
	uci_toggle_state homecare_avira core ids "${ids}"
	local wan_type=$(uci get network.wan.wan_type)

	fw add i f parental_ctrl_${owner_id}
	fw add 4 m parental_ctrl_${owner_id}
	echo "m $owner_mac" > /proc/pctl/$owner_id
	for mac in $owner_mac
	do
		fw s_add i f zone_lan_forward parental_ctrl_${owner_id} 1 { "-m mac --mac-source $mac" }
		# if wan_type is v6plus and dslite, add rule at mangle to ensure block dns before dnsmasq
		if [ "$wan_type" == "v6_plus" -o "$wan_type" == "dslite" ] && network_get_ipaddr6 ip6addr "wanv6"; then
			fw s_add 4 m INPUT parental_ctrl_${owner_id} 1 { "-i br-lan -p udp --dport 53 -m mac --mac-source $mac" }
		fi
	done
	
	uci_toggle_state homecare_avira core id_${owner_id} "${owner_mac}"
	if [ -z "$owner_website" ]; then
		host_rule=""
	else
		host_rule="--host $owner_website "
	fi



	#add by wanghao
	if [ -z "$owner_website_white" ]; then
		host_rule_wl=""
	else
		host_rule_wl="--host_wl $owner_website_white "
	fi

	local paid_state=$(uci -q get avira.info.state)
	if [ "$paid_state" = "free" ]; then
		owner_tl_enable=${owner_tl_enable}
		owner_ot_enable=${owner_ot_enable}
		owner_bt_enable=${owner_bt_enable}
		owner_bt_mode=${owner_bt_mode}
		if [ "$owner_tl_enable" == "1" ]; then
			owner_tl_enable="0"
		fi
		
		if [ "$owner_ot_enable" == "1" ]; then
			owner_ot_enable="0"
		fi

		if [ "$owner_bt_mode" == "workday" -o "$owner_bt_mode" == "custom" ]; then
			owner_bt_enable="0"
		fi
	fi
	#add end
	# fw s_add 4 f parental_ctrl_${owner_id} DROP { "-m pctl --profile_id ${owner_profile_id} \
	pctl_rule=`echo { "-m pctl --profile_id ${owner_profile_id} \
	--id ${owner_id} \
	--blocked ${owner_blocked} \
	--workdays ${owner_workdays} \
	--today_bonus_time ${owner_today_bonus_time} \
	--tl_mode ${owner_tl_mode} \
	--tl_enable ${owner_tl_enable} \
	--tl_daily_time ${owner_tl_daily_time} \
	--tl_enable_workday ${owner_tl_enable_workday} \
	--tl_workday_time ${owner_tl_workday_time} \
	--tl_enable_weekend ${owner_tl_enable_weekend} \
	--tl_weekend_time ${owner_tl_weekend_time} \
	--tl_enable_custom_day ${owner_tl_enable_custom_day} \
	--tl_sun_time ${owner_tl_sun_time} \
	--tl_mon_time ${owner_tl_mon_time} \
	--tl_tue_time ${owner_tl_tue_time} \
	--tl_wed_time ${owner_tl_wed_time} \
	--tl_thu_time ${owner_tl_thu_time} \
	--tl_fri_time ${owner_tl_fri_time} \
	--tl_sat_time ${owner_tl_sat_time} \
	--bt_mode ${owner_bt_mode} \
	--bt_enable ${owner_bt_enable} \
	--bt_begin ${owner_bt_begin} \
	--bt_end ${owner_bt_end} \
	--bt_workday_enable ${owner_bt_workday_enable} \
	--bt_workday_begin ${owner_bt_workday_begin} \
	--bt_workday_end ${owner_bt_workday_end} \
	--bt_weekend_enable ${owner_bt_weekend_enable} \
	--bt_weekend_begin ${owner_bt_weekend_begin} \
	--bt_weekend_end ${owner_bt_weekend_end} \
	--bt_sun_enable ${owner_bt_sun_enable} \
	--bt_sun_begin ${owner_bt_sun_begin} \
	--bt_sun_end ${owner_bt_sun_end} \
	--bt_mon_enable ${owner_bt_mon_enable} \
	--bt_mon_begin ${owner_bt_mon_begin} \
	--bt_mon_end ${owner_bt_mon_end} \
	--bt_tue_enable ${owner_bt_tue_enable} \
	--bt_tue_begin ${owner_bt_tue_begin} \
	--bt_tue_end ${owner_bt_tue_end} \
	--bt_wed_enable ${owner_bt_wed_enable} \
	--bt_wed_begin ${owner_bt_wed_begin} \
	--bt_wed_end ${owner_bt_wed_end} \
	--bt_thu_enable ${owner_bt_thu_enable} \
	--bt_thu_begin ${owner_bt_thu_begin} \
	--bt_thu_end ${owner_bt_thu_end} \
	--bt_fri_enable ${owner_bt_fri_enable} \
	--bt_fri_begin ${owner_bt_fri_begin} \
	--bt_fri_end ${owner_bt_fri_end} \
	--bt_sat_enable ${owner_bt_sat_enable} \
	--bt_sat_begin ${owner_bt_sat_begin} \
	--bt_sat_end ${owner_bt_sat_end} \
	--ot_mode ${owner_ot_mode} \
	--ot_enable ${owner_ot_enable} \
	--ot_daily_forenoon ${owner_ot_daily_forenoon} \
	--ot_daily_afternoon ${owner_ot_daily_afternoon} \
	--ot_workday_enable ${owner_ot_workday_enable} \
	--ot_workday_forenoon ${owner_ot_workday_forenoon} \
	--ot_workday_afternoon ${owner_ot_workday_afternoon} \
	--ot_weekend_enable ${owner_ot_weekend_enable} \
	--ot_weekend_forenoon ${owner_ot_weekend_forenoon} \
	--ot_weekend_afternoon ${owner_ot_weekend_afternoon} \
	--ot_enable_custom_day ${owner_ot_enable_custom_day} \
	--ot_sun_forenoon ${owner_ot_sun_forenoon} \
	--ot_sun_afternoon ${owner_ot_sun_afternoon} \
	--ot_mon_forenoon ${owner_ot_mon_forenoon} \
	--ot_mon_afternoon ${owner_ot_mon_afternoon} \
	--ot_tue_forenoon ${owner_ot_tue_forenoon} \
	--ot_tue_afternoon ${owner_ot_tue_afternoon} \
	--ot_wed_forenoon ${owner_ot_wed_forenoon} \
	--ot_wed_afternoon ${owner_ot_wed_afternoon} \
	--ot_thu_forenoon ${owner_ot_thu_forenoon} \
	--ot_thu_afternoon ${owner_ot_thu_afternoon} \
	--ot_fri_forenoon ${owner_ot_fri_forenoon} \
	--ot_fri_afternoon ${owner_ot_fri_afternoon} \
	--ot_sat_forenoon ${owner_ot_sat_forenoon} \
	--ot_sat_afternoon ${owner_ot_sat_afternoon} \
	--cat_map ${owner_filter_categories_list} \
	  $host_rule_wl \
	  $host_rule 	\
	--bonus_begin ${owner_bonus_begin} \
	--bonus_end ${owner_bonus_end} \
	--cross_day ${owner_cross_day}
	  " }`
	
	fw s_add i f parental_ctrl_${owner_id} DROP $pctl_rule
	fw s_add 4 m parental_ctrl_${owner_id} DROP $pctl_rule
	fw s_add i f parental_ctrl_${owner_id} RETURN
}

fw_load_parental_ctrl(){
	uci_revert_state homecare_avira
	uci_toggle_state homecare_avira core "" 1
	local secure_split_support=$(uci get profile.@avira[0].secure_split_support -c "/etc/profile.d" -q)
	local web_sec_enable=$(uci get homecare_avira.settings.web_sec_enable -q)
	local intrusion_sec_enable=$(uci get homecare_avira.settings.intrusion_sec_enable -q)
	local iot_sec_enable=$(uci get homecare_avira.settings.iot_sec_enable -q)
	local paid_state=$(uci -q get avira.info.state)
	local all_sec_enable

	if [ "${secure_split_support}" = "yes" ] && [ "${web_sec_enable}" = "true" ] && [ "$paid_state" = "paid" ]; then
		fw_add_web_filter_all
	fi
	
	config_foreach	fw_load_owner owner

	
	fw_load_device_info
	
	#add by wanghao
	fw_load_dns_resp

	if [ "$paid_state" = "paid" ]; then
		if [ "${secure_split_support}" = "yes" ]; then
			[ "${web_sec_enable}" = "true" ] && web_sec_enable=1 || web_sec_enable=0
			[ "${intrusion_sec_enable}" = "true" ] && intrusion_sec_enable=1 || intrusion_sec_enable=0
			[ "${iot_sec_enable}" = "true" ] && iot_sec_enable=1 || iot_sec_enable=0
			all_sec_enable=$(($web_sec_enable*2**0+$intrusion_sec_enable*2**1+$iot_sec_enable*2**2))
			[ -e /proc/block/block_rule ] && {
				echo "${all_sec_enable}" > /proc/block/block_rule
				if [ $all_sec_enable -gt 0 ]; then
					echo S > /proc/block/block_rule
				else
					echo s > /proc/block/block_rule
				fi
			}
		# the following precedure should be deprecated
		else 
			security=$(uci get homecare_avira.settings.sec_enable)
			if [ "$security" == "true" ]; then
				echo S > /proc/block/block_rule
			else
				echo s > /proc/block/block_rule
			fi
		fi
	else
		echo s > /proc/block/block_rule
	fi
	#add end
	ids=$(uci_get_state homecare_avira core ids)
	[ -z "$ids" ] || {
		fw s_del i f FORWARD ACCEPT { "-m conntrack --ctstate RELATED,ESTABLISHED" }
		fw s_add i f FORWARD ACCEPT 1 { "-o br-lan -m conntrack --ctstate RELATED,ESTABLISHED" }

	}
	syslog $LOG_INF_FUNCTION_ENABLE
}

fw_exit_parental_ctrl(){
	ids=$(uci_get_state homecare_avira core ids)
	[ -z "$ids" ] || {	
		fw s_del i f FORWARD ACCEPT { "-o br-lan -m conntrack --ctstate RELATED,ESTABLISHED" }
		fw s_add i f FORWARD ACCEPT 1 { "-m conntrack --ctstate RELATED,ESTABLISHED" }
	}
	
	for id in $ids
	do
		macs=$(uci_get_state homecare_avira core id_${id})
		for mac in $macs
		do
			fw s_del i f zone_lan_forward parental_ctrl_${id} { "-m mac --mac-source $mac" }
			fw s_del 4 m INPUT parental_ctrl_${id} { "-i br-lan -p udp -m udp --dport 53 -m mac --mac-source $mac" }
		done
		
		fw flush i f parental_ctrl_${id}
		fw del i f parental_ctrl_${id}

		fw flush 4 m parental_ctrl_${id}
		fw del 4 m parental_ctrl_${id}
	done

	local secure_split_support=$(uci get profile.@avira[0].secure_split_support -c "/etc/profile.d" -q)
	if [ "${secure_split_support}" = "yes" ]; then
		fw_del_web_filter_all
	fi
	
	fw_unload_device_info
	
	#add by wanghao
	fw_unload_dns_resp
	echo c > /proc/block/block_rule
	echo m > /proc/block/block_rule
	#add end

	uci_revert_state homecare_avira
	uci_toggle_state homecare_avira core "" 0
	syslog $LOG_INF_FUNCTION_DISABLE
}
