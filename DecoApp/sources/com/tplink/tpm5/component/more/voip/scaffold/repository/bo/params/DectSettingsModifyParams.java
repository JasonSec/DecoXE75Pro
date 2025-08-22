package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

public class DectSettingsModifyParams {
    private Boolean enable;
    private String pin;

    public Boolean getEnable() {
        return this.enable;
    }

    public String getPin() {
        return this.pin;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setPin(String str) {
        this.pin = str;
    }
}
