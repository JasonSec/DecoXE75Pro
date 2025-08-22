package com.tplink.tpm5.component.more.wan.repository.bo;

import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4LanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import java.io.Serializable;

public class IPv4InfoBean implements Serializable, Cloneable {
    private IPv4LanBean iPv4LanBean;
    private IPv4WanBean iPv4WanBean;

    public IPv4LanBean getIPv4LanBean() {
        return this.iPv4LanBean;
    }

    public IPv4WanBean getIPv4WanBean() {
        return this.iPv4WanBean;
    }

    public void setIPv4LanBean(IPv4LanBean iPv4LanBean2) {
        this.iPv4LanBean = iPv4LanBean2;
    }

    public void setIPv4WanBean(IPv4WanBean iPv4WanBean2) {
        this.iPv4WanBean = iPv4WanBean2;
    }
}
