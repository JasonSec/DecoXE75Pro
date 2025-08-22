package com.tplink.tpm5.component.more.avs.repository.bo;

import com.google.gson.annotations.SerializedName;

public class ProductSoundBean {
    @SerializedName("device_id")
    private String deviceId;
    private boolean ding;
    private boolean dong;

    public ProductSoundBean() {
    }

    public ProductSoundBean(String str, boolean z10, boolean z11) {
        this.deviceId = str;
        this.ding = z10;
        this.dong = z11;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public boolean isDing() {
        return this.ding;
    }

    public boolean isDong() {
        return this.dong;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDing(boolean z10) {
        this.ding = z10;
    }

    public void setDong(boolean z10) {
        this.dong = z10;
    }
}
