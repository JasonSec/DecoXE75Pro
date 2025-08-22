package com.tplink.cloud.bean.device.result;

public class DeviceTSSV2NotifyResult {
    private String deviceId;
    private String errorCode;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }
}
