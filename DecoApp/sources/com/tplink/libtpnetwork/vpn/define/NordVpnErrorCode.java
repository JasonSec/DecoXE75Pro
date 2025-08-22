package com.tplink.libtpnetwork.vpn.define;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface NordVpnErrorCode {
    public static final int COMMON_FAILED = -1;
    public static final int COMMON_SUCCESS = 0;
    public static final int ERROR_INVALID_TOKEN = 401;
}
