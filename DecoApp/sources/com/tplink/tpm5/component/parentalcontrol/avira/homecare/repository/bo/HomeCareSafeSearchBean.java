package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo;

public class HomeCareSafeSearchBean {
    private boolean enable;

    public HomeCareSafeSearchBean() {
    }

    public HomeCareSafeSearchBean(boolean z10) {
        this.enable = z10;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }
}
