package com.tplink.tpm5.component.more.managers.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ManagerPermissionType {
    public static final String EDIT = "write";
    public static final String HIDE = "hide";
    public static final String READ = "read";
}
