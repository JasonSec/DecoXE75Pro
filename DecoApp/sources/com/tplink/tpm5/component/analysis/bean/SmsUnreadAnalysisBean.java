package com.tplink.tpm5.component.analysis.bean;

import rd.b;

public class SmsUnreadAnalysisBean {
    private int unreadMessages;

    public SmsUnreadAnalysisBean(int i10) {
        this.unreadMessages = i10;
    }

    public int getUnreadMessages() {
        return this.unreadMessages;
    }

    public void setUnreadMessages(int i10) {
        this.unreadMessages = i10;
    }

    public String toString() {
        return b.a().z(this);
    }
}
