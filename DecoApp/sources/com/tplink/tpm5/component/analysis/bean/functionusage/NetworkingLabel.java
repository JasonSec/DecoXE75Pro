package com.tplink.tpm5.component.analysis.bean.functionusage;

import com.tplink.tpm5.component.analysis.repository.bo.DataAnalysisInfo;

public class NetworkingLabel extends BaseUsageLabel {
    private DataAnalysisInfo data;

    public NetworkingLabel(String str, String str2, UserRole userRole, DataAnalysisInfo dataAnalysisInfo) {
        super(str, str2, userRole);
        this.data = dataAnalysisInfo;
    }

    public DataAnalysisInfo getData() {
        return this.data;
    }

    public void setData(DataAnalysisInfo dataAnalysisInfo) {
        this.data = dataAnalysisInfo;
    }
}
