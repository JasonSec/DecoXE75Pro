package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface CallType {
    public static final String FORWARD = "forward";
    public static final String INCOMING = "incoming";
    public static final String MISSED = "missed";
    public static final String OUTGOING = "outgoing";
}
