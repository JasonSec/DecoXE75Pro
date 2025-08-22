package com.tplink.cloud.bean.device.result;

public class DeviceUnbindInfoResult {
    private String deviceId;
    private int errorCode;

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }
}
