package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class AviraServiceUnavailableAnalysisBean {
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("hardware_ver")
    private String hardwareVer;
    @SerializedName("homecare_avira")
    private String homecareAvira;
    @SerializedName("oem_id")
    private String oemId;
    @SerializedName("software_ver")
    private String softwareVer;

    public AviraServiceUnavailableAnalysisBean() {
    }

    public AviraServiceUnavailableAnalysisBean(String str, String str2, String str3, String str4, String str5) {
        this.deviceModel = str;
        this.hardwareVer = str2;
        this.softwareVer = str3;
        this.oemId = str4;
        this.homecareAvira = str5;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getHardwareVer() {
        return this.hardwareVer;
    }

    public String getHomecareAvira() {
        return this.homecareAvira;
    }

    public String getOemId() {
        return this.oemId;
    }

    public String getSoftwareVer() {
        return this.softwareVer;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setHardwareVer(String str) {
        this.hardwareVer = str;
    }

    public void setHomecareAvira(String str) {
        this.homecareAvira = str;
    }

    public void setOemId(String str) {
        this.oemId = str;
    }

    public void setSoftwareVer(String str) {
        this.softwareVer = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
