package com.tplink.tpm5.component.more.pair.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus;

public class PairResult {
    @SerializedName("pair_status")
    private EnumPairStatus pairStatus = EnumPairStatus.IDLE;
    @SerializedName("remaining_time")
    private int remainingTime;
    private int timeout = 120;

    public EnumPairStatus getPairStatus() {
        return this.pairStatus;
    }

    public int getRemainingTime() {
        return this.remainingTime;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void setPairStatus(EnumPairStatus enumPairStatus) {
        this.pairStatus = enumPairStatus;
    }

    public void setRemainingTime(int i10) {
        this.remainingTime = i10;
    }

    public void setTimeout(int i10) {
        this.timeout = i10;
    }
}
