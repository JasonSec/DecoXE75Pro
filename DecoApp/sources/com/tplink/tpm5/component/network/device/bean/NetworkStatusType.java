package com.tplink.tpm5.component.network.device.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface NetworkStatusType {
    public static final int BACKUP_ONLINE = 5;
    public static final int NO_NETWORK = 3;
    public static final int OFFLINE = 2;
    public static final int STRONG = 0;
    public static final int WARNING = 4;
    public static final int WEAK = 1;
}
