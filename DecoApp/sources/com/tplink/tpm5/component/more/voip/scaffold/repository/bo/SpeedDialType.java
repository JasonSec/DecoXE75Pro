package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface SpeedDialType {
    public static final String MOBILE = "mobile";
    public static final String PRIVATE = "private";
    public static final String PUBLIC = "public";
}
