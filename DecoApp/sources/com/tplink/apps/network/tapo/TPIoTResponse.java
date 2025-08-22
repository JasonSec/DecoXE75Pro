package com.tplink.apps.network.tapo;

import com.google.gson.annotations.SerializedName;

public class TPIoTResponse {
    @SerializedName("error_code")
    private int errorCode;
    @SerializedName("error_msg")
    private String errorMsg;
    private long responseTimeMils;
    private String result;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public long getResponseTimeMils() {
        return this.responseTimeMils;
    }

    public String getResult() {
        return this.result;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setResponseTimeMils(long j10) {
        this.responseTimeMils = j10;
    }

    public void setResult(String str) {
        this.result = str;
    }
}
