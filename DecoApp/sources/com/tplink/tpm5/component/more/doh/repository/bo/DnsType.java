package com.tplink.tpm5.component.more.doh.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface DnsType {
    public static final String DOH = "doh";
    public static final String DOT = "dot";
}
