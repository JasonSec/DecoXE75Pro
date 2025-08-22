package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DialType {
    public static final String BRIDGE = "bridge";
    public static final String DS_LITE = "dslite";
    public static final String DS_LITE_OTHER = "ds_lite_other";
    public static final String DS_LITE_TRANSIX = "ds_lite_transix";
    public static final String DS_LITE_V6_CONNECT = "ds_lite_v6_connect";
    public static final String DS_LITE_XPASS = "ds_lite_xpass";
    public static final String DYNAMIC = "dynamic_ip";
    public static final String DYNAMIC_IPV6 = "dynamic_ipv6";
    public static final String IPOA = "ipoa";
    public static final String IPV6_6RD = "6rd";
    public static final String IPV6_TO_IPV4 = "6to4";
    public static final String L2TP = "l2tp";
    public static final String MAP_E_IPV6_OPTION = "map_e_ipv6_option";
    public static final String MAP_E_OCN = "map_e_ocn";
    public static final String MAP_E_V6_PLUS = "map_e_v6_plus";
    public static final String OCN = "ocn";
    public static final String PPPOA = "pppoa";
    public static final String PPPOE = "pppoe";
    public static final String PPPOEV6 = "pppoev6";
    public static final String PPTP = "pptp";
    public static final String STATIC = "static_ip";
    public static final String UNKNOWN = "unknown";
    public static final String V6_PLUS = "v6_plus";
}
