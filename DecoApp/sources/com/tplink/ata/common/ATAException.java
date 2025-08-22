package com.tplink.ata.common;

public class ATAException extends Exception {
    private int errorCode;

    public ATAException(int i10) {
        this.errorCode = i10;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }
}
