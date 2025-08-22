package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class Norton360PurchaseAnalysisBean {
    private int state;

    public Norton360PurchaseAnalysisBean(int i10) {
        this.state = i10;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i10) {
        this.state = i10;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
