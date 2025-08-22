package com.tplink.tpm5.component.more.roaming.repository.bo;

public class FastRoamingBean {
    private Boolean enable;

    public FastRoamingBean() {
    }

    public FastRoamingBean(Boolean bool) {
        this.enable = bool;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }
}
