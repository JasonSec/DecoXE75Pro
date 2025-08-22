package com.tplink.tpm5.component.more.wan.repository.bo.base;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class ServiceInfoBean implements Serializable, Cloneable {
    private boolean enable;
    @SerializedName("server_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String serverName;
    @SerializedName("service_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String serviceName;

    public ServiceInfoBean() {
    }

    public ServiceInfoBean(boolean z10, String str, String str2) {
        this.enable = z10;
        this.serviceName = str;
        this.serverName = str2;
    }

    public String getServerName() {
        return this.serverName;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setServerName(String str) {
        this.serverName = str;
    }

    public void setServiceName(String str) {
        this.serviceName = str;
    }
}
