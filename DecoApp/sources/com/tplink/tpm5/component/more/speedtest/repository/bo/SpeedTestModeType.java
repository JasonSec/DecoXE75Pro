package com.tplink.tpm5.component.more.speedtest.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface SpeedTestModeType {
    public static final String MULTIPLE = "multiple";
    public static final String SINGLE = "single";
}
