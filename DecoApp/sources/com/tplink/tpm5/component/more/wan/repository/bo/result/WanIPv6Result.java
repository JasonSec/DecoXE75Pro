package com.tplink.tpm5.component.more.wan.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6LanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean;
import java.io.Serializable;

public class WanIPv6Result implements Serializable {
    private static final long serialVersionUID = -3744364012889694844L;
    @SerializedName("lan")
    private IPv6LanBean iPv6LanBean;
    @SerializedName("wan")
    private IPv6WanBean iPv6WanBean;
    @SerializedName("enable_ipv6")
    private boolean isEnableIPv6;

    public WanIPv6Result() {
    }

    public WanIPv6Result(boolean z10, IPv6WanBean iPv6WanBean2, IPv6LanBean iPv6LanBean2) {
        this.isEnableIPv6 = z10;
        this.iPv6WanBean = iPv6WanBean2;
        this.iPv6LanBean = iPv6LanBean2;
    }

    public IPv6InfoBean asIPv6InfoBean() {
        IPv6InfoBean iPv6InfoBean = new IPv6InfoBean();
        iPv6InfoBean.setEnable(this.isEnableIPv6);
        iPv6InfoBean.setIPv6WanBean(this.iPv6WanBean);
        iPv6InfoBean.setIPv6LanBean(this.iPv6LanBean);
        return iPv6InfoBean;
    }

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
