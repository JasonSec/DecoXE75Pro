package com.tplink.apps.data.iot.client.model.network;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class SimpleClientSignalLevelBean implements Serializable, Cloneable {
    private static final long serialVersionUID = 2634603047769059808L;
    @SerializedName("band2+band5+band6")
    private int band256G;
    @SerializedName("band2+band5")
    private int band25G;
    @SerializedName("band2+band6")
    private int band26G;
    @SerializedName("band2_4")
    private int band2G4;
    @SerializedName("band5+band6")
    private int band56G;
    @SerializedName("band5")
    private int band5G;
    @SerializedName("band5_1")
    private int band5G1;
    @SerializedName("band5_2")
    private int band5G2;
    @SerializedName("band6")
    private int band6G;
    @SerializedName("band6_2")
    private int band6G2;

    public SimpleClientSignalLevelBean clone() {
        try {
            return (SimpleClientSignalLevelBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public int getBand256G() {
        return this.band256G;
    }

    public int getBand25G() {
        return this.band25G;
    }

    public int getBand26G() {
        return this.band26G;
    }

    public int getBand2G4() {
        return this.band2G4;
    }

    public int getBand56G() {
        return this.band56G;
    }

    public int getBand5G() {
        return this.band5G;
    }

    public int getBand5G1() {
        return this.band5G1;
    }

    public int getBand5G2() {
        return this.band5G2;
    }

    public int getBand6G() {
        return this.band6G;
    }

    public int getBand6G2() {
        return this.band6G2;
    }

    public void setBand256G(int i10) {
        this.band256G = i10;
    }

    public void setBand25G(int i10) {
        this.band25G = i10;
    }

    public void setBand26G(int i10) {
        this.band26G = i10;
    }

    public void setBand2G4(int i10) {
        this.band2G4 = i10;
    }

    public void setBand56G(int i10) {
        this.band56G = i10;
    }

    public void setBand5G(int i10) {
        this.band5G = i10;
    }

    public void setBand5G1(int i10) {
        this.band5G1 = i10;
    }

    public void setBand5G2(int i10) {
        this.band5G2 = i10;
    }

    public void setBand6G(int i10) {
        this.band6G = i10;
    }

    public void setBand6G2(int i10) {
        this.band6G2 = i10;
    }
}
