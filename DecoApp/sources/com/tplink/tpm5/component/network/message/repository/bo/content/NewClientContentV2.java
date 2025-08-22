package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType;
import java.io.Serializable;

public class NewClientContentV2 implements Serializable {
    @SerializedName("client_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String clientName;
    @SerializedName("client_type")
    private EnumTMPClientType clientType;
    private String mac;
    private EnumIotModuleType module;

    public String getClientName() {
        return this.clientName;
    }

    public EnumTMPClientType getClientType() {
        return this.clientType;
    }

    public String getMac() {
        return this.mac;
    }

    public EnumIotModuleType getModule() {
        return this.module;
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

    public void setModule(EnumIotModuleType enumIotModuleType) {
        this.module = enumIotModuleType;
    }
}
