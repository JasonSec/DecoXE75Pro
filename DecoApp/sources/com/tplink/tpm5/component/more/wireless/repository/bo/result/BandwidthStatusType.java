package com.tplink.tpm5.component.more.wireless.repository.bo.result;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface BandwidthStatusType {
    public static final String FAIL = "fail";
    public static final String SUCCESS = "success";
    public static final String SWITCHING = "switching";
}
