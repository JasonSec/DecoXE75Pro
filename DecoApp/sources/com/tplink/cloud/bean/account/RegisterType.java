package com.tplink.cloud.bean.account;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface RegisterType {
    public static final String EMAIL = "EMAIL";
    public static final String MOBILE = "MOBILE";
}
