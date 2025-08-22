package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import rd.b;

public class SpeedDiagnoseAnalysisBean implements Serializable {
    @SerializedName("device_list")
    private List<DeviceInfoBean> deviceList;

    public SpeedDiagnoseAnalysisBean() {
    }

    public SpeedDiagnoseAnalysisBean(List<DeviceInfoBean> list) {
        this.deviceList = list;
    }

    public List<DeviceInfoBean> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceList(List<DeviceInfoBean> list) {
        this.deviceList = list;
    }

    public String toString() {
        return b.a().z(this);
    }
}
