package com.tplink.nbu.bean.notification;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ClientStatus {
    public static final int OFFLINE = 1;
    public static final int ONLINE = 0;
}
