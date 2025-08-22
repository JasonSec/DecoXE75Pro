package com.tplink.tpm5.component.more.antenas.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class AntennaSwitchBean {
    private boolean enable;
    @SerializedName("is_enhanced")
    private boolean isEnhanced;
    @SerializedName("only_support_5g")
    private boolean onlySupport5g;
    @SerializedName("reboot_devices")
    private List<String> rebootDevices;
    @SerializedName("support_5g_band")
    private List<String> support5gBand;

    public AntennaSwitchBean() {
    }

    public AntennaSwitchBean(boolean z10) {
        this.enable = z10;
    }

    public List<String> getRebootDevices() {
        return this.rebootDevices;
    }

    public List<String> getSupport5gBand() {
        return this.support5gBand;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isEnhanced() {
        return this.isEnhanced;
    }

    public boolean isOnlySupport5g() {
        return this.onlySupport5g;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setEnhanced(boolean z10) {
        this.isEnhanced = z10;
    }

    public void setOnlySupport5g(boolean z10) {
        this.onlySupport5g = z10;
    }

    public void setRebootDevices(List<String> list) {
        this.rebootDevices = list;
    }

    public void setSupport5gBand(List<String> list) {
        this.support5gBand = list;
    }
}
