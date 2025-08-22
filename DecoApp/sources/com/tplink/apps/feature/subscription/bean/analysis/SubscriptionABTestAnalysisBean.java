package com.tplink.apps.feature.subscription.bean.analysis;

import androidx.annotation.NonNull;
import com.tplink.apps.data.subscription.model.SubscriptionABTestBean;
import java.util.List;
import rd.b;

public class SubscriptionABTestAnalysisBean {
    private String countryCode;
    private String deviceModel;
    private long duration;
    private String entry;
    private Boolean isTrial;
    private String page;
    private String testId;
    private List<String> variableList;

    public SubscriptionABTestAnalysisBean() {
    }

    public SubscriptionABTestAnalysisBean(long j10, SubscriptionABTestBean subscriptionABTestBean, String str, String str2, String str3, String str4) {
        this.duration = j10;
        this.isTrial = Boolean.valueOf(subscriptionABTestBean.isSupportFreeTrial());
        this.variableList = subscriptionABTestBean.getVariableList();
        this.countryCode = str;
        this.deviceModel = str2;
        this.page = str3;
        this.entry = str4;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getEntry() {
        return this.entry;
    }

    public String getPage() {
        return this.page;
    }

    public String getTestId() {
        return this.testId;
    }

    public Boolean getTrial() {
        return this.isTrial;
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

    public void setDuration(long j10) {
        this.duration = j10;
    }

    public void setEntry(String str) {
        this.entry = str;
    }

    public void setPage(String str) {
        this.page = str;
    }

    public void setTestId(String str) {
        this.testId = str;
    }

    public void setTrial(Boolean bool) {
        this.isTrial = bool;
    }

    public void setVariableList(List<String> list) {
        this.variableList = list;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
