package com.tplink.cloud.bean.account.result;

public class LoginV1Result {
    private String accountId;
    private String avatarUrl;
    private String countryCode;
    private String email;
    private int errorCode;
    private String errorMsg;
    private int failedAttempts;
    private int lockedMinutes;
    private String nickname;
    private String refreshToken;
    private String regTime;
    private int remainAttempts;
    private int riskDetected;
    private String token;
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

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public int getFailedAttempts() {
        return this.failedAttempts;
    }

    public int getLockedMinutes() {
        return this.lockedMinutes;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public String getRegTime() {
        return this.regTime;
    }

    public int getRemainAttempts() {
        return this.remainAttempts;
    }

    public int getRiskDetected() {
        return this.riskDetected;
    }

    public String getToken() {
        return this.token;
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

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setFailedAttempts(int i10) {
        this.failedAttempts = i10;
    }

    public void setLockedMinutes(int i10) {
        this.lockedMinutes = i10;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public void setRegTime(String str) {
        this.regTime = str;
    }

    public void setRemainAttempts(int i10) {
        this.remainAttempts = i10;
    }

    public void setRiskDetected(int i10) {
        this.riskDetected = i10;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
