package com.tplink.tpm5.component.more.doh.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class DohConfigBean implements Serializable {
    @SerializedName("dns_mode")
    private String dnsMode;
    @SerializedName("dns_server")
    private List<String> dnsServer;
    @SerializedName("dns_type")
    private String dnsType;

    public DohConfigBean(String str, String str2, List<String> list) {
        this.dnsType = str;
        this.dnsMode = str2;
        this.dnsServer = list;
    }

    public DohConfigBean(String str, List<String> list) {
        this.dnsType = str;
        this.dnsServer = list;
    }

    public String getDnsMode() {
        return this.dnsMode;
    }

    public List<String> getDnsServer() {
        return this.dnsServer;
    }

    public String getDnsType() {
        return this.dnsType;
    }

    public void setDnsMode(String str) {
        this.dnsMode = str;
    }

    public void setDnsServer(List<String> list) {
        this.dnsServer = list;
    }

    public void setDnsType(String str) {
        this.dnsType = str;
    }
}
