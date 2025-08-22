package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class OwnerAddResult {
    @SerializedName("owner_id")
    private String ownerId;

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
