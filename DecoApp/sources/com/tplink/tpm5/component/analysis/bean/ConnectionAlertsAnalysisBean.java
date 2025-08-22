package com.tplink.tpm5.component.analysis.bean;

import rd.b;

public class ConnectionAlertsAnalysisBean {
    private boolean enable;
    private String via;

    public ConnectionAlertsAnalysisBean() {
    }

    public ConnectionAlertsAnalysisBean(boolean z10, int i10) {
        this.enable = z10;
        this.via = i10 == 1 ? "notification" : "emails";
    }

    public String getVia() {
        return this.via;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setVia(String str) {
        this.via = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
