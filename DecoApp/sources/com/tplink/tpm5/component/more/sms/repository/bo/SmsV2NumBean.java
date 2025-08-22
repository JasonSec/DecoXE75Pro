package com.tplink.tpm5.component.more.sms.repository.bo;

import com.google.gson.annotations.SerializedName;

public class SmsV2NumBean {
    @SerializedName("has_unread_msg")
    private boolean hasUnreadMsg;
    @SerializedName("msg_info")
    private SmsV2Bean msgInfo;
    @SerializedName("phone_num")
    private String phoneNum;

    public SmsV2NumBean() {
    }

    public SmsV2NumBean(String str, SmsV2Bean smsV2Bean, boolean z10) {
        this.phoneNum = str;
        this.msgInfo = smsV2Bean;
        this.hasUnreadMsg = z10;
    }

    public SmsV2Bean getMsgInfo() {
        return this.msgInfo;
    }

    public String getPhoneNum() {
        return this.phoneNum;
    }

    public boolean isHasUnreadMsg() {
        return this.hasUnreadMsg;
    }

    public void setHasUnreadMsg(boolean z10) {
        this.hasUnreadMsg = z10;
    }

    public void setMsgInfo(SmsV2Bean smsV2Bean) {
        this.msgInfo = smsV2Bean;
    }

    public void setPhoneNum(String str) {
        this.phoneNum = str;
    }
}
