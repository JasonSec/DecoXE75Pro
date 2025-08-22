package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DialStatus {
    public static final String CONNECTED = "connected";
    public static final String CONNECTING = "connecting";
    public static final String DISCONNECTED = "disconnected";
    public static final String DISCONNECTING = "disconnecting";
    public static final String NO_SERVICE = "no_service";
    public static final String NO_SIGNAL = "no_signal";
    public static final String UNKNOWN = "unknown";
}
