package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface RequiredType {
    public static final String MUST = "must";
    public static final String NONE = "none";
    public static final String OPTIONAL = "optional";
}
