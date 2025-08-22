package com.tplink.apps.feature.smart.management.client.bean.analysis;

import com.google.gson.annotations.SerializedName;
import rd.b;

public class IotManagementAnalysisBean {
    @SerializedName("save_result")
    private String saveResult;

    public IotManagementAnalysisBean(boolean z10) {
        this.saveResult = z10 ? "success" : "failure";
    }

    public String toString() {
        return b.a().z(this);
    }
}
