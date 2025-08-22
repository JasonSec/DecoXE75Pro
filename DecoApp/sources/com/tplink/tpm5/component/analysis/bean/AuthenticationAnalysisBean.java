package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import rd.b;

public class AuthenticationAnalysisBean {
    @SerializedName("type")
    private String authenticationType = "Fingerprint";

    public String getAuthenticationType() {
        return this.authenticationType;
    }

    public void setAuthenticationType(String str) {
        this.authenticationType = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
