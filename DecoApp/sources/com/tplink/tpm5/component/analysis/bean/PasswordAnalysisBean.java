package com.tplink.tpm5.component.analysis.bean;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class PasswordAnalysisBean {
    private Boolean password;
    @SerializedName("password_strength")
    private String passwordStrength;

    public PasswordAnalysisBean() {
    }

    public PasswordAnalysisBean(String str) {
        this.password = Boolean.valueOf(!TextUtils.isEmpty(str));
    }

    public String getPasswordStrength() {
        return this.passwordStrength;
    }

    public boolean isPassword() {
        return this.password.booleanValue();
    }

    public void setPassword(boolean z10) {
        this.password = Boolean.valueOf(z10);
    }

    public void setPasswordStrength(String str) {
        this.passwordStrength = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
