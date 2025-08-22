package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class HomeCareOwnerAddResult {
    @SerializedName("owner_id")
    private String ownerId;

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
