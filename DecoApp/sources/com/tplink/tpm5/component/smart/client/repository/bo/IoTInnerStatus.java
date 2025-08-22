package com.tplink.tpm5.component.smart.client.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface IoTInnerStatus {
    public static final String NEED_PWD_TO_CONTROL = "need_pwd_to_control";
    public static final String NEED_UPDATE_IOT_FIRMWARE = "need_update_iot_firmware";
}
