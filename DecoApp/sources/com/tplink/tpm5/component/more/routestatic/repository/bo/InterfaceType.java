package com.tplink.tpm5.component.more.routestatic.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface InterfaceType {
    public static final String INTERNET = "internet";
    public static final String L2TPVPN_SERVER = "l2tpvpn_server";
    public static final String LAN = "lan";
    public static final String OPENVPN_SERVER = "openvpn_server";
    public static final String PPTPVPN_SERVER = "pptpvpn_server";
    public static final String VPN_CLIENT = "vpn_client";
    public static final String WAN = "wan";
    public static final String WIREGUARDVPN_SERVER = "wireguardvpn_server";
}
