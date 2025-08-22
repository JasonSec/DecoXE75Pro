package com.tplink.tpm5.component.quicksetup.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface V6PlusCarrier {
    public static final int CARRIER_BIGLOBAL = 2;
    public static final int CARRIER_JPNE = 1;
    public static final int CARRIER_OTHER = 3;
}
