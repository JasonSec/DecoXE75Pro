package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface QsTssInternetConnectionType {
    public static final String BRIDGE = "bridge";
    public static final String DS_LITE = "dslite";
    public static final String DYNAMIC_IP = "dynamic_ip";
    public static final String IPOA = "ipoa";
    public static final String L2TP = "l2tp";
    public static final String OCN = "ocn";
    public static final String PPPOA = "pppoa";
    public static final String PPPOE = "pppoe";
    public static final String PPTP = "pptp";
    public static final String STATIC_IP = "static_ip";
    public static final String V6_PLUS = "v6_plus";
}
