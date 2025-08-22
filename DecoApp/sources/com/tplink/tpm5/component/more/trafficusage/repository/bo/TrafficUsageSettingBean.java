package com.tplink.tpm5.component.more.trafficusage.repository.bo;

public class TrafficUsageSettingBean {
    private boolean enable;

    public TrafficUsageSettingBean() {
    }

    public TrafficUsageSettingBean(boolean z10) {
        this.enable = z10;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }
}
