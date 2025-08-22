package com.tplink.tpm5.component.smart.client.repository.bo.devicescan;

import com.google.gson.annotations.SerializedName;

public class IotDeviceInheritParams {
    @SerializedName("get_inherit_status")
    private boolean inheritStatus;

    public boolean isInheritStatus() {
        return this.inheritStatus;
    }

    public void setInheritStatus(boolean z10) {
        this.inheritStatus = z10;
    }
}
