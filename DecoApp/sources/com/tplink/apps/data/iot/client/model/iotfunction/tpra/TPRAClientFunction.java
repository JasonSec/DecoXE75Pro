package com.tplink.apps.data.iot.client.model.iotfunction.tpra;

import java.io.Serializable;

public class TPRAClientFunction implements Serializable, Cloneable {

    /* renamed from: ip  reason: collision with root package name */
    private String f28406ip;
    private String mac;

    public TPRAClientFunction clone() {
        try {
            return (TPRAClientFunction) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getIp() {
        return this.f28406ip;
    }

    public String getMac() {
        return this.mac;
    }

    public void setIp(String str) {
        this.f28406ip = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }
}
