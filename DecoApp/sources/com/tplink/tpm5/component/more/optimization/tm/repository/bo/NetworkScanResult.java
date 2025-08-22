package com.tplink.tpm5.component.more.optimization.tm.repository.bo;

import com.google.gson.annotations.SerializedName;

public class NetworkScanResult {
    @SerializedName("need_optimize")
    private boolean needOptimize;
    @SerializedName("optimize_item")
    private NetworkOptimizeItemResult optimizeItem;
    @SerializedName("optimize_time")
    private int optimizeTime;
    @SerializedName("scan_time")
    private int scanTime;

    public NetworkOptimizeItemResult getOptimizeItem() {
        return this.optimizeItem;
    }

    public int getOptimizeTime() {
        return this.optimizeTime;
    }

    public int getScanTime() {
        return this.scanTime;
    }

    public boolean isNeedOptimize() {
        return this.needOptimize;
    }

    public void setNeedOptimize(boolean z10) {
        this.needOptimize = z10;
    }

    public void setOptimizeItem(NetworkOptimizeItemResult networkOptimizeItemResult) {
        this.optimizeItem = networkOptimizeItemResult;
    }

    public void setOptimizeTime(int i10) {
        this.optimizeTime = i10;
    }

    public void setScanTime(int i10) {
        this.scanTime = i10;
    }
}
