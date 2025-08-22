package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;

public class EponymousNetworkBean {
    private int channel;
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid;

    public int getChannel() {
        return this.channel;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setChannel(int i10) {
        this.channel = i10;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
