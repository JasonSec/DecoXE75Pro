package com.tplink.apps.network.tapo.bean.quicksetup.result;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class QuickSetupComponentExtraInfoBean implements Serializable {
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("device_type")
    private String deviceType;
    @SerializedName("is_klap")
    private boolean klap;

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public boolean isKlap() {
        return this.klap;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setKlap(boolean z10) {
        this.klap = z10;
    }
}
