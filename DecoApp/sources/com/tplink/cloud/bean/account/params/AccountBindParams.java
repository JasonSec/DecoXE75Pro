package com.tplink.cloud.bean.account.params;

public class AccountBindParams {
    private String accountId;
    private String appType;
    private boolean checkRegion;
    private String email;
    private String locale;
    private String mobile;
    private String terminalUUID;
    private String veriCode;

    public AccountBindParams() {
    }

    public AccountBindParams(String str, String str2, String str3, String str4, String str5, String str6, boolean z10) {
        this.accountId = str;
        this.email = str2;
        this.mobile = str3;
        this.veriCode = str4;
        this.appType = str5;
        this.terminalUUID = str6;
        this.checkRegion = z10;
    }

    public AccountBindParams(String str, String str2, String str3, String str4, String str5, boolean z10, String str6) {
        this.accountId = str;
        this.email = str2;
        this.mobile = str3;
        this.appType = str4;
        this.terminalUUID = str5;
        this.checkRegion = z10;
        this.locale = str6;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getAppType() {
        return this.appType;
    }

    public String getEmail() {
        return this.email;
    }

    public String getLocale() {
        return this.locale;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getTerminalUUID() {
        return this.terminalUUID;
    }

    public String getVeriCode() {
        return this.veriCode;
    }

    public boolean isCheckRegion() {
        return this.checkRegion;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setCheckRegion(boolean z10) {
        this.checkRegion = z10;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setTerminalUUID(String str) {
        this.terminalUUID = str;
    }

    public void setVeriCode(String str) {
        this.veriCode = str;
    }
}
