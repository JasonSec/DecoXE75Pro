package com.tplink.apps.network.kasa.base.exceptions;

public class IOTRuntimeException extends RuntimeException {
    private Long accountId;
    private String description;
    private Integer errorCode;

    public IOTRuntimeException(Integer num, String str) {
        this(num, str, (String) null);
    }

    public IOTRuntimeException(Integer num, String str, String str2) {
        super(str);
        this.errorCode = num;
        this.description = str2;
    }

    public IOTRuntimeException(Integer num, String str, Throwable th2) {
        super(str, th2);
        this.errorCode = num;
    }

    public IOTRuntimeException(Integer num, Throwable th2) {
        super(th2);
        this.errorCode = num;
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public Integer getErrorCode() {
        return this.errorCode;
    }

    public void setAccountId(Long l10) {
        this.accountId = l10;
    }

    public void setErrorCode(Integer num) {
        this.errorCode = num;
    }

    public String toString() {
        return getMessage();
    }
}
