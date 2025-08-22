package com.tplink.tpm5.component.analysis.bean;

import java.util.List;

public class WhiteListAnalysisBean {
    private String version;
    private List<String> whitelist;

    public WhiteListAnalysisBean(List<String> list, String str) {
        this.whitelist = list;
        this.version = str;
    }

    public String getVersion() {
        return this.version;
    }

    public List<String> getWhitelist() {
        return this.whitelist;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public void setWhitelist(List<String> list) {
        this.whitelist = list;
    }
}
