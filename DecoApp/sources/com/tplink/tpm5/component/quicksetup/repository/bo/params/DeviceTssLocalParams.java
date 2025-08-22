package com.tplink.tpm5.component.quicksetup.repository.bo.params;

import java.util.List;

public class DeviceTssLocalParams {
    private List<String> tssReportResp;

    public DeviceTssLocalParams(List<String> list) {
        this.tssReportResp = list;
    }

    public List<String> getTssReportResp() {
        return this.tssReportResp;
    }

    public void setTssReportResp(List<String> list) {
        this.tssReportResp = list;
    }
}
