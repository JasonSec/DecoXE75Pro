package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;

public class QsTssWirelessInfoBean {
    @SerializedName("band2_4")
    private QsTssWirelessBandBean band24;
    @SerializedName("band5_1")
    private QsTssWirelessBandBean band51;
    @SerializedName("band5_2")
    private QsTssWirelessBandBean band52;
    @SerializedName("band6_1")
    private QsTssWirelessBandBean band61;
    @SerializedName("band6_2")
    private QsTssWirelessBandBean band62;
    @SerializedName("mlo")
    private QsTssWirelessBandBean mlo;
    @SerializedName("smart_connection")
    private Boolean smartConnection;

    public QsTssWirelessBandBean getBand24() {
        return this.band24;
    }

    public QsTssWirelessBandBean getBand51() {
        return this.band51;
    }

    public QsTssWirelessBandBean getBand52() {
        return this.band52;
    }

    public QsTssWirelessBandBean getBand61() {
        return this.band61;
    }

    public QsTssWirelessBandBean getBand62() {
        return this.band62;
    }

    public QsTssWirelessBandBean getMlo() {
        return this.mlo;
    }

    public Boolean getSmartConnection() {
        return this.smartConnection;
    }

    public void setBand24(QsTssWirelessBandBean qsTssWirelessBandBean) {
        this.band24 = qsTssWirelessBandBean;
    }

    public void setBand51(QsTssWirelessBandBean qsTssWirelessBandBean) {
        this.band51 = qsTssWirelessBandBean;
    }

    public void setBand52(QsTssWirelessBandBean qsTssWirelessBandBean) {
        this.band52 = qsTssWirelessBandBean;
    }

    public void setBand61(QsTssWirelessBandBean qsTssWirelessBandBean) {
        this.band61 = qsTssWirelessBandBean;
    }

    public void setBand62(QsTssWirelessBandBean qsTssWirelessBandBean) {
        this.band62 = qsTssWirelessBandBean;
    }

    public void setMlo(QsTssWirelessBandBean qsTssWirelessBandBean) {
        this.mlo = qsTssWirelessBandBean;
    }

    public void setSmartConnection(Boolean bool) {
        this.smartConnection = bool;
    }
}
