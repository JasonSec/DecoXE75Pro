package com.tplink.tpm5.component.quicksetup.repository.bo.result;

import java.util.List;

public class DeviceTssLocalResult {
    private List<String> tssReport;

    public List<String> getTssReport() {
        return this.tssReport;
    }

    public void setTssReport(List<String> list) {
        this.tssReport = list;
    }
}
