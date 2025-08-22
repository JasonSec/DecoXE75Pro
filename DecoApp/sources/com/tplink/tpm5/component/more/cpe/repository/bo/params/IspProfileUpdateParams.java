package com.tplink.tpm5.component.more.cpe.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class IspProfileUpdateParams {
    @SerializedName("auto_update")
    private boolean autoUpdate;
    @SerializedName("isp_profile")
    private String ispProfile;

    public IspProfileUpdateParams() {
    }

    public IspProfileUpdateParams(boolean z10, String str) {
        this.autoUpdate = z10;
        this.ispProfile = str;
    }

    public String getIspProfile() {
        return this.ispProfile;
    }

    public boolean isAutoUpdate() {
        return this.autoUpdate;
    }

    public void setAutoUpdate(boolean z10) {
        this.autoUpdate = z10;
    }

    public void setIspProfile(String str) {
        this.ispProfile = str;
    }
}
