package com.tplink.tpm5.component.more.afc.repository.bo;

import com.google.gson.annotations.SerializedName;

public class AfcDeviceInfoBean {
    @SerializedName("afc_state")
    private int afcState;
    private int channel;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("power_improve")
    private int powerImprove;
    private long timestamp;

    public int getAfcState() {
        return this.afcState;
    }

    public int getChannel() {
        return this.channel;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getPowerImprove() {
        return this.powerImprove;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setAfcState(int i10) {
        this.afcState = i10;
    }

    public void setChannel(int i10) {
        this.channel = i10;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setPowerImprove(int i10) {
        this.powerImprove = i10;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
