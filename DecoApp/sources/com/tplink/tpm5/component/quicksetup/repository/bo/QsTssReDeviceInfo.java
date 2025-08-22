package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.tplink.tpm5.component.quicksetup.bean.TssNicknameBean;

public class QsTssReDeviceInfo {
    private String location;
    private String mac;

    public QsTssReDeviceInfo(String str, QsNickNameBean qsNickNameBean) {
        this.mac = str;
        if (qsNickNameBean != null) {
            this.location = new TssNicknameBean(qsNickNameBean).toString();
        }
    }

    public String getLocation() {
        return this.location;
    }

    public String getMac() {
        return this.mac;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }
}
