package com.tplink.nbu.bean.billing;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ProductGroup {
    public static final String HOMECARE_ADVANCED_PARENTAL_CONTROLS = "homecareadvancedparentalcontrols";
    public static final String HOMECARE_PRO = "homecarepro";
    public static final String HOMESHIELD_PARENTAL_CONTROL = "homeshieldparentalcontrol";
    public static final String HOMESHIELD_SECURITY = "homeshieldsecurity";
    public static final String NORTON = "norton360";
}
