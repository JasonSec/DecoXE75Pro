package com.tplink.nbu.bean.notification;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface NotificationStatus {
    public static final int DISABLE = 0;
    public static final int ENABLE = 1;
}
