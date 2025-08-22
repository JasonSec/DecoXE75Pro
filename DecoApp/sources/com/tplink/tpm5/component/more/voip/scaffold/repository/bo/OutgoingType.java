package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface OutgoingType {
    public static final String SPECIFY_NUMBER = "specify_number";
    public static final String SPECIFY_PREF = "specify_prefix";
}
