package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class QsReplaceFapResult {
    @SerializedName("waiting_time")
    private int waitingTime;

    public int getWaitingTime() {
        return this.waitingTime;
    }

    public void setWaitingTime(int i10) {
        this.waitingTime = i10;
    }
}
