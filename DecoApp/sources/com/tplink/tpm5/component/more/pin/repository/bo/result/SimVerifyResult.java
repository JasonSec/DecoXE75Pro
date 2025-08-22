package com.tplink.tpm5.component.more.pin.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class SimVerifyResult {
    @SerializedName("remaining_unlock_trial")
    private int remainingUnlockTrial;

    public int getRemainingUnlockTrial() {
        return this.remainingUnlockTrial;
    }

    public void setRemainingUnlockTrial(int i10) {
        this.remainingUnlockTrial = i10;
    }
}
