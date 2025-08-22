package com.tplink.tpm5.component.more.sms.repository.bo;

import com.google.gson.annotations.SerializedName;

public class SmsSendResult {
    @SerializedName("reason_code")
    private Integer reasonCode;
    @SerializedName("state_code")
    private int stateCode;

    public SmsSendResult() {
    }

    public SmsSendResult(int i10, Integer num) {
        this.stateCode = i10;
        this.reasonCode = num;
    }

    public Integer getReasonCode() {
        return this.reasonCode;
    }

    public int getStateCode() {
        return this.stateCode;
    }

    public void setReasonCode(Integer num) {
        this.reasonCode = num;
    }

    public void setStateCode(int i10) {
        this.stateCode = i10;
    }
}
