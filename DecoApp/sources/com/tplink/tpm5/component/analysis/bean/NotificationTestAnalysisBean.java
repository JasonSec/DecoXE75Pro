package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class NotificationTestAnalysisBean {
    public static final String PLAN_A = "A";
    public static final String PLAN_B = "B";
    private boolean enable;
    private String plan;

    public NotificationTestAnalysisBean(String str, boolean z10) {
        this.plan = str;
        this.enable = z10;
    }

    public String getPlan() {
        return this.plan;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setPlan(String str) {
        this.plan = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
