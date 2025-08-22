package com.tplink.tpm5.component.more.sms.repository.bo;

import com.google.gson.annotations.SerializedName;

public class SmsOverviewResult {
    @SerializedName("unread_messages")
    private int unreadMessages;

    public SmsOverviewResult() {
    }

    public SmsOverviewResult(int i10) {
        this.unreadMessages = i10;
    }

    public int getUnreadMessages() {
        return this.unreadMessages;
    }

    public void setSmsRead() {
        this.unreadMessages--;
    }

    public void setUnreadMessages(int i10) {
        this.unreadMessages = i10;
    }
}
