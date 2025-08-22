package com.tplink.tpm5.component.smart.client.repository.bo;

import java.io.Serializable;

public class IoTDeviceGroupBean implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private String f79064id;
    private int index;

    public String getId() {
        return this.f79064id;
    }

    public int getIndex() {
        return this.index;
    }

    public void setId(String str) {
        this.f79064id = str;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }
}
