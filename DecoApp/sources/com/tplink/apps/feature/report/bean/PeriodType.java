package com.tplink.apps.feature.report.bean;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;

@Retention(AnnotationRetention.SOURCE)
public @interface PeriodType {
    public static final String MONTH = "monthly";
    public static final String WEEK = "weekly";
}
