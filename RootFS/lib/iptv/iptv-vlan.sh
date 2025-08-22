#!/bin/ash

. /lib/iptv/iptv.sh
. /lib/functions.sh

iptv_params_check() {
    local old_iptv_id=`cat /tmp/apsd.json | grep iptv_vlan_id | tr -cd "[0-9]"`
    local old_iptv_backhaul_id=`cat /tmp/apsd.json | grep iptv_vlan_backhaul_id | tr -cd "[0-9]"`
    if [ "$old_iptv_id" != "$iptv_vid" ] || [ "$old_iptv_backhaul_id" != "$iptv_backhaul_vid" ]; then
        /etc/init.d/apsd restart > /dev/null 2>&1 &
    fi
    /etc/init.d/repacd reload > /dev/null 2>&1 &
}

iptv_check_and_set() {

    local iptv_port 

    config_load iptv_v2
    config_get iptv_enable info enable "0"
    config_get iptv_vid info iptv_vid "0"
    config_get iptv_prio info iptv_prio "0"
    config_get iptv_type info iptv_type "normal"
    config_get iptv_backhaul_vid info iptv_backhaul_vid "491"
    config_clear
    
    config_load plc_sync
    config_get plc_iptv_backhaul_vid vlan iptv_vlan_id "391"
    config_clear

    local plc_enable=$(uci get plc.config.Enabled -c /etc/config)
    local device_id=$(getfirm DEV_ID)
    local role=$(uci get bind_device_list."$device_id".role 2>/dev/null)

    count_self_iptv_ports "$device_id" iptv_port
    iptv_echo "!!!!!!!!!!!!self iptv_port is $iptv_port"

    set_mode="$1"
    lan_vid=$(echo $@ | awk '{$1 = ""; print $0}')

    local sys_mode
    config_load sysmode
    config_get sys_mode sysmode mode 'Router'
    config_clear

    echo "sys_mode:$sys_mode" > /dev/console
    
    [ "$sys_mode" != "Router" ] && exit 0
    
    echo "iptv_enable:$iptv_enable" > /dev/console

    if [ "$role" = "RE" ]; then
        #FIXME RE should set IPTV port 
        #destroy_iptv "$iptv_type"
        if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
            __setup_re_iptv "$iptv_backhaul_vid" "$iptv_prio" "$iptv_type" "$iptv_port" "$iptv_enable" "$plc_iptv_backhaul_vid"
        else
            __setup_re_iptv "$iptv_backhaul_vid" "$iptv_prio" "$iptv_type" "$iptv_port" "$iptv_enable"
        fi
    elif [ "$set_mode" = "set" ] || [ "$set_mode" = "reload" ]; then

        if [ "$iptv_enable" = "0" ] && [ "$iptv_type" = "normal" ]; then
            destroy_iptv "$iptv_vid" "$iptv_type" "$lan_vid"
        else
            if [ "$plc_enable" = "1" ] && [ -n "$plc_iptv_backhaul_vid" ]; then
                setup_iptv "$iptv_vid" "$iptv_prio" "$iptv_type" "$iptv_port" "$iptv_backhaul_vid" "$plc_iptv_backhaul_vid" "$lan_vid" 
            else
                setup_iptv "$iptv_vid" "$iptv_prio" "$iptv_type" "$iptv_port" "$iptv_backhaul_vid" "$lan_vid"
            fi
        fi

    elif [ "$set_mode" = "clear" ]; then
        clear_iptv "$iptv_type"
    fi

    #. /usr/lib/wanDetect/set_static_mac.sh

    if [ "$set_mode" = "reload" ]; then

        echo "iptv_params_check" > /dev/console
        iptv_params_check
    fi

}

[ -z "$1" ] && exit 0

iptv_check_and_set $@


