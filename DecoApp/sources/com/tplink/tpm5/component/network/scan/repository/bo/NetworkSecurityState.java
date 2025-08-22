package com.tplink.tpm5.component.network.scan.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface NetworkSecurityState {
    public static final String ABORT = "abort";
    public static final String CHECKING = "checking";
    public static final String SAFE = "safe";
    public static final String UNKNOWN = "unknown";
    public static final String UNSAFE = "unsafe";
    public static final String WAITING = "waiting";
}
