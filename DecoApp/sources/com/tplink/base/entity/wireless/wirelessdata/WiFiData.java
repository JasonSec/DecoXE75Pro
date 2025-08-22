package com.tplink.base.entity.wireless.wirelessdata;

import java.io.Serializable;

public class WiFiData implements Serializable {
    private String bssid;
    private int channel;
    private String dns;
    private String frequency;
    private String gateway;

    /* renamed from: ip  reason: collision with root package name */
    private String f45021ip;
    private int linkSpeed;
    private int rssi;
    private String ssid;

    public WiFiData() {
    }

    public WiFiData(String str, String str2, int i10, String str3, int i11, int i12, String str4, String str5, String str6) {
        this.ssid = str;
        this.bssid = str2;
        this.rssi = i10;
        this.f45021ip = str3;
        this.channel = i11;
        this.linkSpeed = i12;
        this.gateway = str4;
        this.dns = str5;
        this.frequency = str6;
    }

    public String getBssid() {
        return this.bssid;
    }

    public int getChannel() {
        return this.channel;
    }

    public String getDns() {
        return this.dns;
    }

    public String getFrequency() {
        return this.frequency;
    }

    public String getGateway() {
        return this.gateway;
    }

    public String getIp() {
        return this.f45021ip;
    }

    public int getLinkSpeed() {
        return this.linkSpeed;
    }

    public int getRssi() {
        return this.rssi;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setBssid(String str) {
        this.bssid = str;
    }

    public void setChannel(int i10) {
        this.channel = i10;
    }

    public void setDns(String str) {
        this.dns = str;
    }

    public void setFrequency(String str) {
        this.frequency = str;
    }

    public void setGateway(String str) {
        this.gateway = str;
    }

    public void setIp(String str) {
        this.f45021ip = str;
    }

    public void setLinkSpeed(int i10) {
        this.linkSpeed = i10;
    }

    public void setRssi(int i10) {
        this.rssi = i10;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public String toString() {
        return "ssid is:" + this.ssid + "bssid is:" + this.bssid + "rssi is:" + this.rssi + "ip is:" + this.f45021ip + "channel is:" + this.channel + "linkSpeed is:" + this.linkSpeed + "gateway is:" + this.gateway + "dns is:" + this.dns + "frequency is:" + this.frequency;
    }
}
