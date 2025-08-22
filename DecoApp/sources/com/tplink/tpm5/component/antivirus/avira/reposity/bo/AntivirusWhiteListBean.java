package com.tplink.tpm5.component.antivirus.avira.reposity.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class AntivirusWhiteListBean implements Serializable {
    @SerializedName("intrusion_prevention")
    private List<AllowedClientBean> intrusionPrevention;
    @SerializedName("iot_protection")
    private List<AllowedClientBean> iotProtection;
    @SerializedName("web_protection")
    private List<AllowedClientBean> webProtection;

    public List<AllowedClientBean> getIntrusionPrevention() {
        return this.intrusionPrevention;
    }

    public List<AllowedClientBean> getIotProtection() {
        return this.iotProtection;
    }

    public List<AllowedClientBean> getWebProtection() {
        return this.webProtection;
    }

    public void setIntrusionPrevention(List<AllowedClientBean> list) {
        this.intrusionPrevention = list;
    }

    public void setIotProtection(List<AllowedClientBean> list) {
        this.iotProtection = list;
    }

    public void setWebProtection(List<AllowedClientBean> list) {
        this.webProtection = list;
    }
}
