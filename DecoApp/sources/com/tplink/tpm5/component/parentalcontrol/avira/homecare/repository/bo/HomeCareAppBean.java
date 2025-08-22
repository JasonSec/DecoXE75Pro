package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo;

import com.google.gson.annotations.SerializedName;

public class HomeCareAppBean {
    @SerializedName("app_id")
    private int appId;
    @SerializedName("elapsed_time")
    private int elapsedTime;

    public HomeCareAppBean(int i10, int i11) {
        this.appId = i10;
        this.elapsedTime = i11;
    }

    public int getAppId() {
        return this.appId;
    }

    public int getElapsedTime() {
        return this.elapsedTime;
    }

    public void setAppId(int i10) {
        this.appId = i10;
    }

    public void setElapsedTime(int i10) {
        this.elapsedTime = i10;
    }
}
