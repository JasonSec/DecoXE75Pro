package com.tplink.libtpnetwork.vpn.bean.nordvpn;

import com.google.gson.annotations.SerializedName;

public class NordVPNTokenResult {
    @SerializedName("created_at")
    private String createdAt;

    /* renamed from: id  reason: collision with root package name */
    private long f57029id;
    private String password;
    @SerializedName("nordlynx_private_key")
    private String privateKey;
    @SerializedName("updated_at")
    private String updatedAt;
    private String username;

    public String getCreatedAt() {
        return this.createdAt;
    }

    public long getId() {
        return this.f57029id;
    }

    public String getPassword() {
        return this.password;
    }

    public String getPrivateKey() {
        return this.privateKey;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public String getUsername() {
        return this.username;
    }

    public void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public void setId(long j10) {
        this.f57029id = j10;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setPrivateKey(String str) {
        this.privateKey = str;
    }

    public void setUpdatedAt(String str) {
        this.updatedAt = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
