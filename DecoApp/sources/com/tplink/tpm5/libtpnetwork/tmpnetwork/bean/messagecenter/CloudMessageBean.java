package com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter;

import java.io.Serializable;

public class CloudMessageBean implements Serializable {
    private String content;
    private String messageId;
    private String messageType;
    private String subTitle;
    private String timestamp;
    private String title;

    public CloudMessageBean() {
    }

    public CloudMessageBean(String str, String str2, String str3) {
        this.messageId = str;
        this.messageType = str2;
        this.timestamp = str3;
    }

    public String getContent() {
        return this.content;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String getMessageType() {
        return this.messageType;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setMessageType(String str) {
        this.messageType = str;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
