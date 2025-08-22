package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import rd.b;

public class WirelessModifyAnalysisBean {
    private List<String> band;
    @SerializedName("device_model")
    private String deviceModel;
    private Boolean enable;
    @SerializedName("enable_hide_ssid")
    private Boolean hideSSid;
    @SerializedName("encryption_mode")
    private String mode;
    private Boolean password;
    @SerializedName("password_strength")
    private String passwordStrength;
    private SaveResultType saveResult;
    private Boolean ssid;
    private String status;

    public WirelessModifyAnalysisBean() {
    }

    public WirelessModifyAnalysisBean(boolean z10, boolean z11, boolean z12, String str, List<String> list, SaveResultType saveResultType) {
        this.ssid = Boolean.valueOf(z10);
        this.password = Boolean.valueOf(z11);
        this.hideSSid = Boolean.valueOf(z12);
        this.mode = str;
        this.band = list;
        this.saveResult = saveResultType;
    }

    public List<String> getBand() {
        return this.band;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public String getMode() {
        return this.mode;
    }

    public String getPasswordStrength() {
        return this.passwordStrength;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public String getStatus() {
        return this.status;
    }

    public Boolean isHideSSid() {
        return this.hideSSid;
    }

    public Boolean isPassword() {
        return this.password;
    }

    public Boolean isSsid() {
        return this.ssid;
    }

    public void setBand(List<String> list) {
        this.band = list;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setHideSSid(boolean z10) {
        this.hideSSid = Boolean.valueOf(z10);
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setPassword(boolean z10) {
        this.password = Boolean.valueOf(z10);
    }

    public void setPasswordStrength(String str) {
        this.passwordStrength = str;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public void setSsid(boolean z10) {
        this.ssid = Boolean.valueOf(z10);
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
