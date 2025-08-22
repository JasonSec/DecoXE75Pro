package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class HomeCareHistoryParams {
    @SerializedName("owner_id")
    private String ownerId;

    public HomeCareHistoryParams() {
    }

    public HomeCareHistoryParams(String str) {
        this.ownerId = str;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
