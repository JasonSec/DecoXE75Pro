package com.tplink.libtpinappmessaging.inteface;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ErrorCode {
    public static final int COMMON_ERROR = -1;
    public static final int EMPTY_ACCOUNT_ID = -3;
    public static final int SPLASH_TIME_OUT = -2;
}
