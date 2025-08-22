package com.tplink.nbu.bean.billing;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface SubscriptionGroup {
    public static final String HOMECARE_ADVANCED_PARENTAL_CONTROLS = "HOMECARE_ADVANCED_PARENTAL_CONTROLS";
    public static final String HOMECARE_PRO_SPLIT = "HOMECARE_PRO";
    public static final String HOMESHIELD_PARENTALCONTROL = "HOMESHIELD_PARENTAL_CONTROL";
    public static final String HOMESHIELD_SECURITY = "HOMESHIELD_SECURITY";
    public static final String NORTON = "NORTON_360";
}
