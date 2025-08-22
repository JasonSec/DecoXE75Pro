package com.tplink.tpm5.component.smart.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import java.util.ArrayList;
import java.util.List;

public class RemoveIotDeviceParams {
    @SerializedName("iot_client_list")
    private List<IotClientBean> iotDeviceBeans = new ArrayList();

    public List<IotClientBean> getIotDeviceBeans() {
        return this.iotDeviceBeans;
    }

    public void setIotDeviceBeans(List<IotClientBean> list) {
        this.iotDeviceBeans = list;
    }
}
