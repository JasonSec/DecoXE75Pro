package com.tplink.apps.feature.subscription.bean.analysis;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.util.List;
import rd.b;

@Keep
public class SubscriptionEntryAnalysisBean {
    private static final String PROVIDER_HOMECARE = "homecare";
    private static final String PROVIDER_HOMECARE_ADVANCED = "homecare_advanced";
    private static final String PROVIDER_NZVDF = "nzvdf";
    private static final String PROVIDER_RISE = "rise";
    private static final String PROVIDER_TM = "tm";
    private static final String PROVIDER_TPG = "tpg";
    private String countryCode;
    private String deviceModel;
    private String entry;
    private Boolean isTrial;
    private String testId;
    private String type;
    private String userId;
    private List<String> variableList;
    private String version;

    public SubscriptionEntryAnalysisBean() {
    }

    public SubscriptionEntryAnalysisBean(String str, String str2, String str3, String str4) {
        transVersion(str);
        this.entry = str2;
        this.userId = str3;
        this.type = str4;
    }

    private void transVersion(String str) {
        String str2 = PROVIDER_HOMECARE_ADVANCED;
        if (!str2.equals(str)) {
            str2 = "rise";
            if (!str2.equals(str)) {
                str2 = "nzvdf";
                if (!str2.equals(str)) {
                    str2 = "tpg";
                    if (!str2.equals(str)) {
                        str2 = PROVIDER_HOMECARE;
                        if (!str2.equals(str)) {
                            str2 = PROVIDER_TM;
                            if (!str2.equals(str)) {
                                this.version = "homeshield";
                                return;
                            }
                        }
                    }
                }
            }
        }
        this.version = str2;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getEntry() {
        return this.entry;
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

    public String getUserId() {
        return this.userId;
    }

    public List<String> getVariableList() {
        return this.variableList;
    }

    public String getVersion() {
        return this.version;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setEntry(String str) {
        this.entry = str;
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

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setVariableList(List<String> list) {
        this.variableList = list;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
