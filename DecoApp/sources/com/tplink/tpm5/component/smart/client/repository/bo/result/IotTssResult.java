package com.tplink.tpm5.component.smart.client.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.smart.client.repository.bo.BaseIotDeviceBean;
import java.util.List;

public class IotTssResult {
    @SerializedName("common_iot_clients")
    private List<String> iotClients;
    @SerializedName("smart_iot_clients")
    private List<BaseIotDeviceBean> iotDevices;
    @SerializedName("wait_time")
    private int waitTime;

    public List<String> getIotClients() {
        return this.iotClients;
    }

    public List<BaseIotDeviceBean> getIotDevices() {
        return this.iotDevices;
    }

    public int getWaitTime() {
        return this.waitTime;
    }

    public void setIotClients(List<String> list) {
        this.iotClients = list;
    }

    public void setIotDevices(List<BaseIotDeviceBean> list) {
        this.iotDevices = list;
    }

    public void setWaitTime(int i10) {
        this.waitTime = i10;
    }
}
