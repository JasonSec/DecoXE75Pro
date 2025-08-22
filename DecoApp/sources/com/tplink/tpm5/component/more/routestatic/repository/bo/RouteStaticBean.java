package com.tplink.tpm5.component.more.routestatic.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class RouteStaticBean implements Serializable {
    private boolean enable;
    private String gateway;

    /* renamed from: id  reason: collision with root package name */
    private String f64644id;
    @SerializedName("interface")
    private String interfaceType;

    /* renamed from: ip  reason: collision with root package name */
    private String f64645ip;
    private String mask;
    private String name;

    public String getGateway() {
        return this.gateway;
    }

    public String getId() {
        return this.f64644id;
    }

    public String getInterfaceType() {
        return this.interfaceType;
    }

    public String getIp() {
        return this.f64645ip;
    }

    public String getMask() {
        return this.mask;
    }

    public String getName() {
        return this.name;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setGateway(String str) {
        this.gateway = str;
    }

    public void setId(String str) {
        this.f64644id = str;
    }

    public void setInterfaceType(String str) {
        this.interfaceType = str;
    }

    public void setIp(String str) {
        this.f64645ip = str;
    }

    public void setMask(String str) {
        this.mask = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
