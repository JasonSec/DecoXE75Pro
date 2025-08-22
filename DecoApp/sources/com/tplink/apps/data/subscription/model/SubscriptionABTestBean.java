package com.tplink.apps.data.subscription.model;

import androidx.annotation.Keep;
import com.tplink.nbu.define.AbTestOriginal;
import java.util.List;

@Keep
public class SubscriptionABTestBean {
    private Boolean isTracking;
    private String testId;
    private List<String> variableList;

    public SubscriptionABTestBean(String str, List<String> list, boolean z10) {
        this.testId = str;
        this.variableList = list;
        this.isTracking = Boolean.valueOf(z10);
    }

    public String getTestId() {
        return this.testId;
    }

    public Boolean getTracking() {
        return this.isTracking;
    }

    public List<String> getVariableList() {
        return this.variableList;
    }

    public boolean isSupportFreeTrial() {
        return !this.variableList.contains(AbTestOriginal.ORIGINAL);
    }

    public void setTestId(String str) {
        this.testId = str;
    }

    public void setTracking(Boolean bool) {
        this.isTracking = bool;
    }

    public void setVariableList(List<String> list) {
        this.variableList = list;
    }
}
