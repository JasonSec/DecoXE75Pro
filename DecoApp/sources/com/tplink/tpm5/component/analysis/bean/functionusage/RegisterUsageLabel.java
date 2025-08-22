package com.tplink.tpm5.component.analysis.bean.functionusage;

import com.google.gson.annotations.SerializedName;

public class RegisterUsageLabel {
    private String modifiedRegion;
    private String originalRegion;
    @SerializedName("register_result")
    private String registerResult;
    private String userId;

    public RegisterUsageLabel() {
    }

    public RegisterUsageLabel(String str) {
        this.userId = str;
    }

    public RegisterUsageLabel(String str, String str2) {
        this.userId = str;
        this.registerResult = str2;
    }

    public RegisterUsageLabel(String str, String str2, String str3) {
        this.userId = str;
        this.originalRegion = str2;
        this.modifiedRegion = str3;
    }

    public String getModifiedRegion() {
        return this.modifiedRegion;
    }

    public String getOriginalRegion() {
        return this.originalRegion;
    }

    public String getRegisterResult() {
        return this.registerResult;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setModifiedRegion(String str) {
        this.modifiedRegion = str;
    }

    public void setOriginalRegion(String str) {
        this.originalRegion = str;
    }

    public void setRegisterResult(String str) {
        this.registerResult = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }
}
