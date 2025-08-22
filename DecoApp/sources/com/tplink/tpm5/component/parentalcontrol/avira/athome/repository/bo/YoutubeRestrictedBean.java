package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo;

public class YoutubeRestrictedBean {
    private boolean enable;

    public YoutubeRestrictedBean() {
    }

    public YoutubeRestrictedBean(boolean z10) {
        this.enable = z10;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }
}
