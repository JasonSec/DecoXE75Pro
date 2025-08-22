package com.tplink.tpm5.component.analysis.bean.functionusage;

import rd.b;

public class AppearanceAnalysisBean {
    private String mode;

    public AppearanceAnalysisBean(int i10) {
        this.mode = turnAppCompatDelegateMode(i10);
    }

    private String turnAppCompatDelegateMode(int i10) {
        return i10 != 1 ? i10 != 2 ? "followSystem" : "dark" : "light";
    }

    public String getMode() {
        return this.mode;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
