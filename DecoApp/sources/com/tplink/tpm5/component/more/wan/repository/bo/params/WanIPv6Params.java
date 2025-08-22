package com.tplink.tpm5.component.more.wan.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6LanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean;
import java.io.Serializable;

public class WanIPv6Params implements Serializable {
    private static final long serialVersionUID = -9176500991823485966L;
    @SerializedName("lan")
    private IPv6LanBean iPv6LanBean;
    @SerializedName("wan")
    private IPv6WanBean iPv6WanBean;
    @SerializedName("enable_ipv6")
    private boolean isEnableIPv6;

    public IPv6LanBean getIPv6LanBean() {
        return this.iPv6LanBean;
    }

    public IPv6WanBean getIPv6WanBean() {
        return this.iPv6WanBean;
    }

    public boolean isEnableIPv6() {
        return this.isEnableIPv6;
    }

    public void setEnableIPv6(boolean z10) {
        this.isEnableIPv6 = z10;
    }

    public void setIPv6LanBean(IPv6LanBean iPv6LanBean2) {
        this.iPv6LanBean = iPv6LanBean2;
    }

    public void setIPv6WanBean(IPv6WanBean iPv6WanBean2) {
        this.iPv6WanBean = iPv6WanBean2;
    }
}
