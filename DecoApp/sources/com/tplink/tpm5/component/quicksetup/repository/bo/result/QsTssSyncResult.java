package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsTssInternetInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsTssVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsTssWirelessInfoBean;

public class QsTssSyncResult {
    private QsTssInternetInfoBean ipv4;
    private QsTssInternetInfoBean ipv6;
    @SerializedName("mac_clone")
    private String macClone;
    @SerializedName("mtu_size")
    private Integer mtuSize;
    @SerializedName("operation_mode")
    private String operationMode;
    private QsTssVlanBean vlan;
    private QsTssWirelessInfoBean wireless;

    public QsTssInternetInfoBean getIpv4() {
        return this.ipv4;
    }

    public QsTssInternetInfoBean getIpv6() {
        return this.ipv6;
    }

    public String getMacClone() {
        return this.macClone;
    }

    public Integer getMtuSize() {
        return this.mtuSize;
    }

    public String getOperationMode() {
        return this.operationMode;
    }

    public QsTssVlanBean getVlan() {
        return this.vlan;
    }

    public QsTssWirelessInfoBean getWireless() {
        return this.wireless;
    }

    public void setIpv4(QsTssInternetInfoBean qsTssInternetInfoBean) {
        this.ipv4 = qsTssInternetInfoBean;
    }

    public void setIpv6(QsTssInternetInfoBean qsTssInternetInfoBean) {
        this.ipv6 = qsTssInternetInfoBean;
    }

    public void setMacClone(String str) {
        this.macClone = str;
    }

    public void setMtuSize(Integer num) {
        this.mtuSize = num;
    }

    public void setOperationMode(String str) {
        this.operationMode = str;
    }

    public void setVlan(QsTssVlanBean qsTssVlanBean) {
        this.vlan = qsTssVlanBean;
    }

    public void setWireless(QsTssWirelessInfoBean qsTssWirelessInfoBean) {
        this.wireless = qsTssWirelessInfoBean;
    }
}
