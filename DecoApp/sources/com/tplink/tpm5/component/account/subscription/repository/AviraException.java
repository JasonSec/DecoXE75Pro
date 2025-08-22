package com.tplink.tpm5.component.account.subscription.repository;

public class AviraException extends RuntimeException {
    private final int code;
    private final String details;

    public AviraException(int i10, String str) {
        super(str);
        this.code = i10;
        this.details = str;
    }

    public int getCode() {
        return this.code;
    }

    public String getDetails() {
        return this.details;
    }
}
