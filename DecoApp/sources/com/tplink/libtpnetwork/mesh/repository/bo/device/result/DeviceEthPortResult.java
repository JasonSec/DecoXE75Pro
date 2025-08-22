package com.tplink.libtpnetwork.mesh.repository.bo.device.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceEthPortInfo;
import java.util.List;

public class DeviceEthPortResult {
    @SerializedName("device_list")
    private List<DeviceEthPortInfo> deviceEthPortInfos;

    public List<DeviceEthPortInfo> getDeviceEthPortInfos() {
        return this.deviceEthPortInfos;
    }

    public void setDeviceEthPortInfos(List<DeviceEthPortInfo> list) {
        this.deviceEthPortInfos = list;
    }
}
