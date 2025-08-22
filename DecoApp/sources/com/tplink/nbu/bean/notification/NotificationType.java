package com.tplink.nbu.bean.notification;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface NotificationType {
    public static final int KNOWN_DEVICE = 2;
    public static final int NEW_DEVICE = 1;
}
