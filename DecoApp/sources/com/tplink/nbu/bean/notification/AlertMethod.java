package com.tplink.nbu.bean.notification;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AlertMethod {
    public static final int EMAIL = 2;
    public static final int PUSH_NOTIFICATIONS = 1;
}
