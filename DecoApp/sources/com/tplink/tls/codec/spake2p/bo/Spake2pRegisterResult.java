package com.tplink.tls.codec.spake2p.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.b;

public class Spake2pRegisterResult extends Spake2pBean {
    @SerializedName("cipher_suites")
    private int cipherSuites;
    @SerializedName("dev_random")
    private String devRandom;
    @SerializedName("dev_salt")
    private String devSalt;
    @SerializedName("dev_share")
    private String devShare;
    private String encryption;
    @SerializedName("extra_crypt")
    private Spake2pExtraCryptBean extraCrypt;
    private int iterations = 10000;
    @SerializedName("expired")
    private int sessionExpired;

    public Spake2pRegisterResult() {
        super("pake_register");
    }

    public int getCipherSuites() {
        return this.cipherSuites;
    }

    public String getDevRandom() {
        return this.devRandom;
    }

    public String getDevSalt() {
        return this.devSalt;
    }

    public String getDevShare() {
        return this.devShare;
    }

    public String getEncryption() {
        return this.encryption;
    }

    public Spake2pExtraCryptBean getExtraCrypt() {
        return this.extraCrypt;
    }

    public int getIterations() {
        return this.iterations;
    }

    public int getSessionExpired() {
        return this.sessionExpired;
    }

    public String getSpake2pCredentials(String str, String str2) {
        Spake2pExtraCryptBean spake2pExtraCryptBean = this.extraCrypt;
        if (spake2pExtraCryptBean != null) {
            String buildShadow = spake2pExtraCryptBean.buildShadow(str, str2);
            return buildShadow == null ? str2 : buildShadow;
        } else if (str == null) {
            return str2;
        } else {
            return str + b.K + str2;
        }
    }

    public void setCipherSuites(int i10) {
        this.cipherSuites = i10;
    }

    public void setDevRandom(String str) {
        this.devRandom = str;
    }

    public void setDevSalt(String str) {
        this.devSalt = str;
    }

    public void setDevShare(String str) {
        this.devShare = str;
    }

    public void setEncryption(String str) {
        this.encryption = str;
    }

    public void setExtraCrypt(Spake2pExtraCryptBean spake2pExtraCryptBean) {
        this.extraCrypt = spake2pExtraCryptBean;
    }

    public void setIterations(int i10) {
        this.iterations = i10;
    }

    public void setSessionExpired(int i10) {
        this.sessionExpired = i10;
    }
}
