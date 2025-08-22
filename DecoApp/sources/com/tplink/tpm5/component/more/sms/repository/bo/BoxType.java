package com.tplink.tpm5.component.more.sms.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface BoxType {
    public static final String IN_BOX = "inbox";
    public static final String OUT_BOX = "outbox";
}
