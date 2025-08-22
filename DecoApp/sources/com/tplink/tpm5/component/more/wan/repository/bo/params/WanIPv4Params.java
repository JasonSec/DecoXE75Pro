package com.tplink.tpm5.component.more.wan.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import java.io.Serializable;

public class WanIPv4Params implements Serializable {
    private static final long serialVersionUID = 5201282925477344620L;
    @SerializedName("wan")
    private IPv4WanBean iPv4WanBean;

    public IPv4WanBean getIPv4WanBean() {
        return this.iPv4WanBean;
    }

    public void setPv4WanBean(IPv4WanBean iPv4WanBean2) {
        this.iPv4WanBean = iPv4WanBean2;
    }
}
