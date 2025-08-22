package com.tplink.tpm5.component.network.message.repository.bo;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.network.message.bean.MessageType;
import java.util.HashMap;
import java.util.Map;

public enum EnumTMPMessageType {
    NEW_CLIENT("new_client"),
    SOME_ERROR("some_error"),
    INTERNET_DOWN("inet_down"),
    NEW_REPORT_V1("new_report"),
    NEW_FIRMWARE("new_fw"),
    NEW_APP("new_app"),
    FIRMWARE_DOWNLOADED("new_fw_downloaded"),
    FIRMWARE_DOWNLOAD_FAILED("new_fw_download_failed"),
    TRIGGER_NOTIFICATION("trigger_noti"),
    SECURITY_DATABASE_UPDATE("sec_db_updt"),
    SECURITY_ALERT("sec_alert"),
    PARENTAL_CTRL_INSIGHTS("parctrl_ins_ws"),
    IOT_CLIENT_ALERT("iot_client_alert"),
    AUTOMATION_INFANT_LOOP("auto_infnt_loop"),
    NEW_REPORT_V2("new_report_v2"),
    COORDINATOR_RESET("coord_reset"),
    AUTO_PAIR("auto_pair"),
    NEW_REPORT_WEEKLY("new_report_weekly"),
    SECURITY_EVENTS("security_events"),
    AUTO_UPDATE("auto_update"),
    USAGE_ALERT(MessageType.USAGE_ALERT),
    BACKUP_ALERT("backup_alert"),
    WEBSITE_ACCESS_EVENT("website_access_event"),
    EXTRA_TIME_EVENT("extra_time_event"),
    SUBSCRIPTION_EXPIRED("SUBSCRIPTION_EXPIRED"),
    ABNORMAL_LOGIN("abnormalLogin"),
    REQUEST_SCREEN_TIME("request_screen_time"),
    SKIP_TIME_CONTROL("skip_time_control"),
    UNLOCK_TERMINAL("unlock_terminal"),
    RELIEVE_APP_LIMIT("relieve_app_limit"),
    KIDS_CERTIFICATE_EXPIRED("kids_certificate_expired"),
    KIDS_ONLINE_STATUS("kids_online_status"),
    CAMERA_SECURITY("camera_security"),
    BLOCK_MODE_ALERT("block_mode_alert"),
    CLIENT_ACCESS_EVENT("clientAccessEvent"),
    LOW_CONNECTION(MessageType.LOW_CONNECTION),
    IAC("iac"),
    RENEWAL_FAIL("Deco.RenewalFail");
    
    private static Map<String, EnumTMPMessageType> data;
    private String name;

    static {
        data = new HashMap();
        for (EnumTMPMessageType enumTMPMessageType : values()) {
            data.put(enumTMPMessageType.getName(), enumTMPMessageType);
        }
    }

    private EnumTMPMessageType(String str) {
        this.name = str;
    }

    public static EnumTMPMessageType fromString(String str) {
        if (!TextUtils.isEmpty(str)) {
            return data.get(str);
        }
        return null;
    }

    public String getName() {
        return this.name;
    }

    @NonNull
    public String toString() {
        return getName();
    }
}
