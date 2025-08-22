package com.tplink.tpm5.component.network.client.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class ClientAccessBean implements Serializable, Cloneable {
    @SerializedName("client_type")
    private String clientType;
    private String mac;
    private long timestamp;

    public ClientAccessBean clone() {
        try {
            return (ClientAccessBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getMac() {
        return this.mac;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
