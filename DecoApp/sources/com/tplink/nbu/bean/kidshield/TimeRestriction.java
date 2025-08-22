package com.tplink.nbu.bean.kidshield;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface TimeRestriction {
    public static final String BED_TIME = "BedTime";
    public static final String OFF_TIME = "OffTime";
    public static final String TIME_LIMIT = "TimeLimit";
}
