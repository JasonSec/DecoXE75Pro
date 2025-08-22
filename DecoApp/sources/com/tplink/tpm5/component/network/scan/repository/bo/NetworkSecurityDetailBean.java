package com.tplink.tpm5.component.network.scan.repository.bo;

import com.google.gson.annotations.SerializedName;

public class NetworkSecurityDetailBean {
    @SerializedName("state")
    private String securityState;
    @SerializedName("type")
    private String securityType;

    public String getSecurityState() {
        return this.securityState;
    }

    public String getSecurityType() {
        return this.securityType;
    }

    public void setSecurityState(String str) {
        this.securityState = str;
    }

    public void setSecurityType(String str) {
        this.securityType = str;
    }
}
