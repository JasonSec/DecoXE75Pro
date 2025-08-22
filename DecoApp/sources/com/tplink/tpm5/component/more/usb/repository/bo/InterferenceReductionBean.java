package com.tplink.tpm5.component.more.usb.repository.bo;

import java.io.Serializable;

public class InterferenceReductionBean implements Serializable {
    private boolean enable;

    public InterferenceReductionBean() {
    }

    public InterferenceReductionBean(boolean z10) {
        this.enable = z10;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }
}
