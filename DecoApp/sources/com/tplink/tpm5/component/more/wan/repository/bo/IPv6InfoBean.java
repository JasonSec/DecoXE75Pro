package com.tplink.tpm5.component.more.wan.repository.bo;

import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6LanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean;
import java.io.Serializable;

public class IPv6InfoBean implements Serializable {
    private boolean enable;
    private IPv6LanBean iPv6LanBean;
    private IPv6WanBean iPv6WanBean;

    public IPv6LanBean getIPv6LanBean() {
        return this.iPv6LanBean;
    }

    public IPv6WanBean getIPv6WanBean() {
        return this.iPv6WanBean;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setIPv6LanBean(IPv6LanBean iPv6LanBean2) {
        this.iPv6LanBean = iPv6LanBean2;
    }

    public void setIPv6WanBean(IPv6WanBean iPv6WanBean2) {
        this.iPv6WanBean = iPv6WanBean2;
    }
}
