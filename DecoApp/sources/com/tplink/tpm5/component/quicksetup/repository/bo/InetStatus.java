package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface InetStatus {
    public static final String LIMITED = "limited";
    public static final String OFFLINE = "offline";
    public static final String ONLINE = "online";
}
