package com.tplink.tpm5.component.analysis.repository.bo.result;

import com.tplink.tpm5.component.analysis.repository.bo.DataAnalysisInfo;

public class DataAnalysisResult {
    private DataAnalysisInfo data;
    private String name;

    public DataAnalysisInfo getData() {
        return this.data;
    }

    public String getName() {
        return this.name;
    }

    public void setData(DataAnalysisInfo dataAnalysisInfo) {
        this.data = dataAnalysisInfo;
    }

    public void setName(String str) {
        this.name = str;
    }
}
