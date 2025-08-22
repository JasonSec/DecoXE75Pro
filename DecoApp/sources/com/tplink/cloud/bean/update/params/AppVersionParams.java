package com.tplink.cloud.bean.update.params;

public class AppVersionParams {
    private String appPackageName;
    private String locale;
    private String platform;

    public AppVersionParams() {
    }

    public AppVersionParams(String str, String str2, String str3) {
        this.appPackageName = str;
        this.platform = str2;
        this.locale = str3;
    }

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public String getLocale() {
        return this.locale;
    }

    public String getPlatform() {
        return this.platform;
    }

    public void setAppPackageName(String str) {
        this.appPackageName = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }
}
