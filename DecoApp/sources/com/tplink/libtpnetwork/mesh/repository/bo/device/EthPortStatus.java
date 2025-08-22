package com.tplink.libtpnetwork.mesh.repository.bo.device;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface EthPortStatus {
    public static final String DIAL_FAILED = "dial_failed";
    public static final String NO_INTERNET = "no_internet";
    public static final String UNPLUGGED = "unplugged";
    public static final String WELL = "well";
}
