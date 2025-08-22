package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class QsWifiStatusResult {
    public static final int ERROR_CODE_CREATE_FAILED = 1;
    public static final int ERROR_CODE_SUCCESS = 0;
    @SerializedName("error_code")
    private int errorCode;
    @SerializedName("error_msg")
    private String errorMsg;
    private boolean state;
    @SerializedName("max_waiting_time")
    private int waitingTime;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public int getWaitingTime() {
        return this.waitingTime;
    }

    public boolean isState() {
        return this.state;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setState(boolean z10) {
        this.state = z10;
    }

    public void setWaitingTime(int i10) {
        this.waitingTime = i10;
    }
}
