package com.tplink.nbu.define.traffic;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface TrafficUsageDataType {
    public static final String APP = "app";
    public static final String CATEGORY = "category";
}
