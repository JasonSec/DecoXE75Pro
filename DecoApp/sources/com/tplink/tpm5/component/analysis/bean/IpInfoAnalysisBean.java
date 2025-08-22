package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;

public class IpInfoAnalysisBean {
    @SerializedName("dial_status")
    private String dialStatus;
    @SerializedName("dial_type")
    private String dialType;
    private Boolean enable;

    public IpInfoAnalysisBean() {
    }

    public IpInfoAnalysisBean(Boolean bool, String str, String str2) {
        this.enable = bool;
        if (Boolean.TRUE.equals(bool)) {
            this.dialStatus = str;
            this.dialType = str2;
        }
    }

    public IpInfoAnalysisBean(String str, String str2) {
        this.dialStatus = str;
        this.dialType = str2;
    }

    public String getDialStatus() {
        return this.dialStatus;
    }

    public String getDialType() {
        return this.dialType;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public void setDialStatus(String str) {
        this.dialStatus = str;
    }

    public void setDialType(String str) {
        this.dialType = str;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }
}
