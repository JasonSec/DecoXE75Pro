package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DsLiteTypeAftr {
    public static final String TRANSIX_AFTR = "gw.transix.jp";
    public static final String V6_CONNECT_AFTR = "dslite.v6connect.net";
    public static final String XPASS_AFTR = "dgw.xpass.jp";
}
