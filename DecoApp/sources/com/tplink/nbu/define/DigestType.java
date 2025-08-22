package com.tplink.nbu.define;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DigestType {
    public static final String MD5 = "MD5";
    public static final String NO_DIGEST = "NO_DIGEST";
    public static final String SHA256 = "SHA256";
}
