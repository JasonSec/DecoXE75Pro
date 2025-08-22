package com.tplink.tpm5.component.smart.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class IotTssParams {
    @SerializedName("mac_list")
    private List<String> deviceMacList;
    @SerializedName("force_detect")
    private Boolean forceDetect;

    public IotTssParams(List<String> list, boolean z10) {
        this.deviceMacList = list;
        this.forceDetect = Boolean.valueOf(z10);
    }

    public List<String> getDeviceMacList() {
        return this.deviceMacList;
    }

    public boolean isForceDetect() {
        return Boolean.TRUE.equals(this.forceDetect);
    }

    public void setDeviceMacList(List<String> list) {
        this.deviceMacList = list;
    }

    public void setForceDetect(boolean z10) {
        this.forceDetect = Boolean.valueOf(z10);
    }
}
