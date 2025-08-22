package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.ServiceInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean;
import java.io.Serializable;

public class QsWanIPv6Bean implements Serializable {
    private static final long serialVersionUID = 4491040239640732812L;
    @SerializedName("get_addr_type")
    private EnumIPv6AddressType addressType;
    @SerializedName("dial_type")
    private String dialType;
    @SerializedName("enable_auto_dns")
    private Boolean enableAutoDNS;
    @SerializedName("enable_ipv6")
    private Boolean enableIpv6;
    @SerializedName("enable_prefix_delegation")
    private Boolean enablePrefixDelegation;
    @SerializedName("enable_share_ipv4")
    private Boolean enableShareIPv4UserInfo;
    @SerializedName("ip_info")
    private IPInfoBean ipInfoBean;
    @SerializedName("lan_assigned_type")
    private EnumWanAssignedType lanAssignedType;
    @SerializedName("service_info")
    private ServiceInfoBean serviceInfoBean;
    @SerializedName("user_info")
    private UserInfoBean userInfoBean;

    public EnumIPv6AddressType getAddressType() {
        return this.addressType;
    }

    public String getDialType() {
        return this.dialType;
    }

    public Boolean getEnableAutoDNS() {
        return this.enableAutoDNS;
    }

    public Boolean getEnableIpv6() {
        return this.enableIpv6;
    }

    public Boolean getEnablePrefixDelegation() {
        return this.enablePrefixDelegation;
    }

    public Boolean getEnableShareIPv4UserInfo() {
        return this.enableShareIPv4UserInfo;
    }

    public IPInfoBean getIpInfoBean() {
        return this.ipInfoBean;
    }

    public EnumWanAssignedType getLanAssignedType() {
        return this.lanAssignedType;
    }

    public ServiceInfoBean getServiceInfoBean() {
        return this.serviceInfoBean;
    }

    public UserInfoBean getUserInfoBean() {
        return this.userInfoBean;
    }

    public void setAddressType(EnumIPv6AddressType enumIPv6AddressType) {
        this.addressType = enumIPv6AddressType;
    }

    public void setDialType(String str) {
        this.dialType = str;
    }

    public void setEnableAutoDNS(Boolean bool) {
        this.enableAutoDNS = bool;
    }

    public void setEnableIpv6(Boolean bool) {
        this.enableIpv6 = bool;
    }

    public void setEnablePrefixDelegation(Boolean bool) {
        this.enablePrefixDelegation = bool;
    }

    public void setEnableShareIPv4UserInfo(Boolean bool) {
        this.enableShareIPv4UserInfo = bool;
    }

    public void setIpInfoBean(IPInfoBean iPInfoBean) {
        this.ipInfoBean = iPInfoBean;
    }

    public void setLanAssignedType(EnumWanAssignedType enumWanAssignedType) {
        this.lanAssignedType = enumWanAssignedType;
    }

    public void setServiceInfoBean(ServiceInfoBean serviceInfoBean2) {
        this.serviceInfoBean = serviceInfoBean2;
    }

    public void setUserInfoBean(UserInfoBean userInfoBean2) {
        this.userInfoBean = userInfoBean2;
    }
}
