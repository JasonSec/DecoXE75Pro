package com.tplink.apps.feature.smart.management.client.bean.analysis;

import androidx.annotation.NonNull;
import rd.b;

public class IoTClientDetailEntryAnalysisBean {
    private String entry;

    public IoTClientDetailEntryAnalysisBean(String str) {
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
