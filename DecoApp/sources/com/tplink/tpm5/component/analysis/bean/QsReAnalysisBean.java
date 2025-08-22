package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import rd.b;

public class QsReAnalysisBean {
    @SerializedName("device_list")
    private List<String> deviceList;
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("discover_device_list")
    private List<String> discoverDeviceList;
    @SerializedName("software_ver")
    private String firmwareVersion;
    @SerializedName("hardware_ver")
    private String hardwareVersion;
    @SerializedName("special_device")
    private List<String> specialDeviceList;

    public QsReAnalysisBean(String str) {
        this.deviceModel = str;
    }

    public QsReAnalysisBean(String str, String str2, String str3) {
        this.deviceModel = str;
        this.firmwareVersion = str2;
        this.hardwareVersion = str3;
    }

    public QsReAnalysisBean(List<String> list) {
        this.discoverDeviceList = list;
    }

    public QsReAnalysisBean(List<String> list, List<String> list2) {
        this.deviceList = list;
        this.discoverDeviceList = list2;
    }

    public QsReAnalysisBean(boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add("poe");
        }
        if (z11) {
            arrayList.add("outdoor");
        }
        this.specialDeviceList = arrayList;
    }

    public List<String> getDeviceList() {
        return this.deviceList;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public List<String> getDiscoverDeviceList() {
        return this.discoverDeviceList;
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public List<String> getSpecialDeviceList() {
        return this.specialDeviceList;
    }

    public void setDeviceList(List<String> list) {
        this.deviceList = list;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDiscoverDeviceList(List<String> list) {
        this.discoverDeviceList = list;
    }

    public void setFirmwareVersion(String str) {
        this.firmwareVersion = str;
    }

    public void setHardwareVersion(String str) {
        this.hardwareVersion = str;
    }

    public void setSpecialDeviceList(List<String> list) {
        this.specialDeviceList = list;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
