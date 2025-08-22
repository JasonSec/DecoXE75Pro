package com.tplink.tpm5.component.more.optimization.tm.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface TMScanState {
    public static final String IDLE = "idle";
    public static final String INIT = "init";
    public static final String OPTIMIZING = "optimizing";
    public static final String SCANNING = "scanning";
    public static final String UNKNOWN = "unknown";
    public static final String WAITING = "waiting";
}
