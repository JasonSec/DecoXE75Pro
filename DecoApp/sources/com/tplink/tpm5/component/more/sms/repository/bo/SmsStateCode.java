package com.tplink.tpm5.component.more.sms.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface SmsStateCode {
    public static final int SENDING = 4;
    public static final int SEND_FAILED_SAVE_FAILED = 3;
    public static final int SEND_FAILED_SAVE_SUCCESS = 2;
    public static final int SEND_SUCCESS_SAVE_FAILED = 1;
    public static final int SEND_SUCCESS_SAVE_SUCCESS = 0;
}
