package com.tplink.tpm5.component.more.comboport.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ComboPortType {
    public static final int ETHERNET_PORT = 0;
    public static final int SPF_PORT = 1;
}
