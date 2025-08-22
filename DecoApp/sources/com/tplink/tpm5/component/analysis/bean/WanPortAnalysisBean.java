package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import rd.b;

public class WanPortAnalysisBean {
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("fixed_wan_port_enable")
    private Boolean fixWanPortEnable;

    public WanPortAnalysisBean(Boolean bool, String str) {
        this.fixWanPortEnable = bool;
        this.deviceModel = str;
    }

    public WanPortAnalysisBean(String str) {
        this.deviceModel = str;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public Boolean getFixWanPortEnable() {
        return this.fixWanPortEnable;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setFixWanPortEnable(Boolean bool) {
        this.fixWanPortEnable = bool;
    }

    public String toString() {
        return b.a().z(this);
    }
}
