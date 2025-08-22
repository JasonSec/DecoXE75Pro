package com.tplink.tpm5.component.more.lan.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean;

public class LanIPParam {
    @SerializedName("lan_ip")
    private LanIPBean lanIPBean;

    public LanIPParam() {
    }

    public LanIPParam(LanIPBean lanIPBean2) {
        this.lanIPBean = lanIPBean2;
    }

    public LanIPBean getLanIPBean() {
        return this.lanIPBean;
    }

    public void setLanIPBean(LanIPBean lanIPBean2) {
        this.lanIPBean = lanIPBean2;
    }
}
