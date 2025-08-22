package com.tplink.libtpnetwork.cloud.basic.bean;

import com.google.gson.annotations.SerializedName;

public class DeviceFeatureBean {
    private DeviceFeatureDataBean data;
    @SerializedName("tmp_data")
    private DeviceFeatureTMPDataBean tmpData;
    private int version;

    public DeviceFeatureDataBean getData() {
        return this.data;
    }

    public DeviceFeatureTMPDataBean getTmpData() {
        return this.tmpData;
    }

    public int getVersion() {
        return this.version;
    }

    public void setData(DeviceFeatureDataBean deviceFeatureDataBean) {
        this.data = deviceFeatureDataBean;
    }

    public void setTmpData(DeviceFeatureTMPDataBean deviceFeatureTMPDataBean) {
        this.tmpData = deviceFeatureTMPDataBean;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}
