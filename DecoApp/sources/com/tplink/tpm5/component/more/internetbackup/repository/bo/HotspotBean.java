package com.tplink.tpm5.component.more.internetbackup.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class HotspotBean implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private String f63201id;
    @JsonAdapter(Base64TypeAdapter.class)
    private String password;
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid;

    public HotspotBean() {
    }

    public HotspotBean(String str) {
        this.f63201id = str;
    }

    public HotspotBean(String str, String str2) {
        this.ssid = str;
        this.password = str2;
    }

    public HotspotBean(String str, String str2, String str3) {
        this.f63201id = str;
        this.ssid = str2;
        this.password = str3;
    }

    public String getId() {
        return this.f63201id;
    }

    public String getPassword() {
        return this.password;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setId(String str) {
        this.f63201id = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
