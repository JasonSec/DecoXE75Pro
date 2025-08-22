package com.tplink.apps.feature.smart.onboarding.bean;

import android.net.wifi.ScanResult;
import java.io.Serializable;

public class IotDeviceScanInfoBean implements Serializable {
    private String bssid;
    private int level;
    private String ssid;

    public IotDeviceScanInfoBean(ScanResult scanResult) {
        this.ssid = scanResult.SSID;
        this.bssid = scanResult.BSSID;
        this.level = scanResult.level;
    }

    public String getBssid() {
        return this.bssid;
    }

    public int getLevel() {
        return this.level;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setBssid(String str) {
        this.bssid = str;
    }

    public void setLevel(int i10) {
        this.level = i10;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
