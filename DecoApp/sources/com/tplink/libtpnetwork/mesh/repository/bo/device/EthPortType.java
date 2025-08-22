package com.tplink.libtpnetwork.mesh.repository.bo.device;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface EthPortType {
    public static final String ETHERNET_BACKHAUL = "eth_bkhl";
    public static final String IPTV = "iptv";
    public static final String LAN = "lan";
    public static final String VOIP = "voip";
    public static final String WAN = "wan";
}
