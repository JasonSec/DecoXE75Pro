package com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum MessageType {
    new_client,
    some_error,
    inet_down,
    new_fw,
    new_report,
    trigger_noti,
    new_fw_downloaded,
    new_fw_download_failed,
    sec_db_updt,
    sec_alert,
    parctrl_ins_ws,
    iot_client_alert,
    auto_infnt_loop,
    new_report_v2,
    coord_reset,
    others;
    
    private static Map<String, MessageType> stringToEnum;

    static {
        stringToEnum = new HashMap();
        for (MessageType messageType : values()) {
            stringToEnum.put(messageType.toString(), messageType);
        }
    }

    public static MessageType fromString(String str) {
        return TextUtils.isEmpty(str) ? others : stringToEnum.get(str) == null ? others : stringToEnum.get(str);
    }
}
