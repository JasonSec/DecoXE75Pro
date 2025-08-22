package com.tplink.tpm5.component.more.camerasecurity.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface TimeBlockModeType {
    public static final String DAILY = "daily";
    public static final String WORKDAY = "workday";
}
