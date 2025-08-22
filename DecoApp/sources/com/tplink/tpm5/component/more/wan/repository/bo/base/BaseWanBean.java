package com.tplink.tpm5.component.more.wan.repository.bo.base;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;

public class BaseWanBean {
    @SerializedName("ip_info")
    private IPInfoBean ipInfoBean;
    @SerializedName("dial_type")
    private EnumWanConnectType wanConnectType;

    public IPInfoBean getIpInfoBean() {
        return this.ipInfoBean;
    }

    public EnumWanConnectType getWanConnectType() {
        return this.wanConnectType;
    }

    public void setIpInfoBean(IPInfoBean iPInfoBean) {
        this.ipInfoBean = iPInfoBean;
    }

    public void setWanConnectType(EnumWanConnectType enumWanConnectType) {
        this.wanConnectType = enumWanConnectType;
    }
}
