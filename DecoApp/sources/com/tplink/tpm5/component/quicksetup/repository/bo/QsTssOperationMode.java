package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface QsTssOperationMode {
    public static final String MODE_3G_MODEM = "3g_4g_modem";
    public static final String MODE_5G_MODEM = "4g_5g_modem";
    public static final String MODE_AP = "ap";
    public static final String MODE_CLIENT = "client";
    public static final String MODE_DSL_MODEM = "dsl_modem";
    public static final String MODE_PON_MODEM = "pon_modem";
    public static final String MODE_RE = "re";
    public static final String MODE_ROUTER = "router";
    public static final String MODE_WISP = "wisp";
}
