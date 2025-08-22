package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class InsightTimeUsageResult {
    @SerializedName("max_online_time")
    private int maxOnlineTime;
    @SerializedName("online_time")
    private int onlineTime;

    public int getMaxOnlineTime() {
        return this.maxOnlineTime;
    }

    public int getOnlineTime() {
        return this.onlineTime;
    }

    public void setMaxOnlineTime(int i10) {
        this.maxOnlineTime = i10;
    }

    public void setOnlineTime(int i10) {
        this.onlineTime = i10;
    }
}
