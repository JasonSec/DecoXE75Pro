package com.tplink.nbu.define;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface FileEncryptMode {
    public static final String AES_128_CTR = "AES_128_CTR";
    public static final String CLEAR_TEXT = "CLEAR_TEXT";
}
