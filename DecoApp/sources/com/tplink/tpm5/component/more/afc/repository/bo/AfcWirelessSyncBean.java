package com.tplink.tpm5.component.more.afc.repository.bo;

import com.google.gson.annotations.SerializedName;

public class AfcWirelessSyncBean {
    @SerializedName("network_effect")
    private boolean networkEffect;
    @SerializedName("sync_afc_status")
    private String syncStatus;

    public String getSyncStatus() {
        return this.syncStatus;
    }

    public boolean isNetworkEffect() {
        return this.networkEffect;
    }

    public void setNetworkEffect(boolean z10) {
        this.networkEffect = z10;
    }

    public void setSyncStatus(String str) {
        this.syncStatus = str;
    }
}
