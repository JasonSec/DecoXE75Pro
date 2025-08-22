package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class SubscriptionMsgContent implements Serializable {
    private String content;
    private String msgType;
    private String nbuMsgType;
    private String productGroup;
    @SerializedName("msgId")
    private String pushMsgId;
    private long time;
    private String title;

    public String getContent() {
        return this.content;
    }

    public String getMsgType() {
        return this.msgType;
    }

    public String getNbuMsgType() {
        return this.nbuMsgType;
    }

    public String getProductGroup() {
        return this.productGroup;
    }

    public String getPushMsgId() {
        return this.pushMsgId;
    }

    public long getTime() {
        return this.time;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setMsgType(String str) {
        this.msgType = str;
    }

    public void setNbuMsgType(String str) {
        this.nbuMsgType = str;
    }

    public void setProductGroup(String str) {
        this.productGroup = str;
    }

    public void setPushMsgId(String str) {
        this.pushMsgId = str;
    }

    public void setTime(long j10) {
        this.time = j10;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
