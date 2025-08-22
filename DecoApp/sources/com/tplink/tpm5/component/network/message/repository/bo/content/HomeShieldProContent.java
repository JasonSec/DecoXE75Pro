package com.tplink.tpm5.component.network.message.repository.bo.content;

import java.io.Serializable;

public class HomeShieldProContent implements Serializable {
    private static final long serialVersionUID = 3309658401971917528L;
    private String msgType;
    private String productGroup;

    public HomeShieldProContent() {
    }

    public HomeShieldProContent(String str, String str2) {
        this.msgType = str;
        this.productGroup = str2;
    }

    public String getMsgType() {
        return this.msgType;
    }

    public String getProductGroup() {
        return this.productGroup;
    }

    public void setMsgType(String str) {
        this.msgType = str;
    }

    public void setProductGroup(String str) {
        this.productGroup = str;
    }
}
