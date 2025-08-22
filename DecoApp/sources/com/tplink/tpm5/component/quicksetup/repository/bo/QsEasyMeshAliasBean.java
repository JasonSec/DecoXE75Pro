package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;

public class QsEasyMeshAliasBean {
    @SerializedName("device_id")
    private String deviceId;
    private String mac;
    private QsNickNameBean nickname;

    public QsEasyMeshAliasBean(String str, String str2, QsNickNameBean qsNickNameBean) {
        this.deviceId = str;
        this.mac = str2;
        this.nickname = qsNickNameBean;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceMac() {
        return this.mac;
    }

    public QsNickNameBean getNickname() {
        return this.nickname;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceMac(String str) {
        this.mac = str;
    }

    public void setNickname(QsNickNameBean qsNickNameBean) {
        this.nickname = qsNickNameBean;
    }
}
