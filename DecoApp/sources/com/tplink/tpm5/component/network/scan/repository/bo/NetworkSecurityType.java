package com.tplink.tpm5.component.network.scan.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface NetworkSecurityType {
    public static final String DMZ = "dmz";
    public static final String FIRMWARE_VER = "firmware_ver";
    public static final String GUEST_NETWORK = "guest_network";
    public static final String GUEST_NETWORK_6G = "guest_network_6g";
    public static final String PORT_FORWARDING = "port_forwarding";
    public static final String PORT_TRIGGER = "port_trigger";
    public static final String UPNP = "upnp";
    public static final String WAN_PING = "wan_ping";
    public static final String WAN_WEB_ACCESS = "wan_web_access";
    public static final String WIFI_PASSWORD = "wifi_password";
    public static final String WIFI_PASSWORD_6G = "wifi_password_6g";
    public static final String WIFI_PASSWORD_IOT = "wifi_password_iot";
    public static final String WIFI_PASSWORD_MLO = "wifi_password_mlo";
    public static final String WIRELESS_ENCRYPTION = "wireless_encryption";
    public static final String WIRELESS_ENCRYPTION_6G = "wireless_encryption_6g";
    public static final String WIRELESS_ENCRYPTION_IOT = "wireless_encryption_iot";
    public static final String WIRELESS_ENCRYPTION_MLO = "wireless_encryption_mlo";
    public static final String WPS = "wps";
}
