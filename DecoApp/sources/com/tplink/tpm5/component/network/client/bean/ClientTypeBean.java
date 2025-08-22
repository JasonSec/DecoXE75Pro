package com.tplink.tpm5.component.network.client.bean;

import java.io.Serializable;

public class ClientTypeBean implements Serializable {
    private String clientType;
    private boolean isSelect;

    public String getClientType() {
        return this.clientType;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setSelect(boolean z10) {
        this.isSelect = z10;
    }
}
