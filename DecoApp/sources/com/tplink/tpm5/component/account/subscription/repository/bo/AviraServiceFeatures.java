package com.tplink.tpm5.component.account.subscription.repository.bo;

import com.google.gson.annotations.SerializedName;

public class AviraServiceFeatures {
    @SerializedName("auc_secure")
    private String aucSecure;
    @SerializedName("lib_auc")
    private String libAuc;
    @SerializedName("safe_things")
    private String safeThings;

    public AviraServiceFeatures() {
    }

    public AviraServiceFeatures(String str, String str2, String str3) {
        this.libAuc = str;
        this.safeThings = str2;
        this.aucSecure = str3;
    }

    public String getAucSecure() {
        return this.aucSecure;
    }

    public String getLibAuc() {
        return this.libAuc;
    }

    public String getSafeThings() {
        return this.safeThings;
    }

    public void setAucSecure(String str) {
        this.aucSecure = str;
    }

    public void setLibAuc(String str) {
        this.libAuc = str;
    }

    public void setSafeThings(String str) {
        this.safeThings = str;
    }
}
