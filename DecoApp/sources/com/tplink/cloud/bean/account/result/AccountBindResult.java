package com.tplink.cloud.bean.account.result;

public class AccountBindResult {
    private String email;
    private String mobile;
    private String registerType;

    public AccountBindResult() {
    }

    public AccountBindResult(String str, String str2, String str3) {
        this.email = str;
        this.mobile = str2;
        this.registerType = str3;
    }

    public String getEmail() {
        return this.email;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getRegisterType() {
        return this.registerType;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setRegisterType(String str) {
        this.registerType = str;
    }
}
