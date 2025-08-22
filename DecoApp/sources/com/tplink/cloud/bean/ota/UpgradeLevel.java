package com.tplink.cloud.bean.ota;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface UpgradeLevel {
    public static final String EXTREME_IMPORTANT = "EXTREME_IMPORTANT";
    public static final String IMPORTANT = "IMPORTANT";
    public static final String NORMAL = "NORMAL";
    public static final String PROBLEM_IMPORTANT = "PROBLEM_IMPORTANT";
}
