package com.tplink.tpm5.component.dashboard.bean;

import java.io.Serializable;

public class WebsiteAccessRequestBean implements Serializable {
    private String deviceId;
    private String filterCategory;
    private String ownerId;
    private String ownerName;
    private String website;

    public WebsiteAccessRequestBean() {
    }

    public WebsiteAccessRequestBean(String str, String str2, String str3, String str4, String str5) {
        this.deviceId = str;
        this.ownerId = str2;
        this.ownerName = str3;
        this.filterCategory = str4;
        this.website = str5;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getFilterCategory() {
        return this.filterCategory;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public String getWebsite() {
        return this.website;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setFilterCategory(String str) {
        this.filterCategory = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setOwnerName(String str) {
        this.ownerName = str;
    }

    public void setWebsite(String str) {
        this.website = str;
    }
}
