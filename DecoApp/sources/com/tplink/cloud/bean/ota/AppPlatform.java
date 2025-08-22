package com.tplink.cloud.bean.ota;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AppPlatform {
    public static final String ANDROID = "android";
    public static final String IOS = "ios";
}
