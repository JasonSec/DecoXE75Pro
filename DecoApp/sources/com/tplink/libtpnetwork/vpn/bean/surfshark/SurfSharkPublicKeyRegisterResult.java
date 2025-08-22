package com.tplink.libtpnetwork.vpn.bean.surfshark;

public class SurfSharkPublicKeyRegisterResult {
    private String createdAt;
    private String expiresAt;

    /* renamed from: id  reason: collision with root package name */
    private String f57035id;
    private String name;
    private String pubKey;

    public String getCreatedAt() {
        return this.createdAt;
    }

    public String getExpiresAt() {
        return this.expiresAt;
    }

    public String getId() {
        return this.f57035id;
    }

    public String getName() {
        return this.name;
    }

    public String getPubKey() {
        return this.pubKey;
    }

    public void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public void setExpiresAt(String str) {
        this.expiresAt = str;
    }

    public void setId(String str) {
        this.f57035id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPubKey(String str) {
        this.pubKey = str;
    }
}
