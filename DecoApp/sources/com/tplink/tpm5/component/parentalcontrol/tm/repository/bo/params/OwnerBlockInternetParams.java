package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class OwnerBlockInternetParams {
    @SerializedName("internet_blocked")
    private boolean isInternetBlock;
    @SerializedName("owner_id")
    private String ownerId;

    public OwnerBlockInternetParams() {
    }

    public OwnerBlockInternetParams(String str, boolean z10) {
        this.ownerId = str;
        this.isInternetBlock = z10;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public boolean isInternetBlock() {
        return this.isInternetBlock;
    }

    public void setInternetBlock(boolean z10) {
        this.isInternetBlock = z10;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
