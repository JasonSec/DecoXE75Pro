package com.tplink.tpm5.component.antivirus.avira.reposity.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class AntivirusSettingsResult implements Serializable {
    @SerializedName("intrusion_prevention")
    private boolean intrusionPrevention;
    @SerializedName("iot_protection")
    private boolean iotPrevention;
    @SerializedName("web_protection")
    private boolean webProtection;

    public AntivirusSettingsResult() {
    }

    public AntivirusSettingsResult(boolean z10, boolean z11, boolean z12) {
        this.webProtection = z10;
        this.intrusionPrevention = z11;
        this.iotPrevention = z12;
    }

    public boolean isIntrusionPrevention() {
        return this.intrusionPrevention;
    }

    public boolean isIotPrevention() {
        return this.iotPrevention;
    }

    public boolean isWebProtection() {
        return this.webProtection;
    }

    public void setIntrusionPrevention(boolean z10) {
        this.intrusionPrevention = z10;
    }

    public void setIotPrevention(boolean z10) {
        this.iotPrevention = z10;
    }

    public void setWebProtection(boolean z10) {
        this.webProtection = z10;
    }
}
