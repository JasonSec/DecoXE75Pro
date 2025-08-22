package com.tplink.tpm5.component.analysis.bean;

import rd.b;

public class UserRatingAnalysisBean {
    private String entry;
    private Integer star;

    public UserRatingAnalysisBean(String str) {
        this.entry = str;
    }

    public UserRatingAnalysisBean(String str, Integer num) {
        this.entry = str;
        this.star = num;
    }

    public String getEntry() {
        return this.entry;
    }

    public Integer getStar() {
        return this.star;
    }

    public void setEntry(String str) {
        this.entry = str;
    }

    public void setStar(Integer num) {
        this.star = num;
    }

    public String toString() {
        return b.a().z(this);
    }
}
