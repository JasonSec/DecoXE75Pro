package com.tplink.nbu.define;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AbTestErrorCode {
    public static final int SE_FINISH_PAUSE = -9996;
    public static final int SE_NEW_USER_FROM_WEB = -9998;
    public static final int SE_OFFLINE_COUNTRY_NOT_RIGHT = -9999;
    public static final int SE_OK = 0;
    public static final int SE_REACH_LIMIT_NUMBER = -9997;
}
