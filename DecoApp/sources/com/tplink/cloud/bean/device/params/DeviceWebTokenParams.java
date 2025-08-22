package com.tplink.cloud.bean.device.params;

public class DeviceWebTokenParams {
    private String token;

    public DeviceWebTokenParams() {
    }

    public DeviceWebTokenParams(String str) {
        this.token = str;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
