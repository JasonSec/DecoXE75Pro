package com.tplink.tls.codec.spake2p.bo;

import com.google.gson.annotations.SerializedName;

public class Spake2pShareParams extends Spake2pBean {
    @SerializedName("dac_nonce")
    private String dacNonce;
    @SerializedName("user_confirm")
    private String userConfirm;
    @SerializedName("user_share")
    private String userShare;

    public Spake2pShareParams() {
        super("pake_share");
    }

    public Spake2pShareParams(String str, String str2) {
        super("pake_share");
        this.userShare = str;
        this.userConfirm = str2;
    }

    public String getDacNonce() {
        return this.dacNonce;
    }

    public String getUserConfirm() {
        return this.userConfirm;
    }

    public String getUserShare() {
        return this.userShare;
    }

    public void setDacNonce(String str) {
        this.dacNonce = str;
    }

    public void setUserConfirm(String str) {
        this.userConfirm = str;
    }

    public void setUserShare(String str) {
        this.userShare = str;
    }
}
