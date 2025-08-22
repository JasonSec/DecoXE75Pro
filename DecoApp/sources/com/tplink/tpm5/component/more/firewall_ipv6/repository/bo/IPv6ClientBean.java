package com.tplink.tpm5.component.more.firewall_ipv6.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class IPv6ClientBean implements Serializable {
    @SerializedName("client_type")
    private String clientType;

    /* renamed from: ip  reason: collision with root package name */
    private String f62800ip;
    private String mac;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;

    public String getClientType() {
        return this.clientType;
    }

    public String getIp() {
        return this.f62800ip;
    }

    public String getMac() {
        return this.mac;
    }

    public String getName() {
        return this.name;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setIp(String str) {
        this.f62800ip = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
