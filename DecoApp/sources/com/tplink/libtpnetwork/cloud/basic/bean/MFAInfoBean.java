package com.tplink.libtpnetwork.cloud.basic.bean;

import androidx.annotation.Keep;

@Keep
public class MFAInfoBean {
    private int closeRiskCardCount;
    private boolean isFirstAccountRisk;
    private boolean isFirstUpdateMfa;

    public MFAInfoBean(boolean z10, boolean z11, int i10) {
        this.isFirstUpdateMfa = z10;
        this.isFirstAccountRisk = z11;
        this.closeRiskCardCount = i10;
    }

    public int getCloseRiskCardCount() {
        return this.closeRiskCardCount;
    }

    public boolean isFirstAccountRisk() {
        return this.isFirstAccountRisk;
    }

    public boolean isFirstUpdateMfa() {
        return this.isFirstUpdateMfa;
    }

    public void setCloseRiskCardCount(int i10) {
        this.closeRiskCardCount = i10;
    }

    public void setFirstAccountRisk(boolean z10) {
        this.isFirstAccountRisk = z10;
    }

    public void setFirstUpdateMfa(boolean z10) {
        this.isFirstUpdateMfa = z10;
    }
}
