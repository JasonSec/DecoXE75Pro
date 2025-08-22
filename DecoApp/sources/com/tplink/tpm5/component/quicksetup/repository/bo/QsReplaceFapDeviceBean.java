package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;

public class QsReplaceFapDeviceBean {
    @SerializedName("as_fap")
    private boolean asFap;
    private String mac;
    private QsReplaceFapNickNameBean nickname;

    public QsReplaceFapDeviceBean() {
    }

    public QsReplaceFapDeviceBean(String str, QsReplaceFapNickNameBean qsReplaceFapNickNameBean, boolean z10) {
        this.mac = str;
        this.nickname = qsReplaceFapNickNameBean;
        this.asFap = z10;
    }

    public String getMac() {
        return this.mac;
    }

    public QsReplaceFapNickNameBean getNickname() {
        return this.nickname;
    }

    public boolean isAsFap() {
        return this.asFap;
    }

    public void setAsFap(boolean z10) {
        this.asFap = z10;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setNickname(QsReplaceFapNickNameBean qsReplaceFapNickNameBean) {
        this.nickname = qsReplaceFapNickNameBean;
    }
}
