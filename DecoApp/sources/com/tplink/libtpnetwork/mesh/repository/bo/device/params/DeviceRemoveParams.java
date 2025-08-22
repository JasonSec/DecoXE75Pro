package com.tplink.libtpnetwork.mesh.repository.bo.device.params;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class DeviceRemoveParams {
    @SerializedName("device_list")
    private List<DeviceIdParams> deviceList;
    @SerializedName("is_last_device_in_network")
    private boolean isLastDevice;

    public DeviceRemoveParams() {
        this.deviceList = new ArrayList();
    }

    public DeviceRemoveParams(boolean z10, List<DeviceIdParams> list) {
        new ArrayList();
        this.isLastDevice = z10;
        this.deviceList = list;
    }

    public List<DeviceIdParams> getDeviceList() {
        return this.deviceList;
    }

    public boolean isLastDevice() {
        return this.isLastDevice;
    }

    public void setDeviceList(List<DeviceIdParams> list) {
        this.deviceList = list;
    }

    public void setLastDevice(boolean z10) {
        this.isLastDevice = z10;
    }
}
