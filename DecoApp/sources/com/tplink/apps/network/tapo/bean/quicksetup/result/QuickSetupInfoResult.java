package com.tplink.apps.network.tapo.bean.quicksetup.result;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class QuickSetupInfoResult implements Serializable {
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("inherit_status")
    private boolean inheritStatus;

    public QuickSetupInfoResult() {
    }

    public QuickSetupInfoResult(String str) {
        this.deviceId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public boolean isInheritStatus() {
        return this.inheritStatus;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setInheritStatus(boolean z10) {
        this.inheritStatus = z10;
    }
}
