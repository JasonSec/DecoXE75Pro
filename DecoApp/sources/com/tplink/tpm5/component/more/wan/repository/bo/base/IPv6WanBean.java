package com.tplink.tpm5.component.more.wan.repository.bo.base;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import java.io.Serializable;

public class IPv6WanBean implements Serializable {
    @SerializedName("get_addr_type")
    private EnumIPv6AddressType addressType;
    @SerializedName("enable_prefix_delegation")
    private Boolean enablePrefixDelegation;
    @SerializedName("ip_info")
    private IPInfoBean ipInfoBean;
    @SerializedName("enable_auto_dns")
    private Boolean isEnableAutoDNS;
    @SerializedName("enable_share_ipv4")
    private Boolean isEnableShareIPv4UserInfo;
    @SerializedName("service_info")
    private ServiceInfoBean serviceInfoBean;
    @SerializedName("session_up_time")
    private Long sessionUpTime;
    @SerializedName("user_info")
    private UserInfoBean userInfoBean;
    @SerializedName("dial_type")
    private EnumWanConnectType wanConnectType;

    public IPv6WanBean() {
    }

    public IPv6WanBean(EnumWanConnectType enumWanConnectType, IPInfoBean iPInfoBean, EnumIPv6AddressType enumIPv6AddressType, Boolean bool, Boolean bool2, UserInfoBean userInfoBean2, Boolean bool3, ServiceInfoBean serviceInfoBean2) {
        this.wanConnectType = enumWanConnectType;
        this.ipInfoBean = iPInfoBean;
        this.addressType = enumIPv6AddressType;
        this.isEnableAutoDNS = bool;
        this.isEnableShareIPv4UserInfo = bool2;
        this.userInfoBean = userInfoBean2;
        this.enablePrefixDelegation = bool3;
        this.serviceInfoBean = serviceInfoBean2;
    }

    public boolean enablePrefixDelegation() {
        Boolean bool = this.enablePrefixDelegation;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public EnumIPv6AddressType getAddressType() {
        return this.addressType;
    }

    public Boolean getEnableAutoDNS() {
        return this.isEnableAutoDNS;
    }

    public Boolean getEnablePrefixDelegation() {
        return this.enablePrefixDelegation;
    }

    public Boolean getEnableShareIPv4UserInfo() {
        return this.isEnableShareIPv4UserInfo;
    }

    public IPInfoBean getIpInfoBean() {
        return this.ipInfoBean;
    }

    public ServiceInfoBean getServiceInfoBean() {
        return this.serviceInfoBean;
    }

    public Long getSessionUpTime() {
        return this.sessionUpTime;
    }

    public UserInfoBean getUserInfoBean() {
        return this.userInfoBean;
    }

    public EnumWanConnectType getWanConnectType() {
        return this.wanConnectType;
    }

    public boolean isAutoDNS() {
        Boolean bool = this.isEnableAutoDNS;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public boolean isShareIPv4UserInfo() {
        Boolean bool = this.isEnableShareIPv4UserInfo;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public void setAddressType(EnumIPv6AddressType enumIPv6AddressType) {
        this.addressType = enumIPv6AddressType;
    }

    public void setEnableAutoDNS(Boolean bool) {
        this.isEnableAutoDNS = bool;
    }

    public void setEnablePrefixDelegation(Boolean bool) {
        this.enablePrefixDelegation = bool;
    }

    public void setEnableShareIPv4UserInfo(Boolean bool) {
        this.isEnableShareIPv4UserInfo = bool;
    }

    public void setIpInfoBean(IPInfoBean iPInfoBean) {
        this.ipInfoBean = iPInfoBean;
    }

    public void setServiceInfoBean(ServiceInfoBean serviceInfoBean2) {
        this.serviceInfoBean = serviceInfoBean2;
    }

    public void setSessionUpTime(Long l10) {
        this.sessionUpTime = l10;
    }

    public void setUserInfoBean(UserInfoBean userInfoBean2) {
        this.userInfoBean = userInfoBean2;
    }

    public void setWanConnectType(EnumWanConnectType enumWanConnectType) {
        this.wanConnectType = enumWanConnectType;
    }
}
