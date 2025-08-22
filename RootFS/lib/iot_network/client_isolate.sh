#!/bin/sh

NEW_ISOLATE_LIST_FILE="/tmp/new_isolate_list"
OLD_ISOLATE_LIST_FILE="/tmp/old_isolate_list"
TMP_ISOLATE_LIST_FILE="/tmp/tmp_isolate_list"

DEBUG_OUTOUT=1
LEVEL=6

local macs_add=""
local macs_del=""

iot_echo() {
    if [ "$DEBUG_OUTOUT" -gt 0 ]; then
        echo "${1}: ""$2"> /dev/console
        logger -p $LEVEL "${1} $2"
    fi
}

get_new_isolate_list() {
    local section="$1"

    local mac
    config_get mac "$section" mac
    config_get isolate "$section" enable_isolation

    mac=${mac//-/:}

    if [ -n "$mac" ]; then
        if [ "$isolate" == "1" ]; then
            echo $mac >> $NEW_ISOLATE_LIST_FILE
        fi
    fi
}

get_old_isolate_list() {
    iot_echo client_isolate "get isolate list"
    if [ -f /usr/sbin/tpbrctl ]; then
        tpbrctl getisotbl br-lan 128 | sed 1,2d > $OLD_ISOLATE_LIST_FILE
    else
        hyctl getisotbl br-lan 128 | sed 1,2d > $OLD_ISOLATE_LIST_FILE
    fi
}

client_isolate_update() {
    local mac

    for mac in $macs_add; do
        iot_echo client_isolate "add isolate list mac $mac"
        if [ -f /usr/sbin/tpbrctl ]; then
            tpbrctl addisotbl br-lan $mac
        else
            hyctl addisotbl br-lan $mac
        fi
    done

    for mac in $macs_del; do
        iot_echo client_isolate "del isolate list mac $mac"
        if [ -f /usr/sbin/tpbrctl ]; then
            tpbrctl delisotbl br-lan $mac
        else
            hyctl delisotbl br-lan $mac
        fi
    done
}

client_isolate_flush() {
    iot_echo client_isolate "flush isolate list"
    if [ -f /usr/sbin/tpbrctl ]; then
        tpbrctl delisotbl br-lan all
    else
        hyctl delisotbl br-lan all
    fi
}

creat_tmp_file() {
    touch $OLD_ISOLATE_LIST_FILE
    touch $NEW_ISOLATE_LIST_FILE
    touch $TMP_ISOLATE_LIST_FILE
}

clear_tmp_file() {
    [ -f "$OLD_ISOLATE_LIST_FILE" ] && rm $OLD_ISOLATE_LIST_FILE
    [ -f "$NEW_ISOLATE_LIST_FILE" ] && rm $NEW_ISOLATE_LIST_FILE
    [ -f "$TMP_ISOLATE_LIST_FILE" ] && rm $TMP_ISOLATE_LIST_FILE
}

client_isolate_config_all() {
    local system_mode=$1
    local isolate_enable=$2

    if [ "$isolate_enable" = "0" ] || [ "$system_mode" = "AP" ]; then
        iot_echo client_isolate "client isolate is disable"
        client_isolate_flush
        if [ -f /proc/tpbr_filter/iot_isolate ]; then
            echo 0 > /proc/tpbr_filter/iot_isolate
        else
            echo 0 > /proc/hyfi_filter/iot_isolate
        fi
        return 0
    fi

    clear_tmp_file
    creat_tmp_file

    get_old_isolate_list

    config_load client_mgmt
    config_foreach get_new_isolate_list client

    sort $NEW_ISOLATE_LIST_FILE $OLD_ISOLATE_LIST_FILE | uniq > $TMP_ISOLATE_LIST_FILE

    macs_add=$(sort $OLD_ISOLATE_LIST_FILE $TMP_ISOLATE_LIST_FILE | uniq -u)
    macs_del=$(sort $NEW_ISOLATE_LIST_FILE $TMP_ISOLATE_LIST_FILE | uniq -u)

    iot_echo client_isolate "isolate list add macs $macs_add"
    iot_echo client_isolate "isolate list del macs $macs_del"

    if [ "$macs_add" = "" -a "$macs_del" = "" ]; then 
        iot_echo client_isolate "isolate list has no change"
        clear_tmp_file
        return 0
    fi

    client_isolate_update

    clear_tmp_file
}
