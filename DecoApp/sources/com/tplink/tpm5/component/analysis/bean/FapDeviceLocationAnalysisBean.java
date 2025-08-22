package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;

public class FapDeviceLocationAnalysisBean {
    @SerializedName("fap_device")
    private LocationAnalysisBean fapDeviceLocationBean;

    public FapDeviceLocationAnalysisBean(LocationAnalysisBean locationAnalysisBean) {
        this.fapDeviceLocationBean = locationAnalysisBean;
    }

    public LocationAnalysisBean getFapDeviceLocationBean() {
        return this.fapDeviceLocationBean;
    }

    public void setFapDeviceLocationBean(LocationAnalysisBean locationAnalysisBean) {
        this.fapDeviceLocationBean = locationAnalysisBean;
    }
}
