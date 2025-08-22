package com.tplink.tpm5.component.analysis.repository.bo;

import com.google.gson.annotations.SerializedName;

public class BaseAnalysisBean {
    @SerializedName(alternate = {"a"}, value = "all")
    private int all;
    @SerializedName(alternate = {"n"}, value = "network")
    private int network;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseAnalysisBean baseAnalysisBean = (BaseAnalysisBean) obj;
        if (this.all != baseAnalysisBean.all) {
            return false;
        }
        return this.network == baseAnalysisBean.network;
    }

    public int getAll() {
        return this.all;
    }

    public int getNetwork() {
        return this.network;
    }

    public int hashCode() {
        return (this.all * 31) + this.network;
    }

    public void setAll(int i10) {
        this.all = i10;
    }

    public void setNetwork(int i10) {
        this.network = i10;
    }
}
