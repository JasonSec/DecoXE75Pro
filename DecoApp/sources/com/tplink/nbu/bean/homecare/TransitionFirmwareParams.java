package com.tplink.nbu.bean.homecare;

public class TransitionFirmwareParams {
    private String deviceId;

    public TransitionFirmwareParams() {
    }

    public TransitionFirmwareParams(String str) {
        this.deviceId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
