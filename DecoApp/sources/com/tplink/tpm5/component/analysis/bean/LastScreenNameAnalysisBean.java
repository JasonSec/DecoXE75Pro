package com.tplink.tpm5.component.analysis.bean;

import rd.b;

public class LastScreenNameAnalysisBean {
    private String lastScreenName;

    public LastScreenNameAnalysisBean(String str) {
        this.lastScreenName = str;
    }

    public String getLastScreenName() {
        return this.lastScreenName;
    }

    public void setLastScreenName(String str) {
        this.lastScreenName = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
