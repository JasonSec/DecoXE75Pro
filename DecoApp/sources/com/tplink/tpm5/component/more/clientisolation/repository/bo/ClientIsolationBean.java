package com.tplink.tpm5.component.more.clientisolation.repository.bo;

public class ClientIsolationBean {
    private Boolean enable;

    public ClientIsolationBean() {
    }

    public ClientIsolationBean(boolean z10) {
        this.enable = Boolean.valueOf(z10);
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public boolean isEnable() {
        Boolean bool = this.enable;
        return bool != null && bool.booleanValue();
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }
}
