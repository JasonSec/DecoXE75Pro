package com.tplink.tpm5.component.network.message.bean;

import java.io.Serializable;

public class MessageListItem implements Comparable<MessageListItem>, Serializable {
    public CenterMessage centerMessage;
    public String recvTime;

    public MessageListItem() {
        this.centerMessage = null;
        this.recvTime = null;
    }

    public MessageListItem(CenterMessage centerMessage2, boolean z10) {
        this.recvTime = null;
        this.centerMessage = centerMessage2;
    }

    public MessageListItem(String str, CenterMessage centerMessage2) {
        this.recvTime = str;
        this.centerMessage = centerMessage2;
    }

    public int compareTo(MessageListItem messageListItem) {
        String str = this.recvTime;
        String str2 = messageListItem.recvTime;
        if (str == null) {
            str = "0";
        }
        if (str2 == null) {
            str2 = "0";
        }
        return str2.compareTo(str);
    }
}
