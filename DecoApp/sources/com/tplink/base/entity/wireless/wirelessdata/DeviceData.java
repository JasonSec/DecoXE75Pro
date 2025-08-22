package com.tplink.base.entity.wireless.wirelessdata;

import java.io.Serializable;

public class DeviceData implements Serializable {
    public static final int DATA_FROM_DISC = 5;
    public static final int DATA_FROM_HTTP = 1;
    public static final int DATA_FROM_KASA_DISC = 8;
    public static final int DATA_FROM_MDNS = 3;
    public static final int DATA_FROM_NBNS = 2;
    public static final int DATA_FROM_ONVIF = 6;
    public static final int DATA_FROM_PING = 0;
    public static final int DATA_FROM_SSDP = 4;
    public static final int DATA_FROM_TDP = 7;
    public static final int TYPE_AP = 3;
    public static final int TYPE_COMPUTER = 11;
    public static final int TYPE_CPE = 4;
    public static final int TYPE_DECOMPILER = 7;
    public static final int TYPE_IOT_HUB = 25;
    public static final int TYPE_IOT_IPCAMERA = 24;
    public static final int TYPE_IOT_IPCAMERA_DOORBELL = 26;
    public static final int TYPE_IOT_RANGEEXTENDER = 21;
    public static final int TYPE_IOT_ROUTER = 23;
    public static final int TYPE_IOT_SMARTBULB = 22;
    public static final int TYPE_IOT_SMARTPLUGSWITCH = 20;
    public static final int TYPE_IPC = 5;
    public static final int TYPE_IPCAMERA = 32;
    public static final int TYPE_NVR = 6;
    public static final int TYPE_PHONE = 9;
    public static final int TYPE_RCU = 8;
    public static final int TYPE_RE = 10;
    public static final int TYPE_ROUTER = 1;
    public static final int TYPE_SWITCHBOARD = 2;
    public static final int TYPE_TAPO_BULB = 31;
    public static final int TYPE_TAPO_PLUG = 30;
    public static final int TYPE_UNKNOWN = 0;
    public int dataFrom;
    public int deviceType;

    /* renamed from: ip  reason: collision with root package name */
    public String f45019ip;
    public boolean isHost;
    public boolean isSuspiciousCamera;
    private String logoUrl;
    public String mac;
    public int manufacturer;
    public String model;
    public String name;
    private String vendor;

    public DeviceData() {
    }

    public DeviceData(String str, String str2, String str3, boolean z10, int i10, boolean z11) {
        this.f45019ip = str;
        this.mac = str2;
        this.name = str3;
        this.isHost = z10;
        this.deviceType = i10;
        this.isSuspiciousCamera = z11;
        this.dataFrom = -1;
        this.manufacturer = 0;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public String getVendor() {
        return this.vendor;
    }

    public void setDataFrom(int i10) {
        this.dataFrom = i10;
    }

    public void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public void setVendor(String str) {
        this.vendor = str;
    }

    public String toString() {
        return "DeviceData{ip='" + this.f45019ip + '\'' + ", mac='" + this.mac + '\'' + ", name='" + this.name + '\'' + ", isHost=" + this.isHost + ", isSuspiciousCamera=" + this.isSuspiciousCamera + ", deviceType=" + this.deviceType + ", dataFrom=" + this.dataFrom + ", vendor=" + this.vendor + '}';
    }
}
