package com.tplink.tpm5.component.more.wireless.repository.bo.result;

public class BandwidthSwitchGetResult {
    private String status;

    public BandwidthSwitchGetResult() {
    }

    public BandwidthSwitchGetResult(String str) {
        this.status = str;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
