package com.tplink.libtpnetwork.mesh.repository.bo.device.result;

import com.google.gson.annotations.SerializedName;

public class DeviceGatewayResult {
    @SerializedName("wait_time")
    private int waitTime;

    public int getWaitTime() {
        return this.waitTime;
    }

    public void setWaitTime(int i10) {
        this.waitTime = i10;
    }
}
