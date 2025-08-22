package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo;

public class SafeSearchBean {
    private boolean enable;

    public SafeSearchBean() {
    }

    public SafeSearchBean(boolean z10) {
        this.enable = z10;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }
}
