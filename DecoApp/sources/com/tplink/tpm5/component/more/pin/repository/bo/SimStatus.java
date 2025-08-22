package com.tplink.tpm5.component.more.pin.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface SimStatus {
    public static final String BLOCKED = "blocked";
    public static final String NO_SIM = "no_sim";
    public static final String PIN_LOCK = "pin_lock";
    public static final String PIN_VERIFIED = "pin_verified";
    public static final String PUK_LOCK = "puk_lock";
    public static final String READY = "ready";
    public static final String UNKNOWN = "unknown";
}
