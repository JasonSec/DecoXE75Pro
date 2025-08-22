package com.tplink.tpm5.component.antivirus.avira.reposity.bo;

import java.io.Serializable;

public class AntivirusResult implements Serializable {
    private boolean enable;

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }
}
