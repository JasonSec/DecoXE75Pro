package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;

public class DeviceLocationAnalysisBean {
    @SerializedName("device")
    private LocationAnalysisBean locationAnalysisBean;

    public DeviceLocationAnalysisBean(LocationAnalysisBean locationAnalysisBean2) {
        this.locationAnalysisBean = locationAnalysisBean2;
    }

    public LocationAnalysisBean getLocationAnalysisBean() {
        return this.locationAnalysisBean;
    }

    public void setLocationAnalysisBean(LocationAnalysisBean locationAnalysisBean2) {
        this.locationAnalysisBean = locationAnalysisBean2;
    }
}
