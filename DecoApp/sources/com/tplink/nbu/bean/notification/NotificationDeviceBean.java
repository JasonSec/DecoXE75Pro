package com.tplink.nbu.bean.notification;

import java.util.List;

public class NotificationDeviceBean extends NotificationFeatureListResult {
    private String deviceId;
    private String fwVer;
    private String hwId;
    private String oemId;

    public NotificationDeviceBean() {
    }

    public NotificationDeviceBean(String str, String str2, String str3, String str4) {
        this.deviceId = str;
        this.fwVer = str2;
        this.hwId = str3;
        this.oemId = str4;
    }

    public NotificationDeviceBean(String str, String str2, String str3, String str4, List<NotificationFeatureResult> list) {
        super(list);
        this.deviceId = str;
        this.fwVer = str2;
        this.hwId = str3;
        this.oemId = str4;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getFwVer() {
        return this.fwVer;
    }

    public String getHwId() {
        return this.hwId;
    }

    public String getOemId() {
        return this.oemId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setFwVer(String str) {
        this.fwVer = str;
    }

    public void setHwId(String str) {
        this.hwId = str;
    }

    public void setOemId(String str) {
        this.oemId = str;
    }
}
