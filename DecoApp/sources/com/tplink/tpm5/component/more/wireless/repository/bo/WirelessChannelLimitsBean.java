package com.tplink.tpm5.component.more.wireless.repository.bo;

import java.io.Serializable;

public class WirelessChannelLimitsBean implements Serializable {
    private boolean enable;

    public WirelessChannelLimitsBean() {
    }

    public WirelessChannelLimitsBean(boolean z10) {
        this.enable = z10;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }
}
