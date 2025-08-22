package com.tplink.libtpnetwork.mesh.repository.bo.device.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceResourceInfoBean;
import java.util.List;

public class DeviceResourceInfoResult {
    @SerializedName("device_list")
    private List<DeviceResourceInfoBean> deviceList;

    public List<DeviceResourceInfoBean> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceList(List<DeviceResourceInfoBean> list) {
        this.deviceList = list;
    }
}
