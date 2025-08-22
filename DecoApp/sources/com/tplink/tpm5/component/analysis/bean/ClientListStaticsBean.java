package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;

public class ClientListStaticsBean {
    @SerializedName("entertainment")
    private int entertainmentCount;
    @SerializedName("iot_device")
    private int iotDeviceCount;
    @SerializedName("laptop")
    private int laptopCount;
    @SerializedName("other")
    private int otherCount;
    @SerializedName("pc")
    private int pcCount;
    @SerializedName("phone")
    private int phoneCount;
    @SerializedName("tablet")
    private int tabletCount;

    public int getEntertainmentCount() {
        return this.entertainmentCount;
    }

    public int getIotDeviceCount() {
        return this.iotDeviceCount;
    }

    public int getLaptopCount() {
        return this.laptopCount;
    }

    public int getOtherCount() {
        return this.otherCount;
    }

    public int getPcCount() {
        return this.pcCount;
    }

    public int getPhoneCount() {
        return this.phoneCount;
    }

    public int getTabletCount() {
        return this.tabletCount;
    }

    public void setEntertainmentCount(int i10) {
        this.entertainmentCount = i10;
    }

    public void setIotDeviceCount(int i10) {
        this.iotDeviceCount = i10;
    }

    public void setLaptopCount(int i10) {
        this.laptopCount = i10;
    }

    public void setOtherCount(int i10) {
        this.otherCount = i10;
    }

    public void setPcCount(int i10) {
        this.pcCount = i10;
    }

    public void setPhoneCount(int i10) {
        this.phoneCount = i10;
    }

    public void setTabletCount(int i10) {
        this.tabletCount = i10;
    }
}
