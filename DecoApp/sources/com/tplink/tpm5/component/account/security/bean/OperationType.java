package com.tplink.tpm5.component.account.security.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface OperationType {
    public static final String CHANGE_EMAIL = "change_email";
    public static final String SET_NEW_EMAIL = "set_new_email";
    public static final String TURN_OFF_2FA = "turn_off_2fa";
    public static final String TURN_ON_2FA = "turn_on_2fa";
}
