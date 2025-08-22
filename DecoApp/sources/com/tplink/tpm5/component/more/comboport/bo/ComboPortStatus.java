package com.tplink.tpm5.component.more.comboport.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ComboPortStatus {
    public static final String LAN = "lan";
    public static final String WAN = "wan";
}
