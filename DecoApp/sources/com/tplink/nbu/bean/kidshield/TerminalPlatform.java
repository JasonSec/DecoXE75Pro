package com.tplink.nbu.bean.kidshield;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface TerminalPlatform {
    public static final String ANDROID = "Android";
    public static final String IOS = "iOS";
}
