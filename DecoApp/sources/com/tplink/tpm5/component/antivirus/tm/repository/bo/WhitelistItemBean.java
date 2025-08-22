package com.tplink.tpm5.component.antivirus.tm.repository.bo;

public class WhitelistItemBean {
    private String website;

    public WhitelistItemBean() {
    }

    public WhitelistItemBean(String str) {
        this.website = str;
    }

    public String getWebsite() {
        return this.website;
    }

    public void setWebsite(String str) {
        this.website = str;
    }
}
