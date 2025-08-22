package com.tplink.cloud.bean.device.params;

public class DeviceInfoParams {
    private String deviceId;

    public DeviceInfoParams() {
    }

    public DeviceInfoParams(String str) {
        this.deviceId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
