package com.tplink.nbu.define.traffic;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface TrafficUsagePeriodType {
    public static final String DAILY = "daily";
    public static final String WEEKLY = "weekly";
}
