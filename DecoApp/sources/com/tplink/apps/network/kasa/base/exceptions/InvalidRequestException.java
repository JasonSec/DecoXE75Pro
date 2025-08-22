package com.tplink.apps.network.kasa.base.exceptions;

public class InvalidRequestException extends IOTRuntimeException {
    private static final int ERROR_CODE = -20104;

    public InvalidRequestException(Exception exc) {
        super((Integer) -20104, (Throwable) exc);
    }

    public InvalidRequestException(String str) {
        this(str, (String) null);
    }

    public InvalidRequestException(String str, Exception exc) {
        super((Integer) -20104, str, (Throwable) exc);
    }

    public InvalidRequestException(String str, String str2) {
        super((Integer) -20104, str, str2);
    }
}
