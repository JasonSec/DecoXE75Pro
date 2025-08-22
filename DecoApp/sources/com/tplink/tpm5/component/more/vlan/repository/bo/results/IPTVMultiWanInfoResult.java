package com.tplink.tpm5.component.more.vlan.repository.bo.results;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVMultiWanProfileBean;
import java.util.List;

public class IPTVMultiWanInfoResult {
    private boolean enable;
    @SerializedName("profile_count_max")
    private int profileCountMax;
    @SerializedName("support_dhcp_option60")
    private boolean supportDhcpOption60;
    @SerializedName("support_ipv4_dial_type")
    private List<String> supportIPv4DialType;
    @SerializedName("support_ipv6_dial_type")
    private List<String> supportIPv6DialType;
    @SerializedName("vendor_id_count_max")
    private Integer vendorIdCountMax;
    @SerializedName("wan_info")
    private IPTVMultiWanProfileBean wanInfo;

    public int getProfileCountMax() {
        return this.profileCountMax;
    }

    public List<String> getSupportIPv4DialType() {
        return this.supportIPv4DialType;
    }

    public List<String> getSupportIPv6DialType() {
        return this.supportIPv6DialType;
    }

    public Integer getVendorIdCountMax() {
        return this.vendorIdCountMax;
    }

    public IPTVMultiWanProfileBean getWanInfo() {
        return this.wanInfo;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isSupportDhcpOption60() {
        return this.supportDhcpOption60;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setProfileCountMax(int i10) {
        this.profileCountMax = i10;
    }

    public void setSupportDhcpOption60(boolean z10) {
        this.supportDhcpOption60 = z10;
    }

    public void setSupportIPv4DialType(List<String> list) {
        this.supportIPv4DialType = list;
    }

    public void setSupportIPv6DialType(List<String> list) {
        this.supportIPv6DialType = list;
    }

    public void setVendorIdCountMax(Integer num) {
        this.vendorIdCountMax = num;
    }

    public void setWanInfo(IPTVMultiWanProfileBean iPTVMultiWanProfileBean) {
        this.wanInfo = iPTVMultiWanProfileBean;
    }
}
