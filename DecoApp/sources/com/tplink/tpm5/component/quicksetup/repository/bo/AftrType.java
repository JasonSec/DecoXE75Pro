package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AftrType {
    public static final String AUTO = "auto";
    public static final String MANUAL = "manual";
}
