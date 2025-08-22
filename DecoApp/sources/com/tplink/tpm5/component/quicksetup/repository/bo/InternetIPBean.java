package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumIPv6AddressType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.ServiceInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.UserInfoBean;
import java.io.Serializable;

public class InternetIPBean implements Serializable {
    @SerializedName("get_addr_type")
    private EnumIPv6AddressType addressType;
    @SerializedName("aftr_name")
    private String aftrName;
    @SerializedName("aftr_type")
    private String aftrType;
    @SerializedName("auto_detect_type")
    private String autoDetectType;
    @SerializedName("carrier")
    private Integer carrier;
    @SerializedName("connect_type")
    private String connectType;
    @SerializedName("connection_info")
    @Expose(deserialize = false)
    private IPInfoBean connectionInfo;
    @SerializedName("dial_status")
    private String dialStatus;
    @SerializedName("dslite_type")
    private String dsliteType;
    @SerializedName("enable_ipv6")
    private Boolean enableIpv6;
    @SerializedName("enable_prefix_delegation")
    private Boolean enablePrefixDelegation;
    @SerializedName("enable_share_ipv4")
    private Boolean enableShareIPv4UserInfo;
    @SerializedName("error_code")
    private int errorCode;
    @SerializedName("inet_status")
    private String inetStatus;
    @SerializedName("ip_info")
    private IPInfoBean ipInfoBean;
    @SerializedName("enable_auto_dns")
    private Boolean isEnableAutoDNS;
    @SerializedName("lan_assigned_type")
    private EnumWanAssignedType lanAssignedType;
    @SerializedName("mtu_size")
    private Integer mtuSize;
    @SerializedName("secondary_connection")
    private EnumWanConnectType secondaryConnection;
    @SerializedName("service_info")
    private ServiceInfoBean serviceInfoBean;
    @SerializedName("support_mtu_size")
    private Boolean supportMtuSize;
    @SerializedName("user_info")
    private UserInfoBean userInfoBean;
    @SerializedName("wan_ready")
    private Boolean wanReady;

    public QsWanIPv6Bean convertToIpv6Bean() {
        QsWanIPv6Bean qsWanIPv6Bean = new QsWanIPv6Bean();
        qsWanIPv6Bean.setEnableIpv6(this.enableIpv6);
        qsWanIPv6Bean.setDialType(this.connectType);
        qsWanIPv6Bean.setAddressType(this.addressType);
        qsWanIPv6Bean.setEnableAutoDNS(this.isEnableAutoDNS);
        qsWanIPv6Bean.setIpInfoBean(this.ipInfoBean);
        qsWanIPv6Bean.setEnableShareIPv4UserInfo(this.enableShareIPv4UserInfo);
        qsWanIPv6Bean.setUserInfoBean(this.userInfoBean);
        qsWanIPv6Bean.setServiceInfoBean(this.serviceInfoBean);
        qsWanIPv6Bean.setEnablePrefixDelegation(this.enablePrefixDelegation);
        qsWanIPv6Bean.setLanAssignedType(this.lanAssignedType);
        return qsWanIPv6Bean;
    }

    public EnumIPv6AddressType getAddressType() {
        return this.addressType;
    }

    public String getAftrName() {
        return this.aftrName;
    }

    public String getAftrType() {
        return this.aftrType;
    }

    public String getAutoDetectType() {
        return this.autoDetectType;
    }

    public Integer getCarrier() {
        return this.carrier;
    }

    public String getConnectType() {
        return this.connectType;
    }

    public IPInfoBean getConnectionInfo() {
        return this.connectionInfo;
    }

    public String getDialStatus() {
        return this.dialStatus;
    }

    public String getDsliteType() {
        return this.dsliteType;
    }

    public Boolean getEnableAutoDNS() {
        return this.isEnableAutoDNS;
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

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getInetStatus() {
        return this.inetStatus;
    }

    public IPInfoBean getIpInfoBean() {
        return this.ipInfoBean;
    }

    public EnumWanAssignedType getLanAssignedType() {
        return this.lanAssignedType;
    }

    public Integer getMtuSize() {
        return this.mtuSize;
    }

    public EnumWanConnectType getSecondaryConnection() {
        return this.secondaryConnection;
    }

    public ServiceInfoBean getServiceInfoBean() {
        return this.serviceInfoBean;
    }

    public Boolean getSupportMtuSize() {
        return this.supportMtuSize;
    }

    public UserInfoBean getUserInfoBean() {
        return this.userInfoBean;
    }

    public Boolean getWanReady() {
        return this.wanReady;
    }

    public void setAddressType(EnumIPv6AddressType enumIPv6AddressType) {
        this.addressType = enumIPv6AddressType;
    }

    public void setAftrName(String str) {
        this.aftrName = str;
    }

    public void setAftrType(String str) {
        this.aftrType = str;
    }

    public void setAutoDetectType(String str) {
        this.autoDetectType = str;
    }

    public void setCarrier(Integer num) {
        this.carrier = num;
    }

    public void setConnectType(String str) {
        this.connectType = str;
    }

    public void setConnectionInfo(IPInfoBean iPInfoBean) {
        this.connectionInfo = iPInfoBean;
    }

    public void setDialStatus(String str) {
        this.dialStatus = str;
    }

    public void setDsliteType(String str) {
        this.dsliteType = str;
    }

    public void setEnableAutoDNS(Boolean bool) {
        this.isEnableAutoDNS = bool;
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

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setInetStatus(String str) {
        this.inetStatus = str;
    }

    public void setIpInfoBean(IPInfoBean iPInfoBean) {
        this.ipInfoBean = iPInfoBean;
    }

    public void setLanAssignedType(EnumWanAssignedType enumWanAssignedType) {
        this.lanAssignedType = enumWanAssignedType;
    }

    public void setMtuSize(Integer num) {
        this.mtuSize = num;
    }

    public void setSecondaryConnection(EnumWanConnectType enumWanConnectType) {
        this.secondaryConnection = enumWanConnectType;
    }

    public void setServiceInfoBean(ServiceInfoBean serviceInfoBean2) {
        this.serviceInfoBean = serviceInfoBean2;
    }

    public void setSupportMtuSize(Boolean bool) {
        this.supportMtuSize = bool;
    }

    public void setUserInfoBean(UserInfoBean userInfoBean2) {
        this.userInfoBean = userInfoBean2;
    }

    public void setWanReady(Boolean bool) {
        this.wanReady = bool;
    }
}
