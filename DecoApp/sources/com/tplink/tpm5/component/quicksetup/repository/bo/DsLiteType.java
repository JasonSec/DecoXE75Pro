package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DsLiteType {
    public static final String OTHER = "other";
    public static final String TRANSIX = "transix";
    public static final String V6_CONNECT = "v6connect";
    public static final String XPASS = "xpass";
}
