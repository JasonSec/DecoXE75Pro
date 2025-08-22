package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DslMode {
    public static final String ADSL = "adsl";
    public static final String VDSL = "vdsl";
}
