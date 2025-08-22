package com.tplink.apps.feature.smart.management.client.bean.analysis;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class DeviceInfoBean implements Serializable {
    @SerializedName("add_mode")
    private String addMode;
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("hardware_ver")
    private String hardwareVer;
    @SerializedName("is_gateway")
    private Boolean isGateway;
    @SerializedName("is_selected")
    private Boolean isSelected;
    @SerializedName("is_speed_diagnose")
    private Boolean isSpeedDiagnose;
    @SerializedName("is_tss")
    private Boolean isTssDevice;
    @SerializedName("software_ver")
    private String softwareVer;

    public DeviceInfoBean() {
    }

    public DeviceInfoBean(String str) {
        this.deviceModel = str;
    }

    public DeviceInfoBean(String str, Boolean bool) {
        this.deviceModel = str;
        this.isSelected = bool;
    }

    public DeviceInfoBean(String str, String str2) {
        this.deviceModel = str;
        this.addMode = str2;
    }

    public DeviceInfoBean(String str, String str2, String str3) {
        this.deviceModel = str;
        this.hardwareVer = str2;
        this.softwareVer = str3;
    }

    public DeviceInfoBean(String str, String str2, String str3, Boolean bool, Boolean bool2) {
        this.deviceModel = str;
        this.hardwareVer = str2;
        this.softwareVer = str3;
        this.isGateway = bool;
        this.isSpeedDiagnose = bool2;
    }

    public DeviceInfoBean(String str, String str2, boolean z10) {
        this.deviceModel = str;
        this.hardwareVer = str2;
        this.isSelected = Boolean.valueOf(z10);
    }

    public String getAddMode() {
        return this.addMode;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public Boolean getGateway() {
        return this.isGateway;
    }

    public String getHardwareVer() {
        return this.hardwareVer;
    }

    public Boolean getSelected() {
        return this.isSelected;
    }

    public String getSoftwareVer() {
        return this.softwareVer;
    }

    public Boolean getSpeedDiagnose() {
        return this.isSpeedDiagnose;
    }

    public Boolean getTssDevice() {
        return this.isTssDevice;
    }

    public void setAddMode(String str) {
        this.addMode = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setGateway(Boolean bool) {
        this.isGateway = bool;
    }

    public void setHardwareVer(String str) {
        this.hardwareVer = str;
    }

    public void setSelected(Boolean bool) {
        this.isSelected = bool;
    }

    public void setSoftwareVer(String str) {
        this.softwareVer = str;
    }

    public void setSpeedDiagnose(Boolean bool) {
        this.isSpeedDiagnose = bool;
    }

    public void setTssDevice(Boolean bool) {
        this.isTssDevice = bool;
    }
}
