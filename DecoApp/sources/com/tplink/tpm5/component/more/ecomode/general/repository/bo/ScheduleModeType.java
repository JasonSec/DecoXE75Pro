package com.tplink.tpm5.component.more.ecomode.general.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ScheduleModeType {
    public static final String ALL_DAY = "all_day";
    public static final String CUSTOM = "custom";
}
