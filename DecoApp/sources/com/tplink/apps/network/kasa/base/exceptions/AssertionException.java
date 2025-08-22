package com.tplink.apps.network.kasa.base.exceptions;

public class AssertionException extends IOTRuntimeException {
    private static final int ERROR_CODE = -99019;

    public AssertionException(String str) {
        super((Integer) -99019, str);
    }
}
