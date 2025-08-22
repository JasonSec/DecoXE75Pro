package com.tplink.nbu.bean.kidshield;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface TerminalType {
    public static final String PAD = "pad";
    public static final String PHONE = "phone";
}
