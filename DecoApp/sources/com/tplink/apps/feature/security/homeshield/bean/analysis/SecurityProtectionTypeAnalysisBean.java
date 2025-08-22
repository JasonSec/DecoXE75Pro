package com.tplink.apps.feature.security.homeshield.bean.analysis;

import androidx.annotation.NonNull;
import com.tplink.apps.data.security.homeshield.model.j;
import java.util.List;
import rd.b;

public class SecurityProtectionTypeAnalysisBean {
    private String countryCode;
    private String deviceModel;
    private Boolean isTrial;
    private String testId;
    private String type;
    private List<String> variableList;

    public SecurityProtectionTypeAnalysisBean() {
    }

    public SecurityProtectionTypeAnalysisBean(String str) {
        this.type = str;
    }

    public SecurityProtectionTypeAnalysisBean(String str, j jVar) {
        this.type = str;
        this.variableList = jVar.h() == null ? null : jVar.h().getVariableList();
        this.isTrial = Boolean.valueOf(jVar.h() != null && jVar.h().isSupportFreeTrial());
        this.testId = jVar.k();
        this.countryCode = jVar.i();
        this.deviceModel = jVar.j();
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

    public Boolean getTrial() {
        return this.isTrial;
    }

    public String getType() {
        return this.type;
    }

    public List<String> getVariableList() {
        return this.variableList;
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

    public void setTrial(Boolean bool) {
        this.isTrial = bool;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setVariableList(List<String> list) {
        this.variableList = list;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
