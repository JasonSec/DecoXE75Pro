package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import java.util.List;
import rd.b;

public class ABTestAnalysisBean {
    private String countryCode;
    private String deviceModel;
    private boolean isTrial;
    private String testId;
    private List<String> variableList;

    public ABTestAnalysisBean(boolean z10, List<String> list, String str, String str2, String str3) {
        this.isTrial = z10;
        this.variableList = list;
        this.testId = str;
        this.countryCode = str2;
        this.deviceModel = str3;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getTestId() {
        return this.testId;
    }

    public List<String> getVariableList() {
        return this.variableList;
    }

    public boolean isTrial() {
        return this.isTrial;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setTestId(String str) {
        this.testId = str;
    }

    public void setTrial(boolean z10) {
        this.isTrial = z10;
    }

    public void setVariableList(List<String> list) {
        this.variableList = list;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
