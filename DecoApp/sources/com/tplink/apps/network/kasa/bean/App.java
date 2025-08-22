package com.tplink.apps.network.kasa.bean;

import android.text.TextUtils;

public class App {
    private String appClientId;
    private String appName;
    private String appPackageName;
    private String appType;
    private String appVersion;
    private String lastAppVersion;

    public App clone() {
        return new App().mergeFrom(this);
    }

    public String getAppClientId() {
        return this.appClientId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getAppPackageName() {
        return this.appPackageName;
    }

    public String getAppType() {
        return this.appType;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getLastAppVersion() {
        return this.lastAppVersion;
    }

    public App mergeFrom(App app) {
        String str = app.appName;
        if (str != null) {
            setAppName(str);
        }
        String str2 = app.appType;
        if (str2 != null) {
            setAppType(str2);
        }
        String str3 = app.appVersion;
        if (str3 != null) {
            setAppVersion(str3);
        }
        String str4 = app.appPackageName;
        if (str4 != null) {
            setAppPackageName(str4);
        }
        if (app.appClientId != null) {
            setAppClientId(app.getAppClientId());
        }
        if (app.lastAppVersion != null) {
            setLastAppVersion(app.getLastAppVersion());
        }
        return this;
    }

    public void setAppClientId(String str) {
        this.appClientId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppPackageName(String str) {
        this.appPackageName = str;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setLastAppVersion(String str) {
        this.lastAppVersion = str;
    }

    public String toString() {
        if (!TextUtils.isEmpty(getAppName())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("appName : ");
            sb2.append(getAppName());
        }
        if (!TextUtils.isEmpty(getAppType())) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(",appType : ");
            sb3.append(getAppType());
        }
        if (!TextUtils.isEmpty(getAppVersion())) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(",appVersion : ");
            sb4.append(getAppVersion());
        }
        if (!TextUtils.isEmpty(getAppPackageName())) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(",appPackageName : ");
            sb5.append(getAppPackageName());
        }
        if (!TextUtils.isEmpty(getAppClientId())) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(", appClientId :");
            sb6.append(getAppClientId());
        }
        if (!TextUtils.isEmpty(getLastAppVersion())) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(", lastAppVersion :");
            sb7.append(getLastAppVersion());
        }
        return super.toString();
    }
}
