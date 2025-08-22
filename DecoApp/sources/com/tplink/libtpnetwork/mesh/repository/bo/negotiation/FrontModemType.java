package com.tplink.libtpnetwork.mesh.repository.bo.negotiation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface FrontModemType {
    public static final String MODEM_BRIDGE = "bridge";
    public static final String MODEM_ROUTER = "router";
}
