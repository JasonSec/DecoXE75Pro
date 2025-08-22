package com.tplink.apps.network.tapo;

import java.io.Serializable;
import mb.d;

public class TPIoTDeviceContext implements Serializable {
    private String deviceEncryptType;
    private String deviceIP;
    private String deviceId;
    private String deviceIdMD5;
    private String deviceMac;
    private int devicePort;
    private boolean isFactoryDefault;
    private d tcAccountContext;

    public TPIoTDeviceContext(String str, d dVar) {
        this.deviceIdMD5 = str;
        this.tcAccountContext = dVar;
    }

    public TPIoTDeviceContext(String str, d dVar, String str2, String str3, int i10, String str4, String str5, boolean z10) {
        this.deviceIdMD5 = str;
        this.tcAccountContext = dVar;
        this.deviceId = str2;
        this.deviceIP = str3;
        this.devicePort = i10;
        this.deviceEncryptType = str4;
        this.deviceMac = str5;
        this.isFactoryDefault = z10;
    }

    public d getAccountContext() {
        return this.tcAccountContext;
    }

    public String getDeviceEncryptType() {
        return this.deviceEncryptType;
    }

    public String getDeviceIP() {
        return this.deviceIP;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    public int getDevicePort() {
        return this.devicePort;
    }

    public String getMac() {
        return this.deviceMac;
    }

    public boolean isFactoryDefault() {
        return this.isFactoryDefault;
    }

    public void setAccountContext(d dVar) {
        this.tcAccountContext = dVar;
    }
}
