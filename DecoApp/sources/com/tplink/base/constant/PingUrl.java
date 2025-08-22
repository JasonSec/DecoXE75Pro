package com.tplink.base.constant;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class PingUrl {

    @Retention(RetentionPolicy.SOURCE)
    public @interface PING_URL {
        public static final String PING_BING = "www.bing.com";
        public static final String PING_GOOGLE = "www.google.com";
    }
}
