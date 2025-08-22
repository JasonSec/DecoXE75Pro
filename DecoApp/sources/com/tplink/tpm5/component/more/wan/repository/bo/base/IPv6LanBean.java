package com.tplink.tpm5.component.more.wan.repository.bo.base;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType;
import java.io.Serializable;

public class IPv6LanBean implements Serializable {
    @SerializedName("assigned_type")
    private EnumWanAssignedType assignedType;

    /* renamed from: ip  reason: collision with root package name */
    private String f70438ip;
    private String prefix;

    public IPv6LanBean() {
    }

    public IPv6LanBean(String str, String str2, EnumWanAssignedType enumWanAssignedType) {
        this.f70438ip = str;
        this.prefix = str2;
        this.assignedType = enumWanAssignedType;
    }

    public EnumWanAssignedType getAssignedType() {
        return this.assignedType;
    }

    public String getIp() {
        return this.f70438ip;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public void setAssignedType(EnumWanAssignedType enumWanAssignedType) {
        this.assignedType = enumWanAssignedType;
    }

    public void setIp(String str) {
        this.f70438ip = str;
    }

    public void setPrefix(String str) {
        this.prefix = str;
    }
}
