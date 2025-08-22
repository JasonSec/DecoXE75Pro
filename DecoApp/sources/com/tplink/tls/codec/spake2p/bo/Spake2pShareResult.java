package com.tplink.tls.codec.spake2p.bo;

import com.google.gson.annotations.SerializedName;

public class Spake2pShareResult extends Spake2pBean {
    @SerializedName("dac_ca")
    private String dacCa;
    @SerializedName("dac_ica")
    private String dacIca;
    @SerializedName("dac_proof")
    private String dacProof;
    @SerializedName("dev_confirm")
    private String devConfirm;
    @SerializedName("expired")
    private int sessionExpired;
    @SerializedName("stok")
    private String sessionId;
    @SerializedName("start_seq")
    private Integer startSeq;

    public Spake2pShareResult() {
        super("pake_share");
    }

    public String getDacCa() {
        return this.dacCa;
    }

    public String getDacIca() {
        return this.dacIca;
    }

    public String getDacProof() {
        return this.dacProof;
    }

    public String getDevConfirm() {
        return this.devConfirm;
    }

    public int getSessionExpired() {
        return this.sessionExpired;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public Integer getStartSeq() {
        return this.startSeq;
    }

    public void setDacCa(String str) {
        this.dacCa = str;
    }

    public void setDacIca(String str) {
        this.dacIca = str;
    }

    public void setDacProof(String str) {
        this.dacProof = str;
    }

    public void setDevConfirm(String str) {
        this.devConfirm = str;
    }

    public void setSessionExpired(int i10) {
        this.sessionExpired = i10;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setStartSeq(Integer num) {
        this.startSeq = num;
    }
}
