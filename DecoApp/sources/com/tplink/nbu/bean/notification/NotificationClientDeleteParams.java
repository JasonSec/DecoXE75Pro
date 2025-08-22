package com.tplink.nbu.bean.notification;

public class NotificationClientDeleteParams {
    private String appType;
    private String clientId;
    private String deviceId;
    private int notificationType;
    private String token;

    public NotificationClientDeleteParams() {
    }

    public NotificationClientDeleteParams(String str, String str2, String str3, String str4) {
        this.deviceId = str;
        this.token = str2;
        this.appType = str3;
        this.clientId = str4;
        this.notificationType = 2;
    }

    public String getAppType() {
        return this.appType;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getNotificationType() {
        return this.notificationType;
    }

    public String getToken() {
        return this.token;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setNotificationType(int i10) {
        this.notificationType = i10;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
