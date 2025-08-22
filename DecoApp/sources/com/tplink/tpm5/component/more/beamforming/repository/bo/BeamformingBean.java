package com.tplink.tpm5.component.more.beamforming.repository.bo;

import java.io.Serializable;

public class BeamformingBean implements Serializable {
    private boolean enable = true;
    private transient long timestamp = System.currentTimeMillis();

    public BeamformingBean() {
    }

    public BeamformingBean(boolean z10) {
        this.enable = z10;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
