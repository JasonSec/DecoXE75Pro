package com.tplink.tpm5.component.smart.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.smart.client.repository.bo.BaseIotDeviceBean;
import java.util.ArrayList;
import java.util.List;

public class AddIotDeviceParams {
    @SerializedName("iot_client_list")
    private List<BaseIotDeviceBean> iotDeviceBeanList = new ArrayList();

    public List<BaseIotDeviceBean> getIotDeviceBeanList() {
        return this.iotDeviceBeanList;
    }

    public void setIotDeviceBeanList(List<BaseIotDeviceBean> list) {
        this.iotDeviceBeanList = list;
    }
}
