#!/bin/sh
# Author: CR

PC_LIBDIR=${PC_LIBDIR:-/lib/parental_control}

get_owner_id()
{
	config_get ownerid $1 owner_id
	if [ -n "$ownerid" ];then
		found="1"
	fi
}

is_family_time_enable()
{
	if [ -f "/etc/config/family_time" ];then
		config_load family_time
		config_get family_time_enable familytime enable
		if [ "$family_time_enable" == "false" ];then
			found="0"
			return
		elif [ "$family_time_enable" == "true" ];then
			found="1"
		fi
	else
		found="0"
	fi

}

is_sec_enbale()
{
	local secure_split_support=$(uci get profile.@avira[0].secure_split_support -c "/etc/profile.d" -q)
	local paid_state=$(uci -q get avira.info.state)

	if [ "$paid_state" = "paid" ]; then
		if [ "${secure_split_support}" = "yes" ]; then
			config_get web_enable settings web_sec_enable
			config_get iot_enable settings iot_sec_enable
			config_get ins_enable settings intrusion_sec_enable
			if [ "$web_enable" == "true" ] || [ "$iot_enable" == "true" ] || [ "$ins_enable" == "true" ];then
				found="1"
				return
			else
				found="0"
			fi
		else
			config_get enable settings sec_enable
			if [ "$enable" == "true" ];then
				found="1"
				return
			else
				found="0"
			fi
		fi
	else
		found="0"
	fi
}

is_pctl_paid()
{
	if [ -f "/etc/config/avira" ];then
		config_load avira
		# config_get state info state "free"
		config_get service info service "stop"
		# if [ x"$state" == x"free" ];then
		if [ x"$service" == x"stop" ];then
			echo "0"
			return
		# elif [ x"$state" == x"paid" ];then
		elif [ x"$service" == x"start" ];then
			echo "1"
			return
		fi
	fi
}

check_url_class()
{
	config_get filter_categories_list $1 filter_categories_list "0"

	if [ -n "$filter_categories_list" -a "$filter_categories_list" != "0" ];then
		found="1"
	fi
}

should_load_avira_kctl()
{
	local paid=$(is_pctl_paid)
	if [ x"$paid" == x"1" ];then
		echo "paid , shoule load avira_kctl.ko" > /dev/console
		echo "1"
		return
	elif [ x"$paid" == x"0" ];then
		local found="0"
		config_load homecare_avira
		config_foreach check_url_class owner
		if [ "$found" == "1" ];then
			echo "url-class is actived, shoud load avira_kctl.ko" > /dev/console
			echo "1"
			return
		elif [ "$found" == "0" ];then
			echo "url-class is not actived" > /dev/console
			echo "0"
			return
		fi
	fi

}

is_pctl_empty()
{
	local found="0"
	if [ -f "/etc/config/homecare_avira" ];then
		config_load homecare_avira
		config_foreach get_owner_id owner 
		if [ "$found" == "1" ];then
			echo "found ownerid in config" > /dev/console
			echo "0"
			return
		fi

		#check family time
		is_family_time_enable
		if [ "$found" == "1" ];then
			echo "found familytime in config" > /dev/console
			echo "0"
			return
		fi

		#check avira security enable
		config_load homecare_avira
		is_sec_enbale
		if [ "$found" == "1" ];then
			echo "found sec in config" > /dev/console
			echo "0"
			return
		fi
	fi
	#found=0 -> pctl is emtpy 
	echo "not found in config" > /dev/console
	echo "1"
}

is_pctl_necessary()
{
	local ret="1"
	config_load wifi
	config_get factory_mode ap factorymode "0"
	if [ "$factory_mode" == "1" ];then
		ret="0"
	fi

	config_load sysmode
	config_get system_mode sysmode mode "Router"  #default is router
	if [ "$system_mode" == "AP" ]; then
		ret="0"
	fi

	config_load repacd
    config_get device_type repacd DeviceType 'RE'	
    if [ "$device_type" == 'RE' ]; then
    	ret="0"
    fi
	echo "$ret"
}


# used by other modules except parental_control_avira
simple_check()
{
	local ret
	ret=$(is_pctl_necessary)
	if [ "$ret" == "0" ];then
		echo "0"
		return
	fi

	local found="0"
	if [ -f "/etc/config/homecare_avira" ];then
		config_load homecare_avira
		config_foreach get_owner_id owner 
	fi
	if [ "$found" == "1" ];then
		echo "1"
		return
	fi

	#check family time
	is_family_time_enable
	if [ "$found" == "1" ];then
		echo "1"
		return
	fi

	#check avira security enable
	is_sec_enbale
	if [ "$found" == "1" ];then
		echo "1"
		return
	fi
	
	echo "0"
	
}


# "0" -> stop 
# "1" -> maybe start 
check_all()
{
	local ret
	ret=$(is_pctl_necessary)
	if [ "$ret" == "0" ];then
		echo "0"
		return
	fi

	ret=$(is_pctl_empty)

	if [ "$ret" == "1" ];then
		echo "echo 0 to init" > /dev/console
		echo "0"
		return
	fi

	#not empty
	echo "echo 1 to init" > /dev/console 
	echo "1"
	return

}