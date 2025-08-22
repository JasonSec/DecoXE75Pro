package com.tplink.cloud.bean.account.params;

public class AppConfigInfoParams extends CloudUserParams {
    private String appType;

    public AppConfigInfoParams() {
    }

    public AppConfigInfoParams(String str, String str2) {
        super(str);
        this.appType = str2;
    }

    public String getAppType() {
        return this.appType;
    }

    public void setAppType(String str) {
        this.appType = str;
    }
}
