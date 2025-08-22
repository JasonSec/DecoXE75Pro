package com.tplink.nbu.bean.billing;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ProductPlatform {
    public static final String ANDROID = "android_iap";
    public static final String IOS = "ios_iap";
}
