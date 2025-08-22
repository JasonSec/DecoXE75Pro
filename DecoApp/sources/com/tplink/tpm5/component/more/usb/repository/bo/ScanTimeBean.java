package com.tplink.tpm5.component.more.usb.repository.bo;

import com.google.gson.annotations.SerializedName;

public class ScanTimeBean {
    @SerializedName("scan_time")
    private int scanTime;

    public int getScanTime() {
        return this.scanTime;
    }

    public void setScanTime(int i10) {
        this.scanTime = i10;
    }
}
