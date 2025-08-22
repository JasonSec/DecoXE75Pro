package com.tplink.nbu.define;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ProviderClass {
    public static final String AWS = "AWS";
    public static final String KSC = "KSC";
    public static final String PROXY_AWS = "PROXY_AWS";
    public static final String PROXY_KSC = "PROXY_KSC";
}
