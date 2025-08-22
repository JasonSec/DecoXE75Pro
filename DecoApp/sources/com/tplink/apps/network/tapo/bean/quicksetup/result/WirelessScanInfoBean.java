package com.tplink.apps.network.tapo.bean.quicksetup.result;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.io.Serializable;

public class WirelessScanInfoBean implements Serializable {
    @SerializedName("key_type")
    private String keyType;
    @SerializedName("signal_level")
    private int signalLevel;
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid;

    public String getKeyType() {
        return this.keyType;
    }

    public int getSignalLevel() {
        return this.signalLevel;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setKeyType(String str) {
        this.keyType = str;
    }

    public void setSignalLevel(int i10) {
        this.signalLevel = i10;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
