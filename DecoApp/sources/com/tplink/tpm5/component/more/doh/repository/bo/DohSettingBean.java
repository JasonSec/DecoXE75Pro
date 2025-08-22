package com.tplink.tpm5.component.more.doh.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class DohSettingBean implements Serializable {
    private DohConfigBean config;
    private boolean enable;
    @SerializedName("support_doh_url")
    private Boolean supportDohUrl;
    @SerializedName("unavailable_server")
    private List<String> unavailableServer;

    public DohSettingBean() {
    }

    public DohSettingBean(DohConfigBean dohConfigBean) {
        this.config = dohConfigBean;
    }

    public DohSettingBean(boolean z10) {
        this.enable = z10;
    }

    public DohSettingBean(boolean z10, DohConfigBean dohConfigBean) {
        this.enable = z10;
        this.config = dohConfigBean;
    }

    public DohConfigBean getConfig() {
        return this.config;
    }

    public List<String> getUnavailableServer() {
        return this.unavailableServer;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public Boolean isSupportDohUrl() {
        return this.supportDohUrl;
    }

    public void setConfig(DohConfigBean dohConfigBean) {
        this.config = dohConfigBean;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setSupportDohUrl(boolean z10) {
        this.supportDohUrl = Boolean.valueOf(z10);
    }

    public void setUnavailableServer(List<String> list) {
        this.unavailableServer = list;
    }
}
