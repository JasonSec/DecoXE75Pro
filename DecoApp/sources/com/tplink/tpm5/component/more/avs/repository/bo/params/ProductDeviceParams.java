package com.tplink.tpm5.component.more.avs.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class ProductDeviceParams {
    @SerializedName("device_id")
    private String deviceId;

    public ProductDeviceParams() {
    }

    public ProductDeviceParams(String str) {
        this.deviceId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }
}
