package com.tplink.tpm5.component.more.internetbackup.repository.bo.results;

import com.google.gson.annotations.SerializedName;

public class HotspotInternetTestStartResult {
    @SerializedName("connect_time")
    private int connectTime;

    public int getConnectTime() {
        return this.connectTime;
    }

    public void setConnectTime(int i10) {
        this.connectTime = i10;
    }
}
