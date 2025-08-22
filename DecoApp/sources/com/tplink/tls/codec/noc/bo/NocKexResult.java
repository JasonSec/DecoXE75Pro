package com.tplink.tls.codec.noc.bo;

import com.google.gson.annotations.SerializedName;

public class NocKexResult extends NocBean {
    @SerializedName("dev_pk")
    private String devPublicKey;
    private String encryption;
    @SerializedName("expired")
    private int sessionExpired;

    public NocKexResult() {
        super("noc_kex");
    }

    public String getDevPublicKey() {
        return this.devPublicKey;
    }

    public String getEncryption() {
        return this.encryption;
    }

    public int getSessionExpired() {
        return this.sessionExpired;
    }

    public void setDevPublicKey(String str) {
        this.devPublicKey = str;
    }

    public void setEncryption(String str) {
        this.encryption = str;
    }

    public void setSessionExpired(int i10) {
        this.sessionExpired = i10;
    }
}
