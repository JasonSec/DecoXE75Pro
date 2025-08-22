package com.tplink.tpm5.component.network.scan.repository.bo;

import com.google.gson.annotations.SerializedName;

public class NetworkQualityDetailBean {
    @SerializedName("state")
    private String qualityState;
    @SerializedName("type")
    private String qualityType;

    public String getQualityState() {
        return this.qualityState;
    }

    public String getQualityType() {
        return this.qualityType;
    }

    public void setQualityState(String str) {
        this.qualityState = str;
    }

    public void setQualityType(String str) {
        this.qualityType = str;
    }
}
