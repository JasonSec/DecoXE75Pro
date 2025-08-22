package com.tplink.apps.feature.parentalcontrols.athome.bean.analysis;

import androidx.annotation.NonNull;
import rd.b;

public class ParentalControlBlockAnalysisBean {
    private Boolean internetBlocked;
    private String saveResult;
    private String version;

    public ParentalControlBlockAnalysisBean() {
    }

    public ParentalControlBlockAnalysisBean(String str, Boolean bool, boolean z10) {
        transVersion(str);
        this.internetBlocked = bool;
        this.saveResult = z10 ? "success" : "failure";
    }

    private void transVersion(String str) {
        String str2;
        String str3 = "homecare_advanced";
        if (!str3.equals(str)) {
            str3 = "rise";
            if (!str3.equals(str)) {
                if ("nzvdf".equals(str)) {
                    str2 = "vnz";
                } else {
                    str3 = "tpg";
                    if (!str3.equals(str)) {
                        str2 = "homeshield";
                    }
                }
                this.version = str2;
                return;
            }
        }
        this.version = str3;
    }

    public Boolean getInternetBlocked() {
        return this.internetBlocked;
    }

    public String getSaveResult() {
        return this.saveResult;
    }

    public String getVersion() {
        return this.version;
    }

    public void setInternetBlocked(Boolean bool) {
        this.internetBlocked = bool;
    }

    public void setSaveResult(String str) {
        this.saveResult = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
