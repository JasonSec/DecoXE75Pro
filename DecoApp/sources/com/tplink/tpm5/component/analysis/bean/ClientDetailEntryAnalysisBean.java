package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class ClientDetailEntryAnalysisBean {
    private String entry;

    public ClientDetailEntryAnalysisBean(String str) {
        this.entry = str;
    }

    public String getEntry() {
        return this.entry;
    }

    public void setEntry(String str) {
        this.entry = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
