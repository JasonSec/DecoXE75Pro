package com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class OnTheGoInsightAnalysisBean {
    @SerializedName("period_mode")
    private String periodMode;

    public OnTheGoInsightAnalysisBean(String str) {
        this.periodMode = str;
    }

    public String getPeriodMode() {
        return this.periodMode;
    }

    public void setPeriodMode(String str) {
        this.periodMode = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
