package com.tplink.tpm5.component.more.doh.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DnsMode {
    public static final String DEFAULT = "default";
    public static final String SECURE = "secure";
}
