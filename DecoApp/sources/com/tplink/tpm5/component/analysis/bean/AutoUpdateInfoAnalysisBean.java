package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import rd.b;

public class AutoUpdateInfoAnalysisBean {
    @SerializedName("auto_update_info")
    private AutoUpdateBean autoUpdateInfo;
    @SerializedName("country_code")
    private String countryCode;
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("software_ver")
    private String softwareVer;

    public AutoUpdateInfoAnalysisBean(AutoUpdateBean autoUpdateBean) {
        this.autoUpdateInfo = autoUpdateBean;
    }

    public AutoUpdateInfoAnalysisBean(String str, String str2, String str3, AutoUpdateBean autoUpdateBean) {
        this.countryCode = str;
        this.deviceModel = str2;
        this.softwareVer = str3;
        this.autoUpdateInfo = autoUpdateBean;
    }

    public AutoUpdateBean getAutoUpdateInfo() {
        return this.autoUpdateInfo;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getSoftwareVer() {
        return this.softwareVer;
    }

    public void setAutoUpdateInfo(AutoUpdateBean autoUpdateBean) {
        this.autoUpdateInfo = autoUpdateBean;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setSoftwareVer(String str) {
        this.softwareVer = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
