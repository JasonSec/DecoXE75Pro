package com.tplink.apps.network.tapo.bean.quicksetup.result;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class QuickSetupComponentBean implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private String f44757id;
    @SerializedName("ver_code")
    private int verCode;

    public String getId() {
        return this.f44757id;
    }

    public int getVerCode() {
        return this.verCode;
    }

    public void setId(String str) {
        this.f44757id = str;
    }

    public void setVerCode(int i10) {
        this.verCode = i10;
    }
}
