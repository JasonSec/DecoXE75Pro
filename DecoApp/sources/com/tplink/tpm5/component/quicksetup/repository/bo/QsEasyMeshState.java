package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface QsEasyMeshState {
    public static final String ACCESSED = "accessed";
    public static final String FAILED = "failed";
    public static final String SCANNING = "scanning";
    public static final String WAITING = "waiting";
}
