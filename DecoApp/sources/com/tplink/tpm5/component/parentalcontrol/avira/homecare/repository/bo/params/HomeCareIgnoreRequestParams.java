package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class HomeCareIgnoreRequestParams {
    @SerializedName("owner_id")
    private String ownerId;
    @SerializedName("type")
    private String requestType;

    public HomeCareIgnoreRequestParams() {
    }

    public HomeCareIgnoreRequestParams(String str, String str2) {
        this.ownerId = str;
        this.requestType = str2;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getRequestType() {
        return this.requestType;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setRequestType(String str) {
        this.requestType = str;
    }
}
