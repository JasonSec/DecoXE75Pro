package com.tplink.tpm5.component.analysis.bean;

import rd.b;

public class SmsSumAnalysisBean {
    private String boxType;
    private int sum;

    public SmsSumAnalysisBean(String str, int i10) {
        this.boxType = str;
        this.sum = i10;
    }

    public String getBoxType() {
        return this.boxType;
    }

    public int getSum() {
        return this.sum;
    }

    public void setBoxType(String str) {
        this.boxType = str;
    }

    public void setSum(int i10) {
        this.sum = i10;
    }

    public String toString() {
        return b.a().z(this);
    }
}
