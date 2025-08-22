package com.tplink.tpm5.component.more.internetbackup.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;

public class HotspotScanInfoBean {
    @SerializedName("is_encrypted")
    private boolean isEncrypted;
    @SerializedName("signal_level")
    private int signalLevel;
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid;

    public int getSignalLevel() {
        return this.signalLevel;
    }

    public String getSsid() {
        return this.ssid;
    }

    public boolean isEncrypted() {
        return this.isEncrypted;
    }

    public void setEncrypted(boolean z10) {
        this.isEncrypted = z10;
    }

    public void setSignalLevel(int i10) {
        this.signalLevel = i10;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
