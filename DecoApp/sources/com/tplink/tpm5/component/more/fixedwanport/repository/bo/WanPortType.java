package com.tplink.tpm5.component.more.fixedwanport.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface WanPortType {
    public static final String AUTO = "auto";
    public static final String FIXED = "fixed";
}
