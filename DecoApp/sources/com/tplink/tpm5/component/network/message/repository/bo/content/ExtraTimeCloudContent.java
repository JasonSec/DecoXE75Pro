package com.tplink.tpm5.component.network.message.repository.bo.content;

import java.io.Serializable;

public class ExtraTimeCloudContent implements Serializable {
    private String content;
    private int extraTime;
    private boolean isApproved;
    private boolean isProcessed;
    private String ownerId;
    private String ownerName;
    private String title;
    private String todayOnlineTime;

    public ExtraTimeCloudContent() {
    }

    public ExtraTimeCloudContent(String str, String str2, String str3, String str4, String str5) {
        this.title = str;
        this.content = str2;
        this.ownerId = str3;
        this.ownerName = str4;
        this.todayOnlineTime = str5;
    }

    public String getContent() {
        return this.content;
    }

    public int getExtraTime() {
        return this.extraTime;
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

    public String getTodayOnlineTime() {
        return this.todayOnlineTime;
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

    public void setExtraTime(int i10) {
        this.extraTime = i10;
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

    public void setTodayOnlineTime(String str) {
        this.todayOnlineTime = str;
    }
}
