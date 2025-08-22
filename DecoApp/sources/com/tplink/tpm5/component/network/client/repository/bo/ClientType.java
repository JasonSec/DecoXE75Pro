package com.tplink.tpm5.component.network.client.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface ClientType {
    public static final String ENTERTAINMENT = "entertainment";
    public static final String IOT_DEVICE = "iot_device";
    public static final String LAPTOP = "laptop";
    public static final String OTHER = "other";
    public static final String PC = "pc";
    public static final String PHONE = "phone";
    public static final String PRINTER = "printer";
    public static final String TABLET = "tablet";
}
