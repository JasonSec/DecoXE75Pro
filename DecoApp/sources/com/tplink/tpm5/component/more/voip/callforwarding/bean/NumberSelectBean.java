package com.tplink.tpm5.component.more.voip.callforwarding.bean;

import java.io.Serializable;

public class NumberSelectBean implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private String f68623id;
    private boolean isCheck;
    private String name;

    public NumberSelectBean() {
    }

    public NumberSelectBean(String str, String str2) {
        this.f68623id = str;
        this.name = str2;
    }

    public NumberSelectBean(boolean z10, String str, String str2) {
        this.isCheck = z10;
        this.f68623id = str;
        this.name = str2;
    }

    public String getId() {
        return this.f68623id;
    }

    public String getName() {
        return this.name;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public void setCheck(boolean z10) {
        this.isCheck = z10;
    }

    public void setId(String str) {
        this.f68623id = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
