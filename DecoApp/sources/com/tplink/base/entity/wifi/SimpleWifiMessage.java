package com.tplink.base.entity.wifi;

import java.io.Serializable;

public class SimpleWifiMessage implements Serializable {
    private String bssid;
    private String password;
    private String ssid;

    public String getBssid() {
        return this.bssid;
    }

    public String getPassword() {
        return this.password;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setBssid(String str) {
        this.bssid = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
