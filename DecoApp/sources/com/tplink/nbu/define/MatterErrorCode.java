package com.tplink.nbu.define;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface MatterErrorCode {
    public static final int SE_BAD_TOKEN_FORMAT = 10001;
    public static final int SE_DEVICE_UNBIND = 10007;
    public static final int SE_INTERNAL_ERROR = 500;
    public static final int SE_INVALID_DEVICE_ID = 10006;
    public static final int SE_INVALID_REQUEST_PARAMS = 10100;
    public static final int SE_INVALID_TOKEN = 10000;
    public static final int SE_OK = 0;
}
