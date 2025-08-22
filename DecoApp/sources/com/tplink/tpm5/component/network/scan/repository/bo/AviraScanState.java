package com.tplink.tpm5.component.network.scan.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AviraScanState {
    public static final String ABORT = "abort";
    public static final String IDLE = "idle";
    public static final String SCANNING = "scanning";
    public static final String UNKNOWN = "unknown";
    public static final String WAITING = "waiting";
}
