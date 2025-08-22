package com.tplink.cloud.bean.account.params;

public class LoginParams {
    private String appType;
    private String appVersion;
    private String cloudPassword;
    private String cloudUserName;
    private String platform;
    private boolean refreshTokenNeeded;
    private String terminalUUID;

    public String getAppType() {
        return this.appType;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getCloudPassword() {
        return this.cloudPassword;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getTerminalUUID() {
        return this.terminalUUID;
    }

    public boolean isRefreshTokenNeeded() {
        return this.refreshTokenNeeded;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setCloudPassword(String str) {
        this.cloudPassword = str;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public void setRefreshTokenNeeded(boolean z10) {
        this.refreshTokenNeeded = z10;
    }

    public void setTerminalUUID(String str) {
        this.terminalUUID = str;
    }
}
