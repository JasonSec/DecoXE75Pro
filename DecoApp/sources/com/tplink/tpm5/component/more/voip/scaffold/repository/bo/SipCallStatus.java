package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface SipCallStatus {
    public static final String STATUS_CALLING = "calling";
    public static final String STATUS_IDLE = "idle";
}
