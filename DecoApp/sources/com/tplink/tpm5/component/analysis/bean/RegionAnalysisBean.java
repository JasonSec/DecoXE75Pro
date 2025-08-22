package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class RegionAnalysisBean {
    String region;

    public RegionAnalysisBean(String str) {
        this.region = str;
    }

    public String getRegion() {
        return this.region;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
