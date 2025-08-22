package com.tplink.apps.network.kasa.base.exceptions;

import na.c;

public class GeneralException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99000;

    public GeneralException(String str) {
        super((Integer) -99000, str);
    }

    public GeneralException(String str, String str2) {
        super((Integer) -99000, str, str2);
    }

    public GeneralException(String str, Throwable th2) {
        super(Integer.valueOf(c.d(th2, -99000)), str, th2);
    }

    public GeneralException(Throwable th2) {
        super(Integer.valueOf(c.d(th2, -99000)), th2);
    }
}
