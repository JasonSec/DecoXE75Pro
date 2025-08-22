package com.tplink.libtpnetwork.mesh.repository.bo.device;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class DeviceSignalBean implements Serializable {
    @SerializedName("band2_4")
    private String band2G4;
    @SerializedName("band5")
    private String band5G;
    @SerializedName("band5_1")
    private String band5G1;
    @SerializedName("band5_2")
    private String band5G2;
    @SerializedName("band6")
    private String band6G;
    @SerializedName("band6_2")
    private String band6G2;

    public String getBand2G4() {
        return this.band2G4;
    }

    public String getBand5G() {
        return this.band5G;
    }

    public String getBand5G1() {
        return this.band5G1;
    }

    public String getBand5G2() {
        return this.band5G2;
    }

    public String getBand6G() {
        return this.band6G;
    }

    public String getBand6G2() {
        return this.band6G2;
    }

    public void setBand2G4(String str) {
        this.band2G4 = str;
    }

    public void setBand5G(String str) {
        this.band5G = str;
    }

    public void setBand5G1(String str) {
        this.band5G1 = str;
    }

    public void setBand5G2(String str) {
        this.band5G2 = str;
    }

    public void setBand6G(String str) {
        this.band6G = str;
    }

    public void setBand6G2(String str) {
        this.band6G2 = str;
    }
}
