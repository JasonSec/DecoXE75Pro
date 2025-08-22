package com.tplink.tpm5.component.more.ecomode.general.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface PowerModeType {
    public static final String AUTO_POWER = "auto_power";
    public static final String LOW_POWER = "low_power";
    public static final String NORMAL_POWER = "normal_power";
    public static final String SUPER_LOW_POWER = "super_low_power";
}
