package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class Norton360CanaryAnalysisBean {
    private String countryCode;
    private String device;

    public Norton360CanaryAnalysisBean(String str, String str2) {
        this.countryCode = str;
        this.device = str2;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getDevice() {
        return this.device;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setDevice(String str) {
        this.device = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
