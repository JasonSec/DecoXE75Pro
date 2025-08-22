package com.tplink.apps.feature.smart.onboarding.bean.analysis;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.network.WirelessEncryption;

public class NetworkAttributesBean {
    @SerializedName("encryption_mode")
    @WirelessEncryption
    private String encryptionMode;
    @SerializedName("is_selected")
    private Boolean isSelected;
    @SerializedName("network_type")
    private String networkType;

    public NetworkAttributesBean(String str, String str2, Boolean bool) {
        this.networkType = str;
        this.encryptionMode = str2;
        this.isSelected = bool;
    }

    public String getEncryptionMode() {
        return this.encryptionMode;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public Boolean getSelected() {
        return this.isSelected;
    }

    public void setEncryptionMode(String str) {
        this.encryptionMode = str;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setSelected(Boolean bool) {
        this.isSelected = bool;
    }
}
