package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class InsightTimeUsageParams {
    @SerializedName("owner_id")
    private String ownerId;

    public InsightTimeUsageParams() {
    }

    public InsightTimeUsageParams(String str) {
        this.ownerId = str;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
