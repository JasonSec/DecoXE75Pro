package com.tplink.tpm5.component.more.internetbackup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface HotspotInternetTestStatus {
    public static final String IDLE = "idle";
    public static final String TESTING = "testing";
}
