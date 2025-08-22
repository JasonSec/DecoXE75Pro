package com.tplink.cloud.bean.account.result;

public class CloudUserResult {
    private String accountId;
    private String avatarUrl;
    private String countryCode;
    private String email;
    private String mobile;
    private String nickname;
    private String regTime;
    private String registerType;
    private int riskDetected;
    private String username;

    public String getAccountId() {
        return this.accountId;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getEmail() {
        return this.email;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getRegTime() {
        return this.regTime;
    }

    public String getRegisterType() {
        return this.registerType;
    }

    public int getRiskDetected() {
        return this.riskDetected;
    }

    public String getUsername() {
        return this.username;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setRegTime(String str) {
        this.regTime = str;
    }

    public void setRegisterType(String str) {
        this.registerType = str;
    }

    public void setRiskDetected(int i10) {
        this.riskDetected = i10;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
