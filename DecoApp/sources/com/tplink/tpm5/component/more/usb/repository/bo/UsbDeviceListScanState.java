package com.tplink.tpm5.component.more.usb.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface UsbDeviceListScanState {
    public static final String IDLE = "idle";
    public static final String SCANNING = "scanning";
}
