package com.tplink.cloud.bean.account.params;

public class CloudUserEmailParams {
    private String email;
    private String locale;

    public CloudUserEmailParams() {
    }

    public CloudUserEmailParams(String str, String str2) {
        this.email = str;
        this.locale = str2;
    }

    public String getEmail() {
        return this.email;
    }

    public String getLocale() {
        return this.locale;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }
}
