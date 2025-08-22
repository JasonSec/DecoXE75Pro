package com.tplink.tpm5.component.analysis.bean;

public class ThirdPartyVpnEntryAnalysisBean {
    private String entry;
    private Boolean success;

    public ThirdPartyVpnEntryAnalysisBean() {
    }

    public ThirdPartyVpnEntryAnalysisBean(String str) {
        this.entry = str;
    }

    public ThirdPartyVpnEntryAnalysisBean(String str, Boolean bool) {
        this.entry = str;
        this.success = bool;
    }

    public String getEntry() {
        return this.entry;
    }

    public Boolean getSuccess() {
        return this.success;
    }

    public void setEntry(String str) {
        this.entry = str;
    }

    public void setSuccess(Boolean bool) {
        this.success = bool;
    }
}
