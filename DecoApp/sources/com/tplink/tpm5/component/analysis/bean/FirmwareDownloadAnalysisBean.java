package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import rd.b;

public class FirmwareDownloadAnalysisBean {
    @SerializedName("master_device")
    private DeviceAnalysisBean masterDevice;
    @SerializedName("re_device_list")
    private List<DeviceAnalysisBean> reDeviceList;

    public static class DeviceAnalysisBean {
        @SerializedName("device_model")
        private String deviceModel;
        @SerializedName("software_ver")
        private String softwareVersion;

        public DeviceAnalysisBean() {
        }

        public DeviceAnalysisBean(String str, String str2) {
            this.deviceModel = str;
            this.softwareVersion = str2;
        }

        public String getDeviceModel() {
            return this.deviceModel;
        }

        public String getSoftwareVersion() {
            return this.softwareVersion;
        }

        public void setDeviceModel(String str) {
            this.deviceModel = str;
        }

        public void setSoftwareVersion(String str) {
            this.softwareVersion = str;
        }
    }

    public FirmwareDownloadAnalysisBean() {
    }

    public FirmwareDownloadAnalysisBean(String str, String str2, List<DeviceAnalysisBean> list) {
        this.masterDevice = new DeviceAnalysisBean(str, str2);
        this.reDeviceList = list;
    }

    public DeviceAnalysisBean getMasterDevice() {
        return this.masterDevice;
    }

    public List<DeviceAnalysisBean> getReDeviceList() {
        return this.reDeviceList;
    }

    public void setMasterDevice(DeviceAnalysisBean deviceAnalysisBean) {
        this.masterDevice = deviceAnalysisBean;
    }

    public void setReDeviceList(List<DeviceAnalysisBean> list) {
        this.reDeviceList = list;
    }

    public String toString() {
        return b.a().z(this);
    }
}
