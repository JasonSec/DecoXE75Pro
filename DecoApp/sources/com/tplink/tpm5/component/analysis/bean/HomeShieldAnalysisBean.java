package com.tplink.tpm5.component.analysis.bean;

public class HomeShieldAnalysisBean {
    private Boolean isPurchased;
    private String version;

    public HomeShieldAnalysisBean() {
    }

    public HomeShieldAnalysisBean(String str) {
        this.version = str;
        this.isPurchased = null;
    }

    public HomeShieldAnalysisBean(String str, Boolean bool) {
        this.version = str;
        this.isPurchased = bool;
    }

    public Boolean getPurchased() {
        return this.isPurchased;
    }

    public String getVersion() {
        return this.version;
    }

    public void setPurchased(Boolean bool) {
        this.isPurchased = bool;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
