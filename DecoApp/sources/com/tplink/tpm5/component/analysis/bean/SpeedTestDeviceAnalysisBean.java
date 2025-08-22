package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import rd.b;

public class SpeedTestDeviceAnalysisBean {
    @SerializedName("fap_device")
    private DeviceInfoBean masterDevice;

    public SpeedTestDeviceAnalysisBean(DeviceInfoBean deviceInfoBean) {
        this.masterDevice = deviceInfoBean;
    }

    public DeviceInfoBean getMasterDevice() {
        return this.masterDevice;
    }

    public void setMasterDevice(DeviceInfoBean deviceInfoBean) {
        this.masterDevice = deviceInfoBean;
    }

    public String toString() {
        return b.a().z(this);
    }
}
