package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class OwnerObtainParams {
    @SerializedName("owner_id")
    private String ownerId;

    public OwnerObtainParams() {
    }

    public OwnerObtainParams(String str) {
        this.ownerId = str;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
