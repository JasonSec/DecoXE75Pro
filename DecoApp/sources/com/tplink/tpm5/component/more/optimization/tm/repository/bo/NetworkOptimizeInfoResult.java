package com.tplink.tpm5.component.more.optimization.tm.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class NetworkOptimizeInfoResult {
    @SerializedName("need_optimize")
    private boolean needOptimize;
    @SerializedName("optimize_item")
    private OptimizeItem optimizeItem;
    @SerializedName("optimize_time")
    private int optimizeTime;
    @SerializedName("scan_time")
    private int scanTime;
    private String status;

    @Retention(RetentionPolicy.SOURCE)
    public @interface NetworkScanStatus {
        public static final String IDLE = "idle";
        public static final String SCANNING = "scanning";
    }

    public static class OptimizeItem {
        private OptimizeItemInfo channel;
        private OptimizeItemInfo topology;

        public OptimizeItemInfo getChannel() {
            return this.channel;
        }

        public OptimizeItemInfo getTopology() {
            return this.topology;
        }

        public void setChannel(OptimizeItemInfo optimizeItemInfo) {
            this.channel = optimizeItemInfo;
        }

        public void setTopology(OptimizeItemInfo optimizeItemInfo) {
            this.topology = optimizeItemInfo;
        }
    }

    public static class OptimizeItemInfo {
        @SerializedName("need_optimize")
        private boolean needOptimize;
        @SerializedName("optimize_time")
        private int optimizeTime;

        public OptimizeItemInfo() {
        }

        public OptimizeItemInfo(boolean z10, int i10) {
            this.needOptimize = z10;
            this.optimizeTime = i10;
        }

        public int getOptimizeTime() {
            return this.optimizeTime;
        }

        public boolean isNeedOptimize() {
            return this.needOptimize;
        }

        public void setNeedOptimize(boolean z10) {
            this.needOptimize = z10;
        }

        public void setOptimizeTime(int i10) {
            this.optimizeTime = i10;
        }
    }

    public OptimizeItem getOptimizeItem() {
        return this.optimizeItem;
    }

    public int getOptimizeTime() {
        return this.optimizeTime;
    }

    public int getScanTime() {
        return this.scanTime;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isNeedOptimize() {
        return this.needOptimize;
    }

    public void setNeedOptimize(boolean z10) {
        this.needOptimize = z10;
    }

    public void setOptimizeItem(OptimizeItem optimizeItem2) {
        this.optimizeItem = optimizeItem2;
    }

    public void setOptimizeTime(int i10) {
        this.optimizeTime = i10;
    }

    public void setScanTime(int i10) {
        this.scanTime = i10;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
