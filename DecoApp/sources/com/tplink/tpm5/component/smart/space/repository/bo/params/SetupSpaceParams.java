package com.tplink.tpm5.component.smart.space.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.smart.space.repository.bo.DeviceInfoBean;
import com.tplink.tpm5.component.smart.space.repository.bo.IotInfoBean;
import java.util.ArrayList;
import java.util.List;

public class SetupSpaceParams {
    @SerializedName("device_list")
    private List<DeviceInfoBean> deviceList;
    @SerializedName("iot_list")
    private List<IotInfoBean> iotList;
    @SerializedName("skip_list")
    private List<IotInfoBean> skipList;

    public SetupSpaceParams() {
        this.iotList = new ArrayList();
        this.skipList = new ArrayList();
        this.deviceList = new ArrayList();
    }

    public SetupSpaceParams(List<IotInfoBean> list, List<IotInfoBean> list2, List<DeviceInfoBean> list3) {
        this.iotList = new ArrayList();
        this.skipList = new ArrayList();
        new ArrayList();
        this.iotList = list;
        this.skipList = list2;
        this.deviceList = list3;
    }

    public List<DeviceInfoBean> getDeviceList() {
        return this.deviceList;
    }

    public List<IotInfoBean> getIotList() {
        return this.iotList;
    }

    public List<IotInfoBean> getSkipList() {
        return this.skipList;
    }

    public void setDeviceList(List<DeviceInfoBean> list) {
        this.deviceList = list;
    }

    public void setIotList(List<IotInfoBean> list) {
        this.iotList = list;
    }

    public void setSkipList(List<IotInfoBean> list) {
        this.skipList = list;
    }
}
