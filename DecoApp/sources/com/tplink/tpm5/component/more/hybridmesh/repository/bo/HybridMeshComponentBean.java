package com.tplink.tpm5.component.more.hybridmesh.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class HybridMeshComponentBean {
    @SerializedName("device_list")
    private List<HybridMeshDeviceBean> deviceList = new ArrayList();

    public List<HybridMeshDeviceBean> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceList(List<HybridMeshDeviceBean> list) {
        this.deviceList = list;
    }
}
