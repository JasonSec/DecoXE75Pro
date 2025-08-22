package com.tplink.libtpnetwork.vpn.bean.surfshark;

public class SurfSharkAccountLoginResult {
    private String renewToken;
    private String token;

    public String getRenewToken() {
        return this.renewToken;
    }

    public String getToken() {
        return this.token;
    }

    public void setRenewToken(String str) {
        this.renewToken = str;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
