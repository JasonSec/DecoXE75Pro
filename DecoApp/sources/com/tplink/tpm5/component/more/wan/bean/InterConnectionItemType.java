package com.tplink.tpm5.component.more.wan.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface InterConnectionItemType {
    public static final long IPV4 = 1;
    public static final long IPV6 = 2;
}
