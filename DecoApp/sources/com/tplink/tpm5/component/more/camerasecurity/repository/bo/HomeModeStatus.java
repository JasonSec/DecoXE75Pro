package com.tplink.tpm5.component.more.camerasecurity.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface HomeModeStatus {
    public static final String BLOCKED = "blocked";
    public static final String UNBLOCKED = "unblocked";
}
