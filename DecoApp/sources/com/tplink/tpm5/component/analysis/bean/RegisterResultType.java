package com.tplink.tpm5.component.analysis.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface RegisterResultType {
    public static final String ACCOUNT_EXIST = "accountExist";
    public static final String ACCOUNT_INACTIVATE = "accountInactivate";
    public static final String ADDRESS_INVALID = "addressInvalid";
    public static final String PASSWORD_INVALID = "passwordInvalid";
    public static final String UNKNOWN = "unknown";
    public static final String USER_ACTIVATED = "userActivated";
}
