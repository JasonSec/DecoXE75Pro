package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DeviceNumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.TelephonyDeviceBean;
import java.util.List;

public class PhoneDeviceResult {
    @SerializedName("incoming_number_list")
    private List<DeviceNumberBean> incomingList;
    @SerializedName("max_count")
    private int maxCount;
    @SerializedName("outgoing_number_list")
    private List<DeviceNumberBean> outgoingList;
    @SerializedName("phone_list")
    private List<TelephonyDeviceBean> phoneList;

    public List<DeviceNumberBean> getIncomingList() {
        return this.incomingList;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public List<DeviceNumberBean> getOutgoingList() {
        return this.outgoingList;
    }

    public List<TelephonyDeviceBean> getPhoneList() {
        return this.phoneList;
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

    public void setPhoneList(List<TelephonyDeviceBean> list) {
        this.phoneList = list;
    }
}
