package com.tplink.tpm5.component.more.afc.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AfcDeviceStatus {
    public static final int AFC_SERVER_ERROR = 1003;
    public static final int CHANNEL_ERROR = 1002;
    public static final int CURRENT_CHANNEL_NO_DEED_IMPROVE = 1008;
    public static final int CURRENT_LOCATION_ERROR = 1005;
    public static final int DEVICE_SETTING_GET_ERROR = 1006;
    public static final int EFFECT = 1000;
    public static final int FAIL = -1;
    public static final int LOADING = 1001;
    public static final int NETWORK_6G_OFF_ERROR = 1004;
    public static final int OBTAIN_CURRENT_LOCATION_ERROR = 1007;
}
