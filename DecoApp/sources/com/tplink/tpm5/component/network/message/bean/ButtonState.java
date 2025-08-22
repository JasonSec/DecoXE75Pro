package com.tplink.tpm5.component.network.message.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ButtonState {
    public static final int APPROVE = 1;
    public static final int FAIL = 3;
    public static final int LOADING = 0;
    public static final int REJECT = 2;
}
