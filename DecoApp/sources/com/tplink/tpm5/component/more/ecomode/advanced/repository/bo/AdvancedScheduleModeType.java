package com.tplink.tpm5.component.more.ecomode.advanced.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AdvancedScheduleModeType {
    public static final String ALWAYS = "always";
    public static final String CUSTOM = "custom";
    public static final String DAILY = "daily";
    public static final String WORKDAY = "workday";
}
