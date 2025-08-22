package com.tplink.nbu.bean.abtest;

import com.tplink.nbu.define.AbTestOriginal;
import java.util.List;

public class AbTestInfoResult {
    private boolean isTracking;
    private String newToken;
    private List<String> variableList;

    public int getAbTestFreeTrialDate() {
        List<String> list = this.variableList;
        return (list == null || !list.contains(AbTestOriginal.ORIGINAL)) ? 0 : -1;
    }

    public String getNewToken() {
        return this.newToken;
    }

    public List<String> getVariableList() {
        return this.variableList;
    }

    public boolean isSupportFreeTrial() {
        return getAbTestFreeTrialDate() != -1;
    }

    public boolean isTracking() {
        return this.isTracking;
    }

    public void setNewToken(String str) {
        this.newToken = str;
    }

    public void setTracking(boolean z10) {
        this.isTracking = z10;
    }

    public void setVariableList(List<String> list) {
        this.variableList = list;
    }
}
