package com.tplink.apps.network.tapo.bean.quicksetup.params;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import java.io.Serializable;

public class WirelessInfoParams implements Serializable {
    @SerializedName("key_type")
    private String keyType;
    @JsonAdapter(Base64TypeAdapter.class)
    private String password;
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid;

    public WirelessInfoParams() {
    }

    public WirelessInfoParams(String str, String str2) {
        this.ssid = str;
        this.keyType = str2;
    }

    public WirelessInfoParams(String str, String str2, String str3) {
        this.ssid = str;
        this.password = str2;
        this.keyType = str3;
    }

    public String getKeyType() {
        return this.keyType;
    }

    public String getPassword() {
        return this.password;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setKeyType(String str) {
        this.keyType = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
