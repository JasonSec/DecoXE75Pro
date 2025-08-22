package com.tplink.tpm5.component.more.wan.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4LanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import java.io.Serializable;

public class WanIPv4Result implements Serializable {
    private static final long serialVersionUID = 6499635511296407458L;
    @SerializedName("lan")
    private IPv4LanBean iPv4LanBean;
    @SerializedName("wan")
    private IPv4WanBean iPv4WanBean;

    public WanIPv4Result() {
    }

    public WanIPv4Result(IPv4WanBean iPv4WanBean2, IPv4LanBean iPv4LanBean2) {
        this.iPv4WanBean = iPv4WanBean2;
        this.iPv4LanBean = iPv4LanBean2;
    }

    public IPv4InfoBean asIPv4InfoBean() {
        IPv4InfoBean iPv4InfoBean = new IPv4InfoBean();
        iPv4InfoBean.setIPv4WanBean(this.iPv4WanBean);
        iPv4InfoBean.setIPv4LanBean(this.iPv4LanBean);
        return iPv4InfoBean;
    }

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
