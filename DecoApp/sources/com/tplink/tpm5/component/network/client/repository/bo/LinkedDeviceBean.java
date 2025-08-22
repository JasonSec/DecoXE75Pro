package com.tplink.tpm5.component.network.client.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class LinkedDeviceBean implements Serializable, Cloneable {
    private static final long serialVersionUID = 1391208725900649192L;
    @SerializedName("connection_type")
    private List<EnumConnectionType> connectionType;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("rx_rate_list")
    private ClientSignalLevelBean rxRate;
    @SerializedName("signal_level")
    private ClientSignalLevelBean signalLevel;
    @SerializedName("signal_strength")
    private ClientSignalLevelBean signalStrength;
    @SerializedName("tx_rate_list")
    private ClientSignalLevelBean txRate;
    @SerializedName("bandwidth")
    private String wifiBandwidth;
    @SerializedName("encryption_mode")
    private String wifiEncryption;
    @SerializedName("mimo")
    private Integer wifiMIMO;
    @SerializedName("wireless_ver")
    private String wirelessVer;

    private int getMaxSignalValue(int i10, int i11) {
        return i11 == 0 ? i10 : Math.max(i10, i11);
    }

    public LinkedDeviceBean clone() {
        LinkedDeviceBean linkedDeviceBean;
        CloneNotSupportedException e10;
        try {
            linkedDeviceBean = (LinkedDeviceBean) super.clone();
            try {
                if (this.connectionType != null) {
                    linkedDeviceBean.setConnectionType(new ArrayList(this.connectionType));
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return linkedDeviceBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            linkedDeviceBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return linkedDeviceBean;
        }
        return linkedDeviceBean;
    }

    public List<EnumConnectionType> getConnectionType() {
        return this.connectionType;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getPrioritySignal() {
        int max;
        ClientSignalLevelBean signalLevel2 = getSignalLevel();
        if (signalLevel2 == null || (max = Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(Math.max(signalLevel2.getBand2G4(), signalLevel2.getBand5G()), signalLevel2.getBand5G1()), signalLevel2.getBand5G2()), signalLevel2.getBand6G()), signalLevel2.getBand6G2()), signalLevel2.getBand25G()), signalLevel2.getBand26G()), signalLevel2.getBand56G()), signalLevel2.getBand256G())) < 0) {
            return -1;
        }
        return max;
    }

    public ClientSignalLevelBean getRxRate() {
        return this.rxRate;
    }

    public ClientSignalLevelBean getSignalLevel() {
        return this.signalLevel;
    }

    public ClientSignalLevelBean getSignalStrength() {
        return this.signalStrength;
    }

    public int getSignalValue() {
        ClientSignalLevelBean signalStrength2 = getSignalStrength();
        if (signalStrength2 != null) {
            return getMaxSignalValue(getMaxSignalValue(getMaxSignalValue(getMaxSignalValue(getMaxSignalValue(getMaxSignalValue(getMaxSignalValue(getMaxSignalValue(getMaxSignalValue(getMaxSignalValue(-100, signalStrength2.getBand2G4()), signalStrength2.getBand5G()), signalStrength2.getBand5G1()), signalStrength2.getBand5G2()), signalStrength2.getBand6G()), signalStrength2.getBand6G2()), signalStrength2.getBand25G()), signalStrength2.getBand26G()), signalStrength2.getBand56G()), signalStrength2.getBand256G());
        }
        return 1;
    }

    public ClientSignalLevelBean getTxRate() {
        return this.txRate;
    }

    public String getWifiBandwidth() {
        return this.wifiBandwidth;
    }

    public String getWifiEncryption() {
        return this.wifiEncryption;
    }

    public Integer getWifiMIMO() {
        return this.wifiMIMO;
    }

    public String getWirelessVer() {
        return this.wirelessVer;
    }

    public boolean isWiredConnected() {
        List<EnumConnectionType> connectionType2 = getConnectionType();
        return connectionType2 != null && connectionType2.contains(EnumConnectionType.WIRED);
    }

    public void setConnectionType(List<EnumConnectionType> list) {
        this.connectionType = list;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setRxRate(ClientSignalLevelBean clientSignalLevelBean) {
        this.rxRate = clientSignalLevelBean;
    }

    public void setSignalLevel(ClientSignalLevelBean clientSignalLevelBean) {
        this.signalLevel = clientSignalLevelBean;
    }

    public void setSignalStrength(ClientSignalLevelBean clientSignalLevelBean) {
        this.signalStrength = clientSignalLevelBean;
    }

    public void setTxRate(ClientSignalLevelBean clientSignalLevelBean) {
        this.txRate = clientSignalLevelBean;
    }

    public void setWifiBandwidth(String str) {
        this.wifiBandwidth = str;
    }

    public void setWifiEncryption(String str) {
        this.wifiEncryption = str;
    }

    public void setWifiMIMO(int i10) {
        this.wifiMIMO = Integer.valueOf(i10);
    }

    public void setWirelessVer(String str) {
        this.wirelessVer = str;
    }
}
