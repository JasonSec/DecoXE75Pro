package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;

public class DevicePhoneBean {
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    @SerializedName("phone_id")
    private String phoneID;

    public String getName() {
        return this.name;
    }

    public String getPhoneID() {
        return this.phoneID;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPhoneID(String str) {
        this.phoneID = str;
    }
}
