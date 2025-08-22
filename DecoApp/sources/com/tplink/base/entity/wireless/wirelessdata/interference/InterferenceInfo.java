package com.tplink.base.entity.wireless.wirelessdata.interference;

import java.io.Serializable;

public class InterferenceInfo implements Serializable {
    private String band;
    private InterferenceData interferenceData;

    public InterferenceInfo() {
    }

    public InterferenceInfo(String str, InterferenceData interferenceData2) {
        this.band = str;
        this.interferenceData = interferenceData2;
    }

    public String getBand() {
        return this.band;
    }

    public InterferenceData getInterferenceData() {
        return this.interferenceData;
    }

    public void setBand(String str) {
        this.band = str;
    }

    public void setInterferenceData(InterferenceData interferenceData2) {
        this.interferenceData = interferenceData2;
    }
}
