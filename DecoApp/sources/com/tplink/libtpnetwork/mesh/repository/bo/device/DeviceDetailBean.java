package com.tplink.libtpnetwork.mesh.repository.bo.device;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class DeviceDetailBean implements Serializable {
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("isp_error_code")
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
