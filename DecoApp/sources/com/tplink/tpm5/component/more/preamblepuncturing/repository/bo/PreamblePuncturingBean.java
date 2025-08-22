package com.tplink.tpm5.component.more.preamblepuncturing.repository.bo;

public class PreamblePuncturingBean {
    private boolean enable;

    public PreamblePuncturingBean() {
    }

    public PreamblePuncturingBean(boolean z10) {
        this.enable = z10;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }
}
