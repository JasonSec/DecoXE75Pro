package com.tplink.tpm5.component.more.wireless.repository.bo;

import java.io.Serializable;

public class WirelessFFSBean implements Serializable {
    private Boolean enable;
    private transient long timestamp = System.currentTimeMillis();

    public WirelessFFSBean() {
    }

    public WirelessFFSBean(boolean z10) {
        this.enable = Boolean.valueOf(z10);
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public boolean isEnable() {
        return Boolean.TRUE.equals(this.enable);
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
