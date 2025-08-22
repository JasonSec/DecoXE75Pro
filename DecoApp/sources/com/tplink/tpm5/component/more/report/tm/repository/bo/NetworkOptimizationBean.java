package com.tplink.tpm5.component.more.report.tm.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class NetworkOptimizationBean implements Serializable {
    @SerializedName("optimize_count")
    private int optimizeCount;
    @SerializedName("scan_count")
    private int scanCount;

    public int getOptimizeCount() {
        return this.optimizeCount;
    }

    public int getScanCount() {
        return this.scanCount;
    }

    public void setOptimizeCount(int i10) {
        this.optimizeCount = i10;
    }

    public void setScanCount(int i10) {
        this.scanCount = i10;
    }
}
