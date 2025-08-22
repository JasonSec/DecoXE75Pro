package com.tplink.tpm5.component.network.message.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface MessageType {
    public static final String ABNORMAL_LOGIN = "abnormalLogin";
    public static final String APP_UPDATE = "app_update";
    public static final String CAMERA_SECURITY = "camera_security";
    public static final String FIRMWARE_UPDATE = "firmware_update";
    public static final String IAC = "iac";
    public static final String LOW_CONNECTION = "low_connection";
    public static final String NETWORK = "network";
    public static final String NETWORK_SECURITY = "network_security";
    public static final String NEW_DEVICE = "new_device";
    public static final String PARENTAL_CONTROLS = "parental_controls";
    public static final String RENEWAL_FAIL = "Deco.RenewalFail";
    public static final String REPORT = "report";
    public static final String SMART_HOME = "smart_home";
    public static final String SUBSCRIPTION_EXPIRED = "SUBSCRIPTION_EXPIRED";
    public static final String USAGE_ALERT = "usage_alert";
}
