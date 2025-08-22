package com.tplink.tpm5.component.more.dmz.repository.bo;

public class DMZSetting {
    private boolean enable;

    /* renamed from: ip  reason: collision with root package name */
    private String f62531ip;

    public DMZSetting() {
    }

    public DMZSetting(boolean z10, String str) {
        this.enable = z10;
        this.f62531ip = str;
    }

    public String getIp() {
        return this.f62531ip;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setIp(String str) {
        this.f62531ip = str;
    }
}
