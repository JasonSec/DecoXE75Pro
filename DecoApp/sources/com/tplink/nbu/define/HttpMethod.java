package com.tplink.nbu.define;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface HttpMethod {
    public static final String POST = "POST";
    public static final String PUT = "PUT";
}
