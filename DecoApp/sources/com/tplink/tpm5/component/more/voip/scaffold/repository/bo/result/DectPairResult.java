package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class DectPairResult {
    @SerializedName("remaining_time")
    private int remainingTime;
    private String state;
    @SerializedName("total_detect_time")
    private int totalDetectTime;

    public int getRemainingTime() {
        return this.remainingTime;
    }

    public String getState() {
        return this.state;
    }

    public int getTotalDetectTime() {
        return this.totalDetectTime;
    }

    public void setRemainingTime(int i10) {
        this.remainingTime = i10;
    }

    public void setState(String str) {
        this.state = str;
    }

    public void setTotalDetectTime(int i10) {
        this.totalDetectTime = i10;
    }
}
