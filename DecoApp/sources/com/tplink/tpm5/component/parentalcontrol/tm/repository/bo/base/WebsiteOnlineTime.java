package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base;

import com.google.gson.annotations.SerializedName;

public class WebsiteOnlineTime {
    @SerializedName("spend_online")
    private int onlineTime;
    private String website;

    public int getOnlineTime() {
        return this.onlineTime;
    }

    public String getWebsite() {
        return this.website;
    }

    public void setOnlineTime(int i10) {
        this.onlineTime = i10;
    }

    public void setWebsite(String str) {
        this.website = str;
    }
}
