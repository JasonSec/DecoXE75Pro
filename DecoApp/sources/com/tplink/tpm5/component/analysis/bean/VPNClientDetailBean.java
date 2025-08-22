package com.tplink.tpm5.component.analysis.bean;

public class VPNClientDetailBean {
    private String type;

    public VPNClientDetailBean(String str) {
        this.type = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }
}
