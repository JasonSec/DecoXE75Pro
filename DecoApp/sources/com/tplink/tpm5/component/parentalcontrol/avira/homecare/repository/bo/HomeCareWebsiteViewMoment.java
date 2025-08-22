package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo;

import com.google.gson.annotations.SerializedName;

public class HomeCareWebsiteViewMoment {
    @SerializedName("access_timestamp")
    private long timestampWhenAccess;
    private String website;

    public long getTimestampWhenAccess() {
        return this.timestampWhenAccess;
    }

    public String getWebsite() {
        return this.website;
    }

    public void setTimestampWhenAccess(long j10) {
        this.timestampWhenAccess = j10;
    }

    public void setWebsite(String str) {
        this.website = str;
    }
}
