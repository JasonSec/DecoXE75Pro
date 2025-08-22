package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import rd.b;

public class FingAuthorizeAnalysisBean {
    @SerializedName("fing_status")
    private String fingStatus;
    @SerializedName("is_accept")
    private Boolean isAccept;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FingStatus {
        public static final String OFF = "off";
        public static final String ON = "on";
    }

    public FingAuthorizeAnalysisBean() {
    }

    public FingAuthorizeAnalysisBean(String str) {
        this.fingStatus = str;
    }

    public FingAuthorizeAnalysisBean(boolean z10) {
        this.isAccept = Boolean.valueOf(z10);
    }

    public Boolean getAccept() {
        return this.isAccept;
    }

    public String getFingStatus() {
        return this.fingStatus;
    }

    public void setAccept(Boolean bool) {
        this.isAccept = bool;
    }

    public void setFingStatus(String str) {
        this.fingStatus = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
