package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import java.io.Serializable;

public class QsIpInfoBean implements Serializable {
    private String dns1;
    private String dns2;
    private String gateway;

    /* renamed from: ip  reason: collision with root package name */
    private String f76491ip;
    private String mask;

    public QsIpInfoBean() {
    }

    public QsIpInfoBean(IPInfoBean iPInfoBean) {
        if (iPInfoBean != null) {
            this.f76491ip = iPInfoBean.getIp();
            this.mask = iPInfoBean.getMask();
            this.gateway = iPInfoBean.getGateway();
            this.dns1 = iPInfoBean.getPrimaryDNS();
            this.dns2 = iPInfoBean.getSecondaryDNS();
        }
    }

    public QsIpInfoBean(String str, String str2, String str3, String str4, String str5) {
        this.f76491ip = str;
        this.mask = str2;
        this.gateway = str3;
        this.dns1 = str4;
        this.dns2 = str5;
    }

    public String getDns1() {
        return this.dns1;
    }

    public String getDns2() {
        return this.dns2;
    }

    public String getGateway() {
        return this.gateway;
    }

    public String getIp() {
        return this.f76491ip;
    }

    public String getMask() {
        return this.mask;
    }

    public void setDns1(String str) {
        this.dns1 = str;
    }

    public void setDns2(String str) {
        this.dns2 = str;
    }

    public void setGateway(String str) {
        this.gateway = str;
    }

    public void setIp(String str) {
        this.f76491ip = str;
    }

    public void setMask(String str) {
        this.mask = str;
    }
}
