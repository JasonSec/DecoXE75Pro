package com.tplink.tpm5.component.more.wan.repository.bo.base;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class IPv4LanBean implements Serializable {
    @SerializedName("ip_info")
    private IPInfoBean ipInfoBean;

    public IPv4LanBean() {
    }

    public IPv4LanBean(IPInfoBean iPInfoBean) {
        this.ipInfoBean = iPInfoBean;
    }

    public IPInfoBean getIpInfoBean() {
        return this.ipInfoBean;
    }

    public void setIpInfoBean(IPInfoBean iPInfoBean) {
        this.ipInfoBean = iPInfoBean;
    }
}
