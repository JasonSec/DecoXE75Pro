package com.tplink.apps.network.kasa.base.exceptions;

public class UnknownDeviceException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99004;

    public UnknownDeviceException(Exception exc) {
        super((Integer) -99004, (Throwable) exc);
    }

    public UnknownDeviceException(String str) {
        super((Integer) -99004, str);
    }

    public UnknownDeviceException(String str, Exception exc) {
        super((Integer) -99004, str, (Throwable) exc);
    }
}
