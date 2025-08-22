package com.tplink.tpm5.component.analysis.bean;

import rd.b;

public class FastRoamingAnalysisBean {
    private boolean enable;
    private SaveResultType saveResult;

    public FastRoamingAnalysisBean() {
    }

    public FastRoamingAnalysisBean(boolean z10, SaveResultType saveResultType) {
        this.enable = z10;
        this.saveResult = saveResultType;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public String toString() {
        return b.a().z(this);
    }
}
