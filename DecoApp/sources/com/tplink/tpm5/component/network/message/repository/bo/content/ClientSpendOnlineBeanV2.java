package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType;
import java.io.Serializable;
import xd.a;

public class ClientSpendOnlineBeanV2 implements Serializable {
    @SerializedName("client_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String clientName;
    @SerializedName("client_type")
    private EnumTMPClientType clientType;
    private String mac;
    @SerializedName("owner_name")
    private String ownerName;
    @SerializedName("spend_online")
    private int spendOnlineTime;

    public String getClientName() {
        return this.clientName;
    }

    public EnumTMPClientType getClientType() {
        return this.clientType;
    }

    public String getDisplayOwnerName() {
        return a.a(this.ownerName);
    }

    public String getMac() {
        return this.mac;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public int getSpendOnlineTime() {
        return this.spendOnlineTime;
    }

    public void setClientName(String str) {
        this.clientName = str;
    }

    public void setClientType(EnumTMPClientType enumTMPClientType) {
        this.clientType = enumTMPClientType;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setOwnerName(String str) {
        this.ownerName = str;
    }

    public void setSpendOnlineTime(int i10) {
        this.spendOnlineTime = i10;
    }
}
