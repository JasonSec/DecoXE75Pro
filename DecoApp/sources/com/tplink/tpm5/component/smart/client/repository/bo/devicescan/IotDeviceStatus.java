package com.tplink.tpm5.component.smart.client.repository.bo.devicescan;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotScanStatus;

public class IotDeviceStatus {
    @SerializedName("iot_count_per_cate_max")
    private int maxIotPerCategory;
    @SerializedName("scan_status")
    private EnumIotScanStatus status;
    @SerializedName("scan_wait_time")
    private int waitTime;

    public int getMaxIotPerCategory() {
        return this.maxIotPerCategory;
    }

    public EnumIotScanStatus getStatus() {
        return this.status;
    }

    public int getWaitTime() {
        return this.waitTime;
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
