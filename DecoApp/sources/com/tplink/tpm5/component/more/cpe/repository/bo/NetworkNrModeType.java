package com.tplink.tpm5.component.more.cpe.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface NetworkNrModeType {
    public static final String AUTO = "auto";
    public static final String NSA_ONLY = "nsa_only";
    public static final String SA_ONLY = "sa_only";
}
