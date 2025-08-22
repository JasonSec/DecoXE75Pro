package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class ProfileSelectAnalysisBean {
    @SerializedName("network_type")
    private String interfaceType;
    private Boolean online;
    @SerializedName("profile_name")
    private String profileName;
    private SaveResultType saveResult;

    public ProfileSelectAnalysisBean() {
    }

    public ProfileSelectAnalysisBean(String str, String str2, Boolean bool, SaveResultType saveResultType) {
        this.profileName = str;
        this.interfaceType = str2;
        this.online = bool;
        this.saveResult = saveResultType;
    }

    public String getInterfaceType() {
        return this.interfaceType;
    }

    public Boolean getOnline() {
        return this.online;
    }

    public String getProfileName() {
        return this.profileName;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public void setInterfaceType(String str) {
        this.interfaceType = str;
    }

    public void setOnline(Boolean bool) {
        this.online = bool;
    }

    public void setProfileName(String str) {
        this.profileName = str;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
