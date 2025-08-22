package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class TrafficUsageClientAnalysisBean {
    private String status;

    public TrafficUsageClientAnalysisBean() {
    }

    public TrafficUsageClientAnalysisBean(boolean z10) {
        this.status = z10 ? "online" : "offline";
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
