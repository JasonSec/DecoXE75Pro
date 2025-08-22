package com.tplink.tls.codec.noc.bo;

import com.google.gson.annotations.SerializedName;

public class NocProofParams extends NocBean {
    private String tag;
    @SerializedName("user_proof_encrypt")
    private String userProof;

    public NocProofParams() {
        super("noc_proof");
    }

    public NocProofParams(String str, String str2) {
        super("noc_proof");
        this.userProof = str;
        this.tag = str2;
    }

    public String getTag() {
        return this.tag;
    }

    public String getUserProof() {
        return this.userProof;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setUserProof(String str) {
        this.userProof = str;
    }
}
