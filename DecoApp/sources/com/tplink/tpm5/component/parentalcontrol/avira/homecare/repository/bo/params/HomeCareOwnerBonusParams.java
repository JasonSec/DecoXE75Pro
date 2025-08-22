package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class HomeCareOwnerBonusParams {
    @SerializedName("owner_id")
    private String ownerId;
    private int time;

    public HomeCareOwnerBonusParams() {
    }

    public HomeCareOwnerBonusParams(String str, int i10) {
        this.ownerId = str;
        this.time = i10;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public int getTime() {
        return this.time;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setTime(int i10) {
        this.time = i10;
    }
}
