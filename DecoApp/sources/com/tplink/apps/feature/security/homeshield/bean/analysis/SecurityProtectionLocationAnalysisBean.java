package com.tplink.apps.feature.security.homeshield.bean.analysis;

import androidx.annotation.NonNull;
import rd.b;

public class SecurityProtectionLocationAnalysisBean {
    private String location;

    public SecurityProtectionLocationAnalysisBean() {
    }

    public SecurityProtectionLocationAnalysisBean(String str) {
        this.location = str;
    }

    public String getLocation() {
        return this.location;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
