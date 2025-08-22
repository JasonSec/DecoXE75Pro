package com.tplink.tpm5.component.more.afc.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class AfcDevicesParams {
    @SerializedName("device_list")
    private List<String> deviceList;

    public AfcDevicesParams(List<String> list) {
        this.deviceList = list;
    }

    public List<String> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceList(List<String> list) {
        this.deviceList = list;
    }
}
