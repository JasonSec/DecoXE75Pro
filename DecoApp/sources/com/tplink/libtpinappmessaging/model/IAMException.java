package com.tplink.libtpinappmessaging.model;

public class IAMException extends Exception {
    private int errorCode;

    public IAMException(int i10, String str) {
        super(str);
        this.errorCode = i10;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }
}
