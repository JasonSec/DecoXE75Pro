package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface HomeCareTimeMode {
    public static final String CUSTOM = "custom";
    public static final String DAILY = "daily";
    public static final String WORKDAY = "workday";
}
