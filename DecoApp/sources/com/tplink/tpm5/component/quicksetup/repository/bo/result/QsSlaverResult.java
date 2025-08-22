package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class QsSlaverResult {
    @SerializedName("slave_device_id")
    private String slaveDeviceId;

    public String getSlaveDeviceId() {
        return this.slaveDeviceId;
    }

    public void setSlaveDeviceId(String str) {
        this.slaveDeviceId = str;
    }
}
