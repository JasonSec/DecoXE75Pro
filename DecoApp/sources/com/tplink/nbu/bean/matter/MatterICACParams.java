package com.tplink.nbu.bean.matter;

import com.google.gson.annotations.SerializedName;

public class MatterICACParams {
    private String appType;
    @SerializedName("pubkey")
    private String pubKey;
    private String terminalUUID;
    private String token;

    public MatterICACParams() {
    }

    public MatterICACParams(String str, String str2, String str3, String str4) {
        this.token = str;
        this.appType = str2;
        this.terminalUUID = str3;
        this.pubKey = str4;
    }

    public String getAppType() {
        return this.appType;
    }

    public String getPubKey() {
        return this.pubKey;
    }

    public String getTerminalUUID() {
        return this.terminalUUID;
    }

    public String getToken() {
        return this.token;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setPubKey(String str) {
        this.pubKey = str;
    }

    public void setTerminalUUID(String str) {
        this.terminalUUID = str;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
