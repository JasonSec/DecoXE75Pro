package com.tplink.tpm5.component.smart.client.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.smart.client.repository.bo.BaseIotDeviceBean;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotScanStatus;
import java.util.ArrayList;
import java.util.List;

public class IotClientListResult {
    @SerializedName("iot_client_list")
    private List<BaseIotDeviceBean> baseIotDeviceBeanList = new ArrayList();
    @SerializedName("iot_count_per_cate_max")
    private int maxIotPerCategory;
    @SerializedName("scan_status")
    private EnumIotScanStatus status;
    @SerializedName("scan_wait_time")
    private int waitTime;

    public List<BaseIotDeviceBean> getBaseIotDeviceBeanList() {
        return this.baseIotDeviceBeanList;
    }

    public int getMaxIotPerCategory() {
        return this.maxIotPerCategory;
    }

    public EnumIotScanStatus getStatus() {
        return this.status;
    }

    public int getWaitTime() {
        return this.waitTime;
    }

    public void setBaseIotDeviceBeanList(List<BaseIotDeviceBean> list) {
        this.baseIotDeviceBeanList = list;
    }

    public void setMaxIotPerCategory(int i10) {
        this.maxIotPerCategory = i10;
    }

    public void setStatus(EnumIotScanStatus enumIotScanStatus) {
        this.status = enumIotScanStatus;
    }

    public void setWaitTime(int i10) {
        this.waitTime = i10;
    }
}
