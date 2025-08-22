package com.tplink.tpm5.component.analysis.repository.bo.params;

public class DataAnalysisSetParams {
    private Boolean enable;

    public DataAnalysisSetParams() {
        this.enable = null;
    }

    public DataAnalysisSetParams(Boolean bool) {
        this.enable = bool;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }
}
