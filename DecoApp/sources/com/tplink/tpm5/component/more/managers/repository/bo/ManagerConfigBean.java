package com.tplink.tpm5.component.more.managers.repository.bo;

import com.google.gson.annotations.SerializedName;

public class ManagerConfigBean implements Cloneable {
    @SerializedName("device_settings")
    private String deviceSettings;
    @SerializedName("homeshield_features")
    private String homeshieldFeatures;
    private String username;

    public ManagerConfigBean clone() {
        try {
            return (ManagerConfigBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getDeviceSettings() {
        return this.deviceSettings;
    }

    public String getHomeshieldFeatures() {
        return this.homeshieldFeatures;
    }

    public String getUsername() {
        return this.username;
    }

    public void setDeviceSettings(String str) {
        this.deviceSettings = str;
    }

    public void setHomeshieldFeatures(String str) {
        this.homeshieldFeatures = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
