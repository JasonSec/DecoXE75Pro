package com.tplink.tpm5.component.more.avs.repository.bo;

import com.google.gson.annotations.SerializedName;

public class ProductAuthBean {
    private String account;
    @SerializedName("client_id")
    private String clientId;
    private String code;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("redirect_uri")
    private String redirectUri;

    public ProductAuthBean() {
    }

    public ProductAuthBean(String str, String str2, String str3, String str4, String str5) {
        this.deviceId = str;
        this.code = str2;
        this.clientId = str3;
        this.redirectUri = str4;
        this.account = str5;
    }

    public String getAccount() {
        return this.account;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getCode() {
        return this.code;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getRedirectUri() {
        return this.redirectUri;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setRedirectUri(String str) {
        this.redirectUri = str;
    }
}
