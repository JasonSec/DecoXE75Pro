package com.tplink.nbu.bean.homecare;

import java.io.Serializable;
import java.util.List;

public class SmartBean implements Serializable {
    private List<SmartInfoBean> ruleList;
    private int totalCount;

    public List<SmartInfoBean> getRuleList() {
        return this.ruleList;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setRuleList(List<SmartInfoBean> list) {
        this.ruleList = list;
    }

    public void setTotalCount(int i10) {
        this.totalCount = i10;
    }
}
