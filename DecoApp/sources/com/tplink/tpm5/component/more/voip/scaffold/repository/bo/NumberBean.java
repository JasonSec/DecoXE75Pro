package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import java.io.Serializable;

public class NumberBean implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private String f68778id;
    private String number;

    public NumberBean() {
    }

    public NumberBean(String str, String str2) {
        this.f68778id = str;
        this.number = str2;
    }

    public String getId() {
        return this.f68778id;
    }

    public String getNumber() {
        return this.number;
    }

    public void setId(String str) {
        this.f68778id = str;
    }

    public void setNumber(String str) {
        this.number = str;
    }
}
