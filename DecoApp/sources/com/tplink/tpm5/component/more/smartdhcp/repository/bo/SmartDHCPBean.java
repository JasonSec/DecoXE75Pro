package com.tplink.tpm5.component.more.smartdhcp.repository.bo;

import java.io.Serializable;

public class SmartDHCPBean implements Serializable {
    private boolean enable;
    private transient long timestamp = System.currentTimeMillis();

    public SmartDHCPBean() {
    }

    public SmartDHCPBean(boolean z10) {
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
