package com.tplink.tls.codec.noc.bo;

import com.google.gson.annotations.SerializedName;

public class NocBean {
    public static final String METHOD_TLA_NOC_KEX = "noc_kex";
    public static final String METHOD_TLA_NOC_PROOF = "noc_proof";
    @SerializedName("sub_method")
    private String subMethod;

    protected NocBean(String str) {
        this.subMethod = str;
    }

    public String getSubMethod() {
        return this.subMethod;
    }

    public void setSubMethod(String str) {
        this.subMethod = str;
    }
}
