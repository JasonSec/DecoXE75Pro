package com.tplink.tpm5.component.network.message.repository.bo.content;

import java.io.Serializable;

public class WebsiteAccessCloudContent implements Serializable {
    private String content;
    private String filterCategory;
    private boolean isApproved;
    private boolean isProcessed;
    private String ownerId;
    private String ownerName;
    private String title;
    private String website;

    public WebsiteAccessCloudContent() {
    }

    public WebsiteAccessCloudContent(String str, String str2, String str3, String str4, String str5, String str6) {
        this.title = str;
        this.content = str2;
        this.ownerId = str3;
        this.ownerName = str4;
        this.filterCategory = str5;
        this.website = str6;
    }

    public String getContent() {
        return this.content;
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

    public String getTitle() {
        return this.title;
    }

    public String getWebsite() {
        return this.website;
    }

    public boolean isApproved() {
        return this.isApproved;
    }

    public boolean isProcessed() {
        return this.isProcessed;
    }

    public void setApproved(boolean z10) {
        this.isApproved = z10;
    }

    public void setContent(String str) {
        this.content = str;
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

    public void setProcessed(boolean z10) {
        this.isProcessed = z10;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setWebsite(String str) {
        this.website = str;
    }
}
