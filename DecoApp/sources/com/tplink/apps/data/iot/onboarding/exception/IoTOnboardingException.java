package com.tplink.apps.data.iot.onboarding.exception;

public class IoTOnboardingException extends RuntimeException {
    private String detail;
    private int errCode;

    public IoTOnboardingException() {
        this.errCode = -1;
        this.detail = null;
    }

    public IoTOnboardingException(int i10) {
        this(i10, (String) null);
    }

    public IoTOnboardingException(int i10, String str) {
        this(i10, str, (String) null);
    }

    public IoTOnboardingException(int i10, String str, String str2) {
        this(i10, str, str2, (Throwable) null);
    }

    public IoTOnboardingException(int i10, String str, String str2, Throwable th2) {
        super(str, th2);
        this.errCode = i10;
        this.detail = str2;
    }

    public String getDetail() {
        return this.detail;
    }

    public int getErrCode() {
        return this.errCode;
    }
}
