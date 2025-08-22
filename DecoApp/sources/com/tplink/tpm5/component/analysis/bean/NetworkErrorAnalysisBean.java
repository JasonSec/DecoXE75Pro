package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;

public class NetworkErrorAnalysisBean {
    @SerializedName("error_type")
    private String errorType;

    public NetworkErrorAnalysisBean(String str) {
        this.errorType = str;
    }

    public String getErrorType() {
        return this.errorType;
    }

    public void setErrorType(String str) {
        this.errorType = str;
    }
}
