package com.tplink.libtpinappmessaging.cloud.nbu.bean.iam;

public class DiscoverEntranceResult {
    private String discoveryUrl;
    private boolean entranceEnable;
    private boolean hasNewMessage;
    private long lastShowTime;
    private int newMessageCount;
    private Boolean testUser;

    public String getDiscoveryUrl() {
        return this.discoveryUrl;
    }

    public long getLastShowTime() {
        return this.lastShowTime;
    }

    public int getNewMessageCount() {
        return this.newMessageCount;
    }

    public Boolean getTestUser() {
        return this.testUser;
    }

    public boolean isEntranceEnable() {
        return this.entranceEnable;
    }

    public boolean isHasNewMessage() {
        return this.hasNewMessage;
    }

    public void setDiscoveryUrl(String str) {
        this.discoveryUrl = str;
    }

    public void setEntranceEnable(boolean z10) {
        this.entranceEnable = z10;
    }

    public void setHasNewMessage(boolean z10) {
        this.hasNewMessage = z10;
    }

    public void setLastShowTime(long j10) {
        this.lastShowTime = j10;
    }

    public void setNewMessageCount(int i10) {
        this.newMessageCount = i10;
    }

    public void setTestUser(Boolean bool) {
        this.testUser = bool;
    }
}
