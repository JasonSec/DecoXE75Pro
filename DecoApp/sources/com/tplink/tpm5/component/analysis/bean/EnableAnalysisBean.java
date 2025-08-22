package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class EnableAnalysisBean {
    private boolean enable;

    public EnableAnalysisBean() {
    }

    public EnableAnalysisBean(boolean z10) {
        this.enable = z10;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
