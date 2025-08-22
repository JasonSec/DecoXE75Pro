package com.tplink.libtpnetwork.mesh.repository.bo.negotiation;

import java.io.Serializable;

public class AccountRegionBean implements Serializable {
    private static final long serialVersionUID = 4697438454587355992L;
    private String account;
    private String device;
    private String phone;

    public String getAccount() {
        return this.account;
    }

    public String getDevice() {
        return this.device;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public void setDevice(String str) {
        this.device = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }
}
