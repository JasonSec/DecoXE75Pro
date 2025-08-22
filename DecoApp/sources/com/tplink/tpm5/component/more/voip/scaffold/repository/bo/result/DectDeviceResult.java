package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DeviceNumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.TelephonyDeviceBean;
import java.util.List;

public class DectDeviceResult {
    @SerializedName("dect_list")
    private List<TelephonyDeviceBean> dectList;
    private Boolean enable;
    @SerializedName("incoming_number_list")
    private List<DeviceNumberBean> incomingList;
    @SerializedName("max_count")
    private int maxCount;
    @SerializedName("outgoing_number_list")
    private List<DeviceNumberBean> outgoingList;
    private String pin;

    public List<TelephonyDeviceBean> getDectList() {
        return this.dectList;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public List<DeviceNumberBean> getIncomingList() {
        return this.incomingList;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public List<DeviceNumberBean> getOutgoingList() {
        return this.outgoingList;
    }

    public String getPin() {
        return this.pin;
    }

    public void setDectList(List<TelephonyDeviceBean> list) {
        this.dectList = list;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setIncomingList(List<DeviceNumberBean> list) {
        this.incomingList = list;
    }

    public void setMaxCount(int i10) {
        this.maxCount = i10;
    }

    public void setOutgoingList(List<DeviceNumberBean> list) {
        this.outgoingList = list;
    }

    public void setPin(String str) {
        this.pin = str;
    }
}
