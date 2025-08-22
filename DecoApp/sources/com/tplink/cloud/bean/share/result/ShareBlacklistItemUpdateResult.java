package com.tplink.cloud.bean.share.result;

public class ShareBlacklistItemUpdateResult {
    private String cloudUserName;
    private int errorCode;

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }
}
