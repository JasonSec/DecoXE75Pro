package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import rd.b;

public class NetworkStatusAnalysisBean {
    @SerializedName("band2&5")
    private Boolean band2n5;
    private Boolean band6;
    private Boolean mlo;

    public NetworkStatusAnalysisBean() {
    }

    public NetworkStatusAnalysisBean(Boolean bool, Boolean bool2, Boolean bool3) {
        this.band2n5 = bool;
        this.band6 = bool2;
        this.mlo = bool3;
    }

    public Boolean getBand2n5() {
        return this.band2n5;
    }

    public Boolean getBand6() {
        return this.band6;
    }

    public Boolean getMlo() {
        return this.mlo;
    }

    public void setBand2n5(Boolean bool) {
        this.band2n5 = bool;
    }

    public void setBand6(Boolean bool) {
        this.band6 = bool;
    }

    public void setMlo(Boolean bool) {
        this.mlo = bool;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
