package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface TimeMode {
    public static final String CUSTOM = "custom";
    public static final String DAILY = "daily";
    public static final String WORKDAY = "workday";
}
