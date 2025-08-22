package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;

public class OnBoardingErrorAnalysisBean {
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("hardware_ver")
    private String hardwareVer;
    private String screenName;

    public OnBoardingErrorAnalysisBean(String str) {
        this.screenName = str;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getHardwareVer() {
        return this.hardwareVer;
    }

    public String getScreenName() {
        return this.screenName;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setHardwareVer(String str) {
        this.hardwareVer = str;
    }

    public void setScreenName(String str) {
        this.screenName = str;
    }
}
