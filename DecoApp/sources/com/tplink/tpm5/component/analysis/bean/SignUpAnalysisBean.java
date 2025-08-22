package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class SignUpAnalysisBean {
    @SerializedName("password_strength")
    private String passwordStrength;
    @SerializedName("privacy_policy")
    private Boolean privacyPolicy;
    private Boolean subscribe;

    public SignUpAnalysisBean(Boolean bool) {
        this.subscribe = bool;
    }

    public SignUpAnalysisBean(Boolean bool, Boolean bool2) {
        this.privacyPolicy = bool;
        this.subscribe = bool2;
    }

    public SignUpAnalysisBean(Boolean bool, String str) {
        this.subscribe = bool;
        this.passwordStrength = str;
    }

    public SignUpAnalysisBean(String str) {
        this.passwordStrength = str;
    }

    public String getPasswordStrength() {
        return this.passwordStrength;
    }

    public Boolean getSubscribe() {
        return this.subscribe;
    }

    public Boolean isPrivacyPolicy() {
        return this.privacyPolicy;
    }

    public void setPasswordStrength(String str) {
        this.passwordStrength = str;
    }

    public void setPrivacyPolicy(Boolean bool) {
        this.privacyPolicy = bool;
    }

    public void setSubscribe(Boolean bool) {
        this.subscribe = bool;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
