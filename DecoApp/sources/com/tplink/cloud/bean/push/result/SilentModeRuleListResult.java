package com.tplink.cloud.bean.push.result;

import com.tplink.cloud.bean.push.SilentModeRule;
import java.util.List;

public class SilentModeRuleListResult {
    private int currentIndex;
    private boolean hasNext;
    private List<SilentModeRule> rules;
    private int total;
    private String zoneId;

    public int getCurrentIndex() {
        return this.currentIndex;
    }

    public List<SilentModeRule> getRules() {
        return this.rules;
    }

    public int getTotal() {
        return this.total;
    }

    public String getZoneId() {
        return this.zoneId;
    }

    public boolean isHasNext() {
        return this.hasNext;
    }

    public void setCurrentIndex(int i10) {
        this.currentIndex = i10;
    }

    public void setHasNext(boolean z10) {
        this.hasNext = z10;
    }

    public void setRules(List<SilentModeRule> list) {
        this.rules = list;
    }

    public void setTotal(int i10) {
        this.total = i10;
    }

    public void setZoneId(String str) {
        this.zoneId = str;
    }
}
