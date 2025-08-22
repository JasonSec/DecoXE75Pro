package com.tplink.libtpnetwork.mesh.repository.bo.device.result;

import com.google.gson.annotations.SerializedName;

public class DeviceRebootResult {
    @SerializedName("reboot_time")
    private int rebootTime;

    public int getRebootTime() {
        return this.rebootTime;
    }

    public void setRebootTime(int i10) {
        this.rebootTime = i10;
    }
}
