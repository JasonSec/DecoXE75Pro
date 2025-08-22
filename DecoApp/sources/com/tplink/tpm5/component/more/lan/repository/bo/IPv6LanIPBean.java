package com.tplink.tpm5.component.more.lan.repository.bo;

import java.io.Serializable;

public class IPv6LanIPBean implements Serializable, Cloneable {
    private static final long serialVersionUID = -8805915438223796212L;

    /* renamed from: ip  reason: collision with root package name */
    private String f63585ip;
    private String prefix;

    public IPv6LanIPBean clone() {
        try {
            return (IPv6LanIPBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getIp() {
        return this.f63585ip;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public void setIp(String str) {
        this.f63585ip = str;
    }

    public void setPrefix(String str) {
        this.prefix = str;
    }
}
