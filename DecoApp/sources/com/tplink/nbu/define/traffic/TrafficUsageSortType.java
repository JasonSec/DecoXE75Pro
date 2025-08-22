package com.tplink.nbu.define.traffic;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface TrafficUsageSortType {
    public static final String DOWNLOAD = "download";
    public static final String TOTAL = "total";
    public static final String UPLOAD = "upload";
}
