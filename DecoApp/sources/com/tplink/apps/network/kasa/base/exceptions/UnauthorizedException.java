package com.tplink.apps.network.kasa.base.exceptions;

public class UnauthorizedException extends IOTRuntimeException {
    private static final int ERROR_CODE = -20651;

    public UnauthorizedException(String str) {
        super((Integer) -20651, str);
    }

    public UnauthorizedException(String str, Throwable th2) {
        super((Integer) -20651, str, th2);
    }

    public UnauthorizedException(Throwable th2) {
        super((Integer) -20651, th2);
    }
}
