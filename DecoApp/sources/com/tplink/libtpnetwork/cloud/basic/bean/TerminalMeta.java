package com.tplink.libtpnetwork.cloud.basic.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface TerminalMeta {
    public static final String ANDROID = "1";
    public static final String IPAD = "4";
    public static final String IPHONE = "3";
    public static final String IPHONE_NOTCH = "2";
    public static final String UNKNOWN = "0";
}
