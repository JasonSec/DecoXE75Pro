package com.tplink.tpm5.component.more.lan.repository.bo.results;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.lan.repository.bo.IPv6LanIPBean;
import com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class LanIPResult implements Serializable, Cloneable {
    @SerializedName("dns_server_ip")
    private List<String> dnsServerIPList = new ArrayList();
    @SerializedName("ipv6_lan_ip")
    private IPv6LanIPBean ipv6LanIPBean;
    @SerializedName("lan_ip")
    private LanIPBean lanIPBean;
    @SerializedName("wan_ip")
    private List<String> wanIPList = new ArrayList();

    public LanIPResult clone() {
        LanIPResult lanIPResult;
        CloneNotSupportedException e10;
        try {
            lanIPResult = (LanIPResult) super.clone();
            try {
                LanIPBean lanIPBean2 = this.lanIPBean;
                if (lanIPBean2 != null) {
                    lanIPResult.lanIPBean = lanIPBean2.clone();
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return lanIPResult;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            lanIPResult = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return lanIPResult;
        }
        return lanIPResult;
    }

    public String getDnsIP() {
        if (this.dnsServerIPList.size() > 0) {
            return this.dnsServerIPList.get(0);
        }
        return null;
    }

    public List<String> getDnsServerIPList() {
        return this.dnsServerIPList;
    }

    public IPv6LanIPBean getIpv6LanIPBean() {
        return this.ipv6LanIPBean;
    }

    public LanIPBean getLanIPBean() {
        return this.lanIPBean;
    }

    public String getWanIP() {
        if (this.wanIPList.size() > 0) {
            return this.wanIPList.get(0);
        }
        return null;
    }

    public List<String> getWanIPList() {
        return this.wanIPList;
    }

    public void setDnsServerIPList(List<String> list) {
        this.dnsServerIPList = list;
    }

    public void setIpv6LanIPBean(IPv6LanIPBean iPv6LanIPBean) {
        this.ipv6LanIPBean = iPv6LanIPBean;
    }

    public void setLanIPBean(LanIPBean lanIPBean2) {
        this.lanIPBean = lanIPBean2;
    }

    public void setWanIPList(List<String> list) {
        this.wanIPList = list;
    }
}
