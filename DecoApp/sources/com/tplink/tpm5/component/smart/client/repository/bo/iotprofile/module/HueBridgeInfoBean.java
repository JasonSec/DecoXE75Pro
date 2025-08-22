package com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.tpm5.component.smart.client.repository.bo.BaseIotDeviceBean;
import java.util.ArrayList;
import java.util.List;

public class HueBridgeInfoBean {
    @SerializedName("bridge_list")
    private List<BaseIotDeviceBean> baseBridgeList = new ArrayList();
    private int bridge_count_max;
    private List<HueBridgeBean> iotHueBridge = new ArrayList();

    public List<BaseIotDeviceBean> getBaseBridgeList() {
        return this.baseBridgeList;
    }

    public int getBridge_count_max() {
        return this.bridge_count_max;
    }

    public List<HueBridgeBean> getIotHueBridge() {
        return this.iotHueBridge;
    }

    public void setBaseBridgeList(List<BaseIotDeviceBean> list) {
        this.baseBridgeList = list;
    }

    public void setBridge_count_max(int i10) {
        this.bridge_count_max = i10;
    }

    public void setIotHueBridge(List<HueBridgeBean> list) {
        this.iotHueBridge = list;
    }
}
