package com.tplink.tpm5.component.more.ecomode.advanced.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class EcoDeviceListResult {
    @SerializedName("device_list")
    private List<EcoDeviceBean> deviceList;

    public List<EcoDeviceBean> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceList(List<EcoDeviceBean> list) {
        this.deviceList = list;
    }
}
