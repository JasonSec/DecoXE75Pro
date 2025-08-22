package com.tplink.libtpnetwork.mesh.repository.bo.device.params;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class DeviceIdListParams {
    @SerializedName("device_list")
    private List<DeviceIdParams> deviceList;

    public DeviceIdListParams() {
        this.deviceList = new ArrayList();
    }

    public DeviceIdListParams(List<DeviceIdParams> list) {
        new ArrayList();
        this.deviceList = list;
    }

    public List<DeviceIdParams> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceList(List<DeviceIdParams> list) {
        this.deviceList = list;
    }
}
