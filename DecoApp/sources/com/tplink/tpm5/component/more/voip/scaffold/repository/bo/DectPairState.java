package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DectPairState {
    public static final String IDLE = "idle";
    public static final String PARING = "paring";
}
