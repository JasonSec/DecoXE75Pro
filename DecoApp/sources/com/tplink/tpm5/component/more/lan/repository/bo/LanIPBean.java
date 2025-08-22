package com.tplink.tpm5.component.more.lan.repository.bo;

import java.io.Serializable;

public class LanIPBean implements Serializable, Cloneable {

    /* renamed from: ip  reason: collision with root package name */
    private String f63586ip;
    private String mask;

    public LanIPBean clone() {
        try {
            return (LanIPBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getIp() {
        return this.f63586ip;
    }

    public String getMask() {
        return this.mask;
    }

    public void setIp(String str) {
        this.f63586ip = str;
    }

    public void setMask(String str) {
        this.mask = str;
    }
}
