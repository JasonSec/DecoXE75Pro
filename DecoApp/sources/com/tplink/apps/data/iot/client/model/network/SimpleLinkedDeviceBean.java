package com.tplink.apps.data.iot.client.model.network;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType;
import java.io.Serializable;
import java.util.List;

public class SimpleLinkedDeviceBean implements Serializable, Cloneable {
    private List<EnumIoTClientConnectionType> connectionType;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("device_name")
    private String deviceName;
    private int deviceNameResId = -1;
    private boolean isWiredConnected;
    private int prioritySignal;
    private SimpleClientSignalLevelBean signalLevel;
    @SerializedName("bandwidth")
    private String wifiBandwidth;
    @SerializedName("encryption_mode")
    private String wifiEncryption;
    @SerializedName("mimo")
    private Integer wifiMIMO;
    @SerializedName("wireless_ver")
    private String wirelessVer;

    public SimpleLinkedDeviceBean clone() {
        SimpleLinkedDeviceBean simpleLinkedDeviceBean;
        CloneNotSupportedException e10;
        try {
            simpleLinkedDeviceBean = (SimpleLinkedDeviceBean) super.clone();
            try {
                List<EnumIoTClientConnectionType> list = this.connectionType;
                if (list != null) {
                    simpleLinkedDeviceBean.setConnectionType(list);
                }
                simpleLinkedDeviceBean.deviceId = this.deviceId;
                simpleLinkedDeviceBean.deviceName = this.deviceName;
                simpleLinkedDeviceBean.isWiredConnected = this.isWiredConnected;
                simpleLinkedDeviceBean.prioritySignal = this.prioritySignal;
                simpleLinkedDeviceBean.deviceNameResId = this.deviceNameResId;
                simpleLinkedDeviceBean.signalLevel = this.signalLevel;
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return simpleLinkedDeviceBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            simpleLinkedDeviceBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return simpleLinkedDeviceBean;
        }
        return simpleLinkedDeviceBean;
    }

    public List<EnumIoTClientConnectionType> getConnectionType() {
        return this.connectionType;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public int getDeviceNameResId() {
        return this.deviceNameResId;
    }

    public int getPrioritySignal() {
        return this.prioritySignal;
    }

    public SimpleClientSignalLevelBean getSignalLevel() {
        return this.signalLevel;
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
        return this.isWiredConnected;
    }

    public void setConnectionType(List<EnumIoTClientConnectionType> list) {
        this.connectionType = list;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setDeviceNameResId(int i10) {
        this.deviceNameResId = i10;
    }

    public void setPrioritySignal(int i10) {
        this.prioritySignal = i10;
    }

    public void setSignalLevel(SimpleClientSignalLevelBean simpleClientSignalLevelBean) {
        this.signalLevel = simpleClientSignalLevelBean;
    }

    public void setWifiBandwidth(String str) {
        this.wifiBandwidth = str;
    }

    public void setWifiEncryption(String str) {
        this.wifiEncryption = str;
    }

    public void setWifiMIMO(Integer num) {
        this.wifiMIMO = num;
    }

    public void setWiredConnected(boolean z10) {
        this.isWiredConnected = z10;
    }

    public void setWirelessVer(String str) {
        this.wirelessVer = str;
    }
}
