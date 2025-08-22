package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class SignalLevelBean implements Serializable {
    @SerializedName("band2_4")
    private int band2G4;
    @SerializedName("band5")
    private int band5G;
    @SerializedName("band6")
    private int band6G;

    public int getBand2G4() {
        return this.band2G4;
    }

    public int getBand5G() {
        return this.band5G;
    }

    public int getBand6G() {
        return this.band6G;
    }

    public void setBand2G4(int i10) {
        this.band2G4 = i10;
    }

    public void setBand5G(int i10) {
        this.band5G = i10;
    }

    public void setBand6G(int i10) {
        this.band6G = i10;
    }
}
