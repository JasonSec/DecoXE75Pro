package com.tplink.tpm5.component.more.wan.repository.bo.base;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class IPInfoBean implements Serializable, Cloneable {
    @SerializedName("auto_config")
    private Boolean autoConfig;
    @SerializedName("dns")
    private String dns;
    private String gateway;

    /* renamed from: ip  reason: collision with root package name */
    private String f70437ip;
    @SerializedName("ip6rd_prefix")
    private String ip6rdPrefix;
    @SerializedName("ip6rd_prefix_len")
    private Integer ip6rdPrefixLength;
    @SerializedName("ipv4_mask_len")
    private Integer ipv4MaskLength;
    private String mask;
    @SerializedName("dns1")
    private String primaryDNS;
    @SerializedName("relay_ipv4_addr")
    private String relayIPv4Address;
    @SerializedName("dns2")
    private String secondaryDNS;
    @SerializedName("tunnel_addr")
    private String tunnelAddress;

    public IPInfoBean() {
    }

    public IPInfoBean(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f70437ip = str;
        this.mask = str2;
        this.gateway = str3;
        this.primaryDNS = str4;
        this.secondaryDNS = str5;
        this.tunnelAddress = str6;
        this.dns = str7;
    }

    public Boolean getAutoConfig() {
        return this.autoConfig;
    }

    public String getDns() {
        return this.dns;
    }

    public String getGateway() {
        return this.gateway;
    }

    public String getIp() {
        return this.f70437ip;
    }

    public String getIp6rdPrefix() {
        return this.ip6rdPrefix;
    }

    public Integer getIp6rdPrefixLength() {
        return this.ip6rdPrefixLength;
    }

    public Integer getIpv4MaskLength() {
        return this.ipv4MaskLength;
    }

    public String getMask() {
        return this.mask;
    }

    public String getPrimaryDNS() {
        return this.primaryDNS;
    }

    public String getRelayIPv4Address() {
        return this.relayIPv4Address;
    }

    public String getSecondaryDNS() {
        return this.secondaryDNS;
    }

    public String getTunnelAddress() {
        return this.tunnelAddress;
    }

    public void setAutoConfig(Boolean bool) {
        this.autoConfig = bool;
    }

    public void setDns(String str) {
        this.dns = str;
    }

    public void setGateway(String str) {
        this.gateway = str;
    }

    public void setIp(String str) {
        this.f70437ip = str;
    }

    public void setIp6rdPrefix(String str) {
        this.ip6rdPrefix = str;
    }

    public void setIp6rdPrefixLength(Integer num) {
        this.ip6rdPrefixLength = num;
    }

    public void setIpv4MaskLength(Integer num) {
        this.ipv4MaskLength = num;
    }

    public void setMask(String str) {
        this.mask = str;
    }

    public void setPrimaryDNS(String str) {
        this.primaryDNS = str;
    }

    public void setRelayIPv4Address(String str) {
        this.relayIPv4Address = str;
    }

    public void setSecondaryDNS(String str) {
        this.secondaryDNS = str;
    }

    public void setTunnelAddress(String str) {
        this.tunnelAddress = str;
    }
}
