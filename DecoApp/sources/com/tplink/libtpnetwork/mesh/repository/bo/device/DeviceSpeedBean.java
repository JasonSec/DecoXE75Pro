package com.tplink.libtpnetwork.mesh.repository.bo.device;

import com.google.gson.annotations.SerializedName;

public class DeviceSpeedBean {
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("down_speed")
    private int downloadSpeed;
    @SerializedName("in_hnat")
    private boolean inHnat;
    @SerializedName("up_speed")
    private int uploadSpeed;

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getDownloadSpeed() {
        return this.downloadSpeed;
    }

    public boolean getInHnat() {
        return this.inHnat;
    }

    public int getUploadSpeed() {
        return this.uploadSpeed;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDownloadSpeed(int i10) {
        this.downloadSpeed = i10;
    }

    public void setInHnat(boolean z10) {
        this.inHnat = z10;
    }

    public void setUploadSpeed(int i10) {
        this.uploadSpeed = i10;
    }
}
