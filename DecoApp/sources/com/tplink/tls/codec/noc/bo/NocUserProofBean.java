package com.tplink.tls.codec.noc.bo;

import com.google.gson.annotations.SerializedName;

public class NocUserProofBean {
    private String proof;
    @SerializedName("user_icac")
    private String userIcac;
    @SerializedName("user_noc")
    private String userNoc;

    public NocUserProofBean() {
    }

    public NocUserProofBean(String str, String str2, String str3) {
        this.userNoc = str;
        this.userIcac = str2;
        this.proof = str3;
    }

    public String getProof() {
        return this.proof;
    }

    public String getUserIcac() {
        return this.userIcac;
    }

    public String getUserNoc() {
        return this.userNoc;
    }

    public void setProof(String str) {
        this.proof = str;
    }

    public void setUserIcac(String str) {
        this.userIcac = str;
    }

    public void setUserNoc(String str) {
        this.userNoc = str;
    }
}
