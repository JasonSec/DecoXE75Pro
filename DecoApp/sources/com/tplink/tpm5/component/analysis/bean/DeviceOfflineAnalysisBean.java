package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import rd.b;

public class DeviceOfflineAnalysisBean {
    @SerializedName("country_code")
    private String countryCode;
    @SerializedName("fap_device")
    private DeviceInfoBean fapDevice;
    @SerializedName("re_device_list")
    private List<DeviceInfoBean> reDeviceList;

    public DeviceOfflineAnalysisBean(DeviceInfoBean deviceInfoBean, List<DeviceInfoBean> list, String str) {
        if (deviceInfoBean != null) {
            this.fapDevice = deviceInfoBean;
        }
        if (list != null && !list.isEmpty()) {
            this.reDeviceList = list;
        }
        if (str != null) {
            this.countryCode = str;
        }
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public DeviceInfoBean getFapDevice() {
        return this.fapDevice;
    }

    public List<DeviceInfoBean> getReDeviceList() {
        return this.reDeviceList;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setFapDevice(DeviceInfoBean deviceInfoBean) {
        this.fapDevice = deviceInfoBean;
    }

    public void setReDeviceList(List<DeviceInfoBean> list) {
        this.reDeviceList = list;
    }

    public String toString() {
        return b.a().z(this);
    }
}
