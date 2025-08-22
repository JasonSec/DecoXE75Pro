package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;

public class QsEasyMeshWirelessBean {
    @JsonAdapter(Base64TypeAdapter.class)
    private String password;
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid;

    public String getPassword() {
        return this.password;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
