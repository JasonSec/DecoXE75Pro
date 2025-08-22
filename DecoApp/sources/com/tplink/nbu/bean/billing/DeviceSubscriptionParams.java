package com.tplink.nbu.bean.billing;

public class DeviceSubscriptionParams {
    private String deviceId;

    public DeviceSubscriptionParams() {
    }

    public DeviceSubscriptionParams(String str) {
        this.deviceId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
