package com.tplink.tpm5.component.more.ofdma.repository.bo;

import java.io.Serializable;

public class OfdmaBean implements Serializable {
    private boolean enable;
    @OfdmaMode
    private String mode;

    public OfdmaBean() {
    }

    public OfdmaBean(boolean z10) {
        this.enable = z10;
    }

    public OfdmaBean(boolean z10, @OfdmaMode String str) {
        this.enable = z10;
        this.mode = str;
    }

    @OfdmaMode
    public String getMode() {
        return this.mode;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setMode(@OfdmaMode String str) {
        this.mode = str;
    }
}
