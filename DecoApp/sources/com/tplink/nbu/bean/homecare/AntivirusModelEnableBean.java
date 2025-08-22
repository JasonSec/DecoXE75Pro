package com.tplink.nbu.bean.homecare;

public class AntivirusModelEnableBean {
    private boolean intrusionPrevention;
    private boolean iotPrevention;
    private boolean webProtection;

    public boolean isIntrusionPrevention() {
        return this.intrusionPrevention;
    }

    public boolean isIotPrevention() {
        return this.iotPrevention;
    }

    public boolean isWebProtection() {
        return this.webProtection;
    }

    public void setIntrusionPrevention(boolean z10) {
        this.intrusionPrevention = z10;
    }

    public void setIotPrevention(boolean z10) {
        this.iotPrevention = z10;
    }

    public void setWebProtection(boolean z10) {
        this.webProtection = z10;
    }
}
