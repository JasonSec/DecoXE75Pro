package com.tplink.apps.data.iot.client.model.network;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface NetworkType {
    public static final String NETWORK_GUEST = "NETWORK_GUEST";
    public static final String NETWORK_GUEST_V2 = "Guest";
    public static final String NETWORK_IOT = "NETWORK_IOT";
    public static final String NETWORK_IOT_V2 = "IoT";
    public static final String NETWORK_MAIN = "NETWORK_MAIN";
    public static final String NETWORK_MAIN_V2 = "Master";
    public static final String NETWORK_MLO = "NETWORK_MLO";
    public static final String NETWORK_MLO_V2 = "MLO";
}
