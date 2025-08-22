package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;

public class VPNServerDetailBean {
    @SerializedName("client_access")
    private String clientAccess;
    @SerializedName("client_count")
    private Integer clientCount;
    @SerializedName("vpn_type")
    private String vpnType;

    public VPNServerDetailBean(String str) {
        this.vpnType = str;
    }

    public VPNServerDetailBean(String str, Integer num) {
        this.vpnType = str;
        this.clientCount = num;
    }

    public VPNServerDetailBean(String str, Integer num, String str2) {
        this.vpnType = str;
        this.clientCount = num;
        this.clientAccess = str2;
    }

    public String getClientAccess() {
        return this.clientAccess;
    }

    public Integer getClientCount() {
        return this.clientCount;
    }

    public String getVpnType() {
        return this.vpnType;
    }

    public void setClientAccess(String str) {
        this.clientAccess = str;
    }

    public void setClientCount(Integer num) {
        this.clientCount = num;
    }

    public void setVpnType(String str) {
        this.vpnType = str;
    }
}
