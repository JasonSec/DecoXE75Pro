package com.tplink.libtpnetwork.mesh.repository.bo.device.params;

import com.google.gson.annotations.SerializedName;

public class DeviceIdParams {
    @SerializedName("device_id")
    private String deviceId;

    public DeviceIdParams() {
    }

    public DeviceIdParams(String str) {
        this.deviceId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
