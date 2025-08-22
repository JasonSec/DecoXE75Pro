package com.tplink.tpm5.component.more.wireless.repository.bo;

import java.io.Serializable;

public class WirelessBackhaulBean implements Serializable {
    private int channel;
    private transient long timestamp = System.currentTimeMillis();

    public int getChannel() {
        return this.channel;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setChannel(int i10) {
        this.channel = i10;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
