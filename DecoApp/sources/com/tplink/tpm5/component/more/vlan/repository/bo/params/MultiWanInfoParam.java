package com.tplink.tpm5.component.more.vlan.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class MultiWanInfoParam {
    private boolean enable;
    @SerializedName("profile_id")
    private String profileId;

    public MultiWanInfoParam() {
    }

    public MultiWanInfoParam(boolean z10, String str) {
        this.enable = z10;
        this.profileId = str;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setProfileId(String str) {
        this.profileId = str;
    }
}
