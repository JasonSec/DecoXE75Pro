package com.tplink.nbu.bean.homecare;

import java.io.Serializable;

public class AntivirusScanBean implements Serializable {
    private int optimizationCount;
    private int scanCount;

    public int getOptimizationCount() {
        return this.optimizationCount;
    }

    public int getScanCount() {
        return this.scanCount;
    }

    public void setOptimizationCount(int i10) {
        this.optimizationCount = i10;
    }

    public void setScanCount(int i10) {
        this.scanCount = i10;
    }
}
