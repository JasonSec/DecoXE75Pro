package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class HomeCareInsightLocalDataParams {
    private String date;
    @SerializedName("owner_id")
    private String ownerId;

    public HomeCareInsightLocalDataParams() {
    }

    public HomeCareInsightLocalDataParams(String str, String str2) {
        this.ownerId = str;
        this.date = str2;
    }

    public String getDate() {
        return this.date;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }
}
