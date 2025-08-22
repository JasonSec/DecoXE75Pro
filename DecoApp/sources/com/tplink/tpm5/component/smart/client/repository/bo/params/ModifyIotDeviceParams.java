package com.tplink.tpm5.component.smart.client.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.smart.client.repository.bo.BaseIotDeviceBean;
import java.util.ArrayList;
import java.util.List;

public class ModifyIotDeviceParams {
    @SerializedName("iot_client_list")
    private List<BaseIotDeviceBean> iotDeviceBeans = new ArrayList();

    public List<BaseIotDeviceBean> getIotDeviceBeans() {
        return this.iotDeviceBeans;
    }

    public boolean isValidForModifyAction() {
        return !this.iotDeviceBeans.isEmpty();
    }

    public void setIotDeviceBeans(List<BaseIotDeviceBean> list) {
        this.iotDeviceBeans = list;
    }
}
