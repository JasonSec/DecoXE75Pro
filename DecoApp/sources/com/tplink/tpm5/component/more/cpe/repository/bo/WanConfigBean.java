package com.tplink.tpm5.component.more.cpe.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import java.io.Serializable;

public class WanConfigBean implements Serializable {
    @SerializedName("ipv4_info")
    private IPInfoBean ipv4Info;
    @SerializedName("ipv6_info")
    private IPInfoBean ipv6Info;

    public IPInfoBean getIpv4Info() {
        return this.ipv4Info;
    }

    public IPInfoBean getIpv6Info() {
        return this.ipv6Info;
    }

    public void setIpv4Info(IPInfoBean iPInfoBean) {
        this.ipv4Info = iPInfoBean;
    }

    public void setIpv6Info(IPInfoBean iPInfoBean) {
        this.ipv6Info = iPInfoBean;
    }
}
