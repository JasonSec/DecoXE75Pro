package com.tplink.tpm5.component.more.lan.repository.bo;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class DHCPServerBean implements Serializable, Cloneable {
    @SerializedName("end_ip")
    private String endIP;
    @Expose(serialize = false)
    private String gateway;
    @Expose(serialize = false)
    private int ip_amount_in_use;
    @SerializedName("lease_time")
    private Integer leaseTime;
    @SerializedName("dns1")
    private String primaryDNS;
    @SerializedName("dns2")
    private String secondaryDNS;
    @SerializedName("start_ip")
    private String startIP;

    public DHCPServerBean() {
    }

    public DHCPServerBean(String str, String str2, String str3, String str4, String str5, Integer num) {
        this.gateway = str;
        this.startIP = str2;
        this.endIP = str3;
        this.primaryDNS = str4;
        this.secondaryDNS = str5;
        this.leaseTime = num;
    }

    public DHCPServerBean clone() {
        try {
            return (DHCPServerBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String getEndIP() {
        return this.endIP;
    }

    public String getGateway() {
        return this.gateway;
    }

    public int getIpAmountInUsed() {
        return this.ip_amount_in_use;
    }

    public Integer getLeaseTime() {
        return this.leaseTime;
    }

    public String getPrimaryDNS() {
        return this.primaryDNS;
    }

    public String getSecondaryDNS() {
        return this.secondaryDNS;
    }

    public String getStartIP() {
        return this.startIP;
    }

    public void setEndIP(String str) {
        this.endIP = str;
    }

    public void setGateway(String str) {
        this.gateway = str;
    }

    public void setIpAmountInUsed(int i10) {
        this.ip_amount_in_use = i10;
    }

    public void setLeaseTime(Integer num) {
        this.leaseTime = num;
    }

    public void setPrimaryDNS(String str) {
        this.primaryDNS = str;
    }

    public void setSecondaryDNS(String str) {
        this.secondaryDNS = str;
    }

    public void setStartIP(String str) {
        this.startIP = str;
    }
}
