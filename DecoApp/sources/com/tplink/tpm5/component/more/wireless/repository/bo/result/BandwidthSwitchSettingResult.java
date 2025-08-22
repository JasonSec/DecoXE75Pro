package com.tplink.tpm5.component.more.wireless.repository.bo.result;

public class BandwidthSwitchSettingResult {
    private int countdown;

    public BandwidthSwitchSettingResult() {
    }

    public BandwidthSwitchSettingResult(int i10) {
        this.countdown = i10;
    }

    public int getCountdown() {
        return this.countdown;
    }

    public void setCountdown(int i10) {
        this.countdown = i10;
    }
}
