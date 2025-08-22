package com.tplink.tpm5.component.more.cpe.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface VoiceStatus {
    public static final String LTE = "lte";
    public static final String NONE = "none";
    public static final String NR = "nr";
}
