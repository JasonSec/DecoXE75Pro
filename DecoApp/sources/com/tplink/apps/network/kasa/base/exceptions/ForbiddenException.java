package com.tplink.apps.network.kasa.base.exceptions;

public class ForbiddenException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99106;

    public ForbiddenException(String str) {
        super((Integer) -99106, str);
    }

    public ForbiddenException(String str, Throwable th2) {
        super((Integer) -99106, str, th2);
    }

    public ForbiddenException(Throwable th2) {
        super((Integer) -99106, th2);
    }
}
