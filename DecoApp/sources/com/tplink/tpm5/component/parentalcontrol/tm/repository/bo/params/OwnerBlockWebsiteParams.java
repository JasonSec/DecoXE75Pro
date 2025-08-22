package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class OwnerBlockWebsiteParams {
    @SerializedName("owner_id")
    private String ownerId;
    private String website;

    public OwnerBlockWebsiteParams() {
    }

    public OwnerBlockWebsiteParams(String str, String str2) {
        this.ownerId = str;
        this.website = str2;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getWebsite() {
        return this.website;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setWebsite(String str) {
        this.website = str;
    }
}
