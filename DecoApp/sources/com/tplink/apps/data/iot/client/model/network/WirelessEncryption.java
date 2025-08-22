package com.tplink.apps.data.iot.client.model.network;

public @interface WirelessEncryption {
    public static final String NONE = "none";
    public static final String OWE = "owe";
    public static final String WPA2 = "wpa2";
    public static final String WPA2_WPA = "wpa2+wpa";
    public static final String WPA3 = "wpa3";
    public static final String WPA3_WPA2 = "wpa3+wpa2";
}
