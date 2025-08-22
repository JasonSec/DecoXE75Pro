package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;

public class FxsBean {
    @SerializedName("call_status")
    private String callStatus;
    @SerializedName("fxs_status")
    private String fxsStatus;
    @SerializedName("id")

    /* renamed from: id  reason: collision with root package name */
    private String f68777id;
    private String name;

    public String getCallStatus() {
        return this.callStatus;
    }

    public String getFxsStatus() {
        return this.fxsStatus;
    }

    public String getId() {
        return this.f68777id;
    }

    public String getName() {
        return this.name;
    }

    public void setCallStatus(String str) {
        this.callStatus = str;
    }

    public void setFxsStatus(String str) {
        this.fxsStatus = str;
    }

    public void setId(String str) {
        this.f68777id = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
