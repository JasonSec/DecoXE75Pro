package com.tplink.tpm5.component.more.bandwidthenhance.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class BandwidthEnhanceBean implements Serializable {
    @SerializedName("enable_ht160")
    private boolean enableHt160 = false;
    private transient long timestamp = System.currentTimeMillis();

    public BandwidthEnhanceBean() {
    }

    public BandwidthEnhanceBean(boolean z10) {
        this.enableHt160 = z10;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public boolean isEnableHt160() {
        return this.enableHt160;
    }

    public void setEnableHt160(boolean z10) {
        this.enableHt160 = z10;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
