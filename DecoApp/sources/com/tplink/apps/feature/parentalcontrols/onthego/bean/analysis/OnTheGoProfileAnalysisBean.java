package com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class OnTheGoProfileAnalysisBean {
    @SerializedName("model_name")
    private String modelName;
    @SerializedName("profile_name")
    private String profileName;
    @SerializedName("system_version")
    private String systemVersion;

    public OnTheGoProfileAnalysisBean(String str, String str2) {
        this.modelName = str;
        this.systemVersion = str2;
    }

    public OnTheGoProfileAnalysisBean(String str, String str2, String str3) {
        this.profileName = str;
        this.modelName = str2;
        this.systemVersion = str3;
    }

    public String getModelName() {
        return this.modelName;
    }

    public String getProfileName() {
        return this.profileName;
    }

    public String getSystemVersion() {
        return this.systemVersion;
    }

    public void setModelName(String str) {
        this.modelName = str;
    }

    public void setProfileName(String str) {
        this.profileName = str;
    }

    public void setSystemVersion(String str) {
        this.systemVersion = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
