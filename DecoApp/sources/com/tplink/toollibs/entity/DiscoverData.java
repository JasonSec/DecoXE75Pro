package com.tplink.toollibs.entity;

public class DiscoverData {
    private String mAlias;
    private int mDataFrom;
    private int mDevType;
    private String mIP;
    private String mMac;
    private int mManufacturer;
    private String mModel;

    public DiscoverData(String str, String str2, String str3, String str4, int i10, int i11, int i12) {
        this.mIP = str;
        this.mMac = str2;
        this.mModel = str3;
        this.mAlias = str4;
        this.mDevType = i10;
        this.mDataFrom = i11;
        this.mManufacturer = i12;
    }

    public String getAlias() {
        return this.mAlias;
    }

    public int getDataFrom() {
        return this.mDataFrom;
    }

    public int getDevType() {
        return this.mDevType;
    }

    public String getIP() {
        return this.mIP;
    }

    public String getMac() {
        return this.mMac;
    }

    public int getManufacturer() {
        return this.mManufacturer;
    }

    public String getModel() {
        return this.mModel;
    }

    public String toString() {
        return "DiscoverData{mIP='" + this.mIP + '\'' + ", mMac='" + this.mMac + '\'' + ", mModel='" + this.mModel + '\'' + ", mAlias='" + this.mAlias + '\'' + ", mDevType=" + this.mDevType + ", mDataFrom=" + this.mDataFrom + ", mManufacturer=" + this.mManufacturer + '}';
    }
}
