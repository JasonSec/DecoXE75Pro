package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import rd.b;

public class FastSwitchAnalysisBean {
    @SerializedName("add_device_count")
    private Integer addDeviceCount;
    @SerializedName("complete_time")
    private Integer completeTime;
    @SerializedName("current_fap")
    private DeviceBean currentDevice;
    @SerializedName("current_device_count")
    private Integer currentDeviceCount;
    @SerializedName("new_fap")
    private DeviceBean newDevice;
    @SerializedName("new_device_count")
    private Integer newDeviceCount;
    @SerializedName("progress_time")
    private Integer progressTime;
    @SerializedName("remove_device_count")
    private Integer removeDeviceCount;

    class DeviceBean {
        @SerializedName("device_model")
        private String deviceModel;
        @SerializedName("hardware_ver")
        private String hardwareVer;
        @SerializedName("software_ver")
        private String softwareVer;

        public DeviceBean() {
        }

        public DeviceBean(String str, String str2, String str3) {
            this.deviceModel = str;
            this.hardwareVer = str2 == null ? "" : str2;
            this.softwareVer = str3 == null ? "" : str3;
        }

        public String getDeviceModel() {
            return this.deviceModel;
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

        public void setHardwareVer(String str) {
            this.hardwareVer = str;
        }

        public void setSoftwareVer(String str) {
            this.softwareVer = str;
        }
    }

    public FastSwitchAnalysisBean() {
    }

    public FastSwitchAnalysisBean(Integer num, Integer num2) {
        this.newDeviceCount = num;
        this.removeDeviceCount = num2;
    }

    public FastSwitchAnalysisBean(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2) {
        this.currentDevice = new DeviceBean(str, str2, str3);
        this.newDevice = new DeviceBean(str4, str5, str6);
        this.currentDeviceCount = num;
        this.addDeviceCount = num2;
    }

    public Integer getAddDeviceCount() {
        return this.addDeviceCount;
    }

    public Integer getCompleteTime() {
        return this.completeTime;
    }

    public DeviceBean getCurrentDevice() {
        return this.currentDevice;
    }

    public Integer getCurrentDeviceCount() {
        return this.currentDeviceCount;
    }

    public DeviceBean getNewDevice() {
        return this.newDevice;
    }

    public Integer getNewDeviceCount() {
        return this.newDeviceCount;
    }

    public Integer getProgressTime() {
        return this.progressTime;
    }

    public Integer getRemoveDeviceCount() {
        return this.removeDeviceCount;
    }

    public void setAddDeviceCount(Integer num) {
        this.addDeviceCount = num;
    }

    public void setCompleteTime(Integer num) {
        this.completeTime = num;
    }

    public void setCurrentDevice(DeviceBean deviceBean) {
        this.currentDevice = deviceBean;
    }

    public void setCurrentDeviceCount(Integer num) {
        this.currentDeviceCount = num;
    }

    public void setNewDevice(DeviceBean deviceBean) {
        this.newDevice = deviceBean;
    }

    public void setNewDeviceCount(Integer num) {
        this.newDeviceCount = num;
    }

    public void setProgressTime(Integer num) {
        this.progressTime = num;
    }

    public void setRemoveDeviceCount(Integer num) {
        this.removeDeviceCount = num;
    }

    public String toString() {
        return b.a().z(this);
    }
}
