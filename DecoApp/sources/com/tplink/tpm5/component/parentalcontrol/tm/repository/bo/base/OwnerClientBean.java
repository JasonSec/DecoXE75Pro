package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType;
import java.io.Serializable;

public class OwnerClientBean implements Serializable {
    @SerializedName("client_type")
    private EnumTMPClientType clientType;
    @SerializedName("mac")
    private String macAddress;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;

    public OwnerClientBean() {
    }

    public OwnerClientBean(String str, String str2, EnumTMPClientType enumTMPClientType) {
        this.macAddress = str;
        this.name = str2;
        this.clientType = enumTMPClientType;
    }

    public EnumTMPClientType getClientType() {
        return this.clientType;
    }

    public String getMacAddress() {
        return this.macAddress;
    }

    public String getName() {
        return this.name;
    }

    public void setClientType(EnumTMPClientType enumTMPClientType) {
        this.clientType = enumTMPClientType;
    }

    public void setMacAddress(String str) {
        this.macAddress = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
