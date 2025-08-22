package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class EasyMeshAnalysisBean {
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("easymesh_sum")
    private Integer easyMeshDeviceCount;
    @SerializedName("fap_device_model")
    private String fapDeviceModel;
    @SerializedName("hardware_ver")
    private String hardwareVer;
    @SerializedName("software_ver")
    private String softwareVer;

    public EasyMeshAnalysisBean() {
    }

    public EasyMeshAnalysisBean(int i10) {
        this.easyMeshDeviceCount = Integer.valueOf(i10);
    }

    public EasyMeshAnalysisBean(String str) {
        this.fapDeviceModel = str;
    }

    public EasyMeshAnalysisBean(String str, String str2) {
        this.deviceModel = str;
        this.hardwareVer = str2;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public Integer getEasyMeshDeviceCount() {
        return this.easyMeshDeviceCount;
    }

    public String getFapDeviceModel() {
        return this.fapDeviceModel;
    }

    public String getHardwareVer() {
        return this.hardwareVer;
    }

    public String getSoftwareVer() {
        return this.softwareVer;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setEasyMeshDeviceCount(Integer num) {
        this.easyMeshDeviceCount = num;
    }

    public void setFapDeviceModel(String str) {
        this.fapDeviceModel = str;
    }

    public void setHardwareVer(String str) {
        this.hardwareVer = str;
    }

    public void setSoftwareVer(String str) {
        this.softwareVer = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
