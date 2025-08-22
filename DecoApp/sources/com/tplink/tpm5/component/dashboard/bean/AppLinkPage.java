package com.tplink.tpm5.component.dashboard.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AppLinkPage {
    public static final String HOMESHIELD_CENTER = "homeshieldCenter";
    public static final String HOMESHIELD_PARENTAL_CONTROLS = "homeshieldParentalControls";
    public static final String HOMESHIELD_SECURITY = "homeshieldSecurity";
}
