package com.tplink.tpm5.component.account.subscription.repository.bo;

import com.google.gson.annotations.SerializedName;

public class AviraServiceStateParams {
    @SerializedName("service_state")
    private boolean expectedServiceState;

    public AviraServiceStateParams() {
    }

    public AviraServiceStateParams(boolean z10) {
        this.expectedServiceState = z10;
    }

    public boolean isExpectedServiceState() {
        return this.expectedServiceState;
    }

    public void setExpectedServiceState(boolean z10) {
        this.expectedServiceState = z10;
    }
}
