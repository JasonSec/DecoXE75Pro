package com.tplink.tpm5.component.more.vlan.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneBean;
import com.tplink.tpm5.component.more.wan.repository.bo.InternetProfileInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.VlanInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv6Result;
import java.io.Serializable;

public class IPTVMultiWanProfileBean implements Serializable {
    private static final long serialVersionUID = -7193510467955977660L;
    @SerializedName("iptv_info")
    private VlanBean iptvInfo;
    @SerializedName("ipv4_info")
    private WanIPv4Result ipv4Info;
    @SerializedName("ipv6_info")
    private WanIPv6Result ipv6Info;
    @SerializedName("mac_clone_info")
    private MacCloneBean macCloneBean;
    @SerializedName("profile_info")
    private InternetProfileInfoBean profileInfo;
    @SerializedName("vlan_info")
    private VlanInfoBean vlanInfo;

    public IPTVMultiWanProfileBean() {
    }

    public IPTVMultiWanProfileBean(InternetProfileInfoBean internetProfileInfoBean, VlanInfoBean vlanInfoBean, MacCloneBean macCloneBean2, WanIPv4Result wanIPv4Result, WanIPv6Result wanIPv6Result, VlanBean vlanBean) {
        this.profileInfo = internetProfileInfoBean;
        this.vlanInfo = vlanInfoBean;
        this.macCloneBean = macCloneBean2;
        this.ipv4Info = wanIPv4Result;
        this.ipv6Info = wanIPv6Result;
        this.iptvInfo = vlanBean;
    }

    public VlanBean getIptvInfo() {
        return this.iptvInfo;
    }

    public WanIPv4Result getIpv4Info() {
        return this.ipv4Info;
    }

    public WanIPv6Result getIpv6Info() {
        return this.ipv6Info;
    }

    public MacCloneBean getMacCloneBean() {
        return this.macCloneBean;
    }

    public InternetProfileInfoBean getProfileInfo() {
        return this.profileInfo;
    }

    public VlanInfoBean getVlanInfo() {
        return this.vlanInfo;
    }

    public void merge(IPTVMultiWanProfileBean iPTVMultiWanProfileBean) {
        InternetProfileInfoBean internetProfileInfoBean = iPTVMultiWanProfileBean.profileInfo;
        if (!(internetProfileInfoBean == null || internetProfileInfoBean.getProfileName() == null)) {
            this.profileInfo.setProfileName(iPTVMultiWanProfileBean.profileInfo.getProfileName());
        }
        VlanInfoBean vlanInfoBean = iPTVMultiWanProfileBean.vlanInfo;
        if (vlanInfoBean != null) {
            this.vlanInfo = vlanInfoBean;
        }
        MacCloneBean macCloneBean2 = iPTVMultiWanProfileBean.macCloneBean;
        if (macCloneBean2 != null) {
            this.macCloneBean = macCloneBean2;
        }
        WanIPv4Result wanIPv4Result = iPTVMultiWanProfileBean.ipv4Info;
        if (wanIPv4Result != null) {
            this.ipv4Info = wanIPv4Result;
        }
        WanIPv6Result wanIPv6Result = iPTVMultiWanProfileBean.ipv6Info;
        if (wanIPv6Result != null) {
            this.ipv6Info = wanIPv6Result;
        }
        VlanBean vlanBean = iPTVMultiWanProfileBean.iptvInfo;
        if (vlanBean != null) {
            this.iptvInfo = vlanBean;
        }
    }

    public void setIptvInfo(VlanBean vlanBean) {
        this.iptvInfo = vlanBean;
    }

    public void setIpv4Info(WanIPv4Result wanIPv4Result) {
        this.ipv4Info = wanIPv4Result;
    }

    public void setIpv6Info(WanIPv6Result wanIPv6Result) {
        this.ipv6Info = wanIPv6Result;
    }

    public void setMacCloneBean(MacCloneBean macCloneBean2) {
        this.macCloneBean = macCloneBean2;
    }

    public void setProfileInfo(InternetProfileInfoBean internetProfileInfoBean) {
        this.profileInfo = internetProfileInfoBean;
    }

    public void setVlanInfo(VlanInfoBean vlanInfoBean) {
        this.vlanInfo = vlanInfoBean;
    }
}
