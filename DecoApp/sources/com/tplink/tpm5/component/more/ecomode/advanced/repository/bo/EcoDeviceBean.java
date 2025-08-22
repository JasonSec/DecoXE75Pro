package com.tplink.tpm5.component.more.ecomode.advanced.repository.bo;

import com.google.gson.annotations.SerializedName;

public class EcoDeviceBean {
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("support_auto_mode")
    private Boolean supportAutoMode;

    public EcoDeviceBean() {
    }

    public EcoDeviceBean(String str) {
        this.deviceId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public Boolean getSupportAutoMode() {
        return this.supportAutoMode;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setSupportAutoMode(Boolean bool) {
        this.supportAutoMode = bool;
    }
}
