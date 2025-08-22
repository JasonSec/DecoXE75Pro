package com.tplink.tpm5.component.more.routestatic.repository.bo;

import com.google.gson.annotations.SerializedName;

public class RouteStaticRemoveBean {
    @SerializedName("error_code")
    private int errorCode;

    /* renamed from: id  reason: collision with root package name */
    private String f64646id;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getId() {
        return this.f64646id;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setId(String str) {
        this.f64646id = str;
    }
}
