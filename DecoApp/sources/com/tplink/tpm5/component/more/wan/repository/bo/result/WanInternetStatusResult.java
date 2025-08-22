package com.tplink.tpm5.component.more.wan.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanLinkStatus;
import com.tplink.tpm5.component.more.wan.repository.bo.base.InternetStatusBean;

public class WanInternetStatusResult {
    @SerializedName("ipv4")
    private InternetStatusBean iPv4StatusBean;
    @SerializedName("ipv6")
    private InternetStatusBean iPv6StatusBean;
    @SerializedName("link_status")
    private EnumWanLinkStatus linkStatus;

    public InternetStatusBean getIPv4StatusBean() {
        return this.iPv4StatusBean;
    }

    public InternetStatusBean getIPv6StatusBean() {
        return this.iPv6StatusBean;
    }

    public EnumWanLinkStatus getLinkStatus() {
        return this.linkStatus;
    }

    public void setIPv4StatusBean(InternetStatusBean internetStatusBean) {
        this.iPv4StatusBean = internetStatusBean;
    }

    public void setIPv6StatusBean(InternetStatusBean internetStatusBean) {
        this.iPv6StatusBean = internetStatusBean;
    }

    public void setLinkStatus(EnumWanLinkStatus enumWanLinkStatus) {
        this.linkStatus = enumWanLinkStatus;
    }
}
