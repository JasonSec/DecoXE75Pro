package com.tplink.tpm5.component.more.cpe.repository.bo.results;

import com.google.gson.annotations.SerializedName;

public class CpeProfileAddResult {
    @SerializedName("profile_id")
    private int profileId;

    public int getProfileId() {
        return this.profileId;
    }

    public void setProfileId(int i10) {
        this.profileId = i10;
    }
}
