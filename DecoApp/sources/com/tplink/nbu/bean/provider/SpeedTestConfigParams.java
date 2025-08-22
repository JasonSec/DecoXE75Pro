package com.tplink.nbu.bean.provider;

public class SpeedTestConfigParams {
    private String deviceId;

    public SpeedTestConfigParams(String str) {
        this.deviceId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
