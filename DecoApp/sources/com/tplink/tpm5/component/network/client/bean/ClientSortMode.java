package com.tplink.tpm5.component.network.client.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ClientSortMode {
    public static final int SORT_BY_CLIENT_NAME = 0;
    public static final int SORT_BY_CLIENT_TYPE = 3;
    public static final int SORT_BY_CONNECTION_TYPE = 2;
    public static final int SORT_BY_IP_ADDRESS = 4;
    public static final int SORT_BY_MAC_ADDRESS = 5;
    public static final int SORT_BY_NETWORK_TYPE = 1;
}
