package com.tplink.tpm5.component.more.wireless.repository.bo.result;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface Band240StatusType {
    public static final String SELECTABLE = "selectable";
    public static final String UNSELECTABLE = "unselectable";
}
