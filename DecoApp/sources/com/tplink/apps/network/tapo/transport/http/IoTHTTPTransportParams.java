package com.tplink.apps.network.tapo.transport.http;

import com.tplink.apps.network.tapo.transport.IoTTransportBaseParams;

public class IoTHTTPTransportParams extends IoTTransportBaseParams {
    private String deviceIdMD5;
    private String encryptType;

    /* renamed from: ip  reason: collision with root package name */
    private String f44808ip;
    private String password;
    private int port;
    private String userName;

    public IoTHTTPTransportParams(String str, int i10, String str2, String str3, String str4, String str5) {
        this.f44808ip = str;
        this.port = i10;
        this.userName = str2;
        this.password = str3;
        this.deviceIdMD5 = str4;
        this.encryptType = str5;
    }

    public String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    public String getEncryptType() {
        return this.encryptType;
    }

    public String getIp() {
        return this.f44808ip;
    }

    public String getPassword() {
        return this.password;
    }

    public int getPort() {
        return this.port;
    }

    public String getUrl() {
        return "http://" + this.f44808ip + ":" + this.port;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setDeviceIdMD5(String str) {
        this.deviceIdMD5 = str;
    }

    public void setIp(String str) {
        this.f44808ip = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setPort(int i10) {
        this.port = i10;
    }

    public void setUserName(String str) {
        this.userName = str;
    }
}
