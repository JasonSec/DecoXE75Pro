package com.tplink.tls.codec.tslp.bo;

public class TslpAuthErrorInfo {
    private int failedAttempts;
    private int lockedMinute;
    private int remainAttempts;

    public int getFailedAttempts() {
        return this.failedAttempts;
    }

    public int getLockedMinute() {
        return this.lockedMinute;
    }

    public int getRemainAttempts() {
        return this.remainAttempts;
    }

    public void setFailedAttempts(int i10) {
        this.failedAttempts = i10;
    }

    public void setLockedMinute(int i10) {
        this.lockedMinute = i10;
    }

    public void setRemainAttempts(int i10) {
        this.remainAttempts = i10;
    }
}
