package com.tplink.cloud.bean.account.params;

public class CloudUserParams {
    private String cloudUserName;
    private boolean supportBindAccount;

    public CloudUserParams() {
    }

    public CloudUserParams(String str) {
        this.cloudUserName = str;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public boolean isSupportBindAccount() {
        return this.supportBindAccount;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setSupportBindAccount(boolean z10) {
        this.supportBindAccount = z10;
    }
}
