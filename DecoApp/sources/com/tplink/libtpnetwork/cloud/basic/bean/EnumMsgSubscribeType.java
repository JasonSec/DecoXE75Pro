package com.tplink.libtpnetwork.cloud.basic.bean;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.network.message.bean.MessageType;
import java.util.HashMap;
import java.util.Map;

public enum EnumMsgSubscribeType {
    ALL(1, "all"),
    NEW_CLIENT_NOTIFY(2, CloudNotificationMsgType.NEW_DEVICE_JOINED),
    MONTHLY_REPORT_NOTIFY(3, "monthly_report_notify"),
    NEW_FIRMWARE(4, "newFirmware"),
    NEW_FIRMWARE_DOWNLOAD(5, "new_fw_downloaded_notify"),
    NEW_FIRMWARE_DOWNLOAD_FAILED(6, "new_fw_download_failed_notify"),
    SECURITY_DATABASE_UPDATE(6, "sec_db_updt"),
    SECURITY_ALERT(7, "sec_alert"),
    PARENTAL_INSIGHT_WEBSITE(8, "parctrl_ins_ws"),
    IOT_CLIENT_ALERT(9, "iot_client_alert"),
    DECO_NEW_FIRMWARE(10, "decoNewFirmware"),
    HALO_NEW_FIRMWARE(10, "halo_new_firmware"),
    AUTO_UPGRADE(11, "auto_upgrade"),
    USAGE_ALERT(12, MessageType.USAGE_ALERT),
    BACKUP_ALERT(13, "backup_alert"),
    TRIGGER_NOTIFICATION(14, "trigger_noti"),
    CAMERA_SECURITY(15, CloudNotificationMsgType.CAMERA_SECURITY),
    WHITE_ACCESS_CLIENT_NOTIFY(16, "white_access_client_notify"),
    NEW_DEVICE_ALERT(97, "new_device_alert"),
    KNOWN_DEVICE_ALERT(98, "known_device_alert"),
    IN_APP_MARKETING(99, "in_app_marketing"),
    UNKNOWN(100, "unknown"),
    MORE_INTERNET_TIME(104, "more_internet_time"),
    WEBSITE_ACCESS_REQUEST(105, "website_access_request"),
    SUBSCRIPTION(107, "subscription"),
    SECURITY_EVENTS(109, "security_events"),
    WEEK_REPORT(110, "week_report"),
    MONTH_REPORT(111, "month_report"),
    HOMESHIELD_MONTHLY_REPORT_NOTIFY(112, "homeshield_monthly_report_notify"),
    IAC_EVENTS(120, "iac_events"),
    HOME_CARE_MORE_INTERNET_TIME(121, CloudNotificationMsgType.HOME_CARE_MORE_INTERNET_TIME),
    HOME_CARE_WEBSITE_ACCESS_REQUEST(122, CloudNotificationMsgType.HOME_CARE_WEBSITE_ACCESS_REQUEST),
    RENEWAL_FAIL(123, "Deco.RenewalFail");
    
    private static Map<String, EnumMsgSubscribeType> stringToEnum;
    private String name;
    private int value;

    static {
        stringToEnum = new HashMap();
        for (EnumMsgSubscribeType enumMsgSubscribeType : values()) {
            stringToEnum.put(enumMsgSubscribeType.getName(), enumMsgSubscribeType);
        }
    }

    private EnumMsgSubscribeType(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public static EnumMsgSubscribeType fromString(String str) {
        return TextUtils.isEmpty(str) ? UNKNOWN : stringToEnum.get(str) == null ? UNKNOWN : stringToEnum.get(str);
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }

    @NonNull
    public String toString() {
        return getName();
    }
}
