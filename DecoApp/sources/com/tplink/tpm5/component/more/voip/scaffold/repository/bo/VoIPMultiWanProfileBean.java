package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneBean;
import com.tplink.tpm5.component.more.wan.repository.bo.VlanInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv6Result;
import java.io.Serializable;

public class VoIPMultiWanProfileBean implements Serializable {
    private static final long serialVersionUID = 8700875527137124986L;
    @SerializedName("ipv4_info")
    private WanIPv4Result ipv4Info;
    @SerializedName("ipv6_info")
    private WanIPv6Result ipv6Info;
    @SerializedName("mac_clone_info")
    private MacCloneBean macCloneBean;
    @SerializedName("profile_info")
    private VoIPProfileInfoBean profileInfo;
    @SerializedName("vlan_info")
    private VlanInfoBean vlanInfo;

    public VoIPMultiWanProfileBean() {
    }

    public VoIPMultiWanProfileBean(VoIPProfileInfoBean voIPProfileInfoBean, VlanInfoBean vlanInfoBean, MacCloneBean macCloneBean2, WanIPv4Result wanIPv4Result, WanIPv6Result wanIPv6Result) {
        this.profileInfo = voIPProfileInfoBean;
        this.vlanInfo = vlanInfoBean;
        this.macCloneBean = macCloneBean2;
        this.ipv4Info = wanIPv4Result;
        this.ipv6Info = wanIPv6Result;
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

    public VoIPProfileInfoBean getProfileInfo() {
        return this.profileInfo;
    }

    public VlanInfoBean getVlanInfo() {
        return this.vlanInfo;
    }

    public void merge(VoIPMultiWanProfileBean voIPMultiWanProfileBean) {
        if (voIPMultiWanProfileBean.profileInfo.getProfileName() != null) {
            this.profileInfo.setProfileName(voIPMultiWanProfileBean.profileInfo.getProfileName());
        }
        VlanInfoBean vlanInfoBean = voIPMultiWanProfileBean.vlanInfo;
        if (vlanInfoBean != null) {
            this.vlanInfo = vlanInfoBean;
        }
        MacCloneBean macCloneBean2 = voIPMultiWanProfileBean.macCloneBean;
        if (macCloneBean2 != null) {
            this.macCloneBean = macCloneBean2;
        }
        if (voIPMultiWanProfileBean.ipv4Info.getIPv4WanBean() != null) {
            this.ipv4Info.setIPv4WanBean(voIPMultiWanProfileBean.ipv4Info.getIPv4WanBean());
        }
        WanIPv6Result wanIPv6Result = voIPMultiWanProfileBean.ipv6Info;
        if (wanIPv6Result != null) {
            this.ipv6Info = wanIPv6Result;
        }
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

    public void setProfileInfo(VoIPProfileInfoBean voIPProfileInfoBean) {
        this.profileInfo = voIPProfileInfoBean;
    }

    public void setVlanInfo(VlanInfoBean vlanInfoBean) {
        this.vlanInfo = vlanInfoBean;
    }
}
