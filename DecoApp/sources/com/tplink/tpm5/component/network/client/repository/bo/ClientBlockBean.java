package com.tplink.tpm5.component.network.client.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class ClientBlockBean implements Serializable, Cloneable {
    @SerializedName("client_type")
    private String clientType;

    /* renamed from: ip  reason: collision with root package name */
    private transient String f72470ip;
    private String mac;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;

    public ClientBlockBean() {
    }

    public ClientBlockBean(String str, String str2) {
        this.mac = str;
        this.name = str2;
    }

    public ClientBlockBean(String str, String str2, String str3) {
        this.mac = str;
        this.name = str2;
        this.clientType = str3;
    }

    public ClientBlockBean clone() {
        try {
            return (ClientBlockBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getIp() {
        return this.f72470ip;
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
        this.f72470ip = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
