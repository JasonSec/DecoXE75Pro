package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface CallNumberType {
    public static final String INTERNATIONAL = "international";
    public static final String LANDLINE = "landline";
    public static final String LONG_DISTANCE = "long_distance";
    public static final String MOBILE = "mobile";
    public static final String OTHERS = "others";
}
