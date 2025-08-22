package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import rd.b;

public class DecoTssAnalysisBean implements Serializable {
    @SerializedName("fap_device")
    private DeviceInfoBean masterDevice;
    @SerializedName("re_device_list")
    private List<DeviceInfoBean> reDeviceList;

    public DecoTssAnalysisBean(DeviceInfoBean deviceInfoBean, List<DeviceInfoBean> list) {
        this.masterDevice = deviceInfoBean;
        this.reDeviceList = list;
    }

    public DeviceInfoBean getMasterDevice() {
        return this.masterDevice;
    }

    public List<DeviceInfoBean> getReDeviceList() {
        return this.reDeviceList;
    }

    public void setMasterDevice(DeviceInfoBean deviceInfoBean) {
        this.masterDevice = deviceInfoBean;
    }

    public void setReDeviceList(List<DeviceInfoBean> list) {
        this.reDeviceList = list;
    }

    public String toString() {
        return b.a().z(this);
    }
}
