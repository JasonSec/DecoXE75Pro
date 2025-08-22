package com.tplink.tpm5.component.more.wan.repository.bo.base;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import java.io.Serializable;

public class IPv4WanBean implements Serializable, Cloneable {
    @SerializedName("aftr_name")
    private String aftrName;
    @SerializedName("aftr_type")
    private String aftrType;
    @SerializedName("carrier")
    private Integer carrier;
    @SerializedName("connection_info")
    @Expose(deserialize = false)
    private IPInfoBean connectionInfo;
    @SerializedName("dslite_type")
    private String dsliteType;
    @SerializedName("ip_info")
    private IPInfoBean ipInfoBean;
    @SerializedName("ip1_info")
    @Expose(serialize = false)
    private IPInfoBean ipInfoBean1;
    @SerializedName("ip2_info")
    @Expose(serialize = false)
    private IPInfoBean ipInfoBean2;
    @SerializedName("enable_auto_dns")
    private Boolean isEnableAutoDNS;
    @SerializedName("enable_ping")
    private Boolean isEnablePing;
    @SerializedName("mtu_size")
    private Integer mtuSize;
    @SerializedName("secondary_connection")
    private EnumWanConnectType secondaryConnection;
    @SerializedName("service_info")
    private ServiceInfoBean serviceInfoBean;
    @SerializedName("session_up_time")
    private Long sessionUpTime;
    @SerializedName("support_mtu_size")
    private Boolean supportMtuSize;
    @SerializedName("user_info")
    private UserInfoBean userInfoBean;
    @SerializedName("dial_type")
    private EnumWanConnectType wanConnectType;

    public IPv4WanBean() {
    }

    public IPv4WanBean(EnumWanConnectType enumWanConnectType, IPInfoBean iPInfoBean, Boolean bool, Boolean bool2, UserInfoBean userInfoBean2, ServiceInfoBean serviceInfoBean2, EnumWanConnectType enumWanConnectType2, IPInfoBean iPInfoBean2, IPInfoBean iPInfoBean3, IPInfoBean iPInfoBean4, String str, String str2, Boolean bool3, Integer num) {
        this.wanConnectType = enumWanConnectType;
        this.ipInfoBean = iPInfoBean;
        this.isEnablePing = bool;
        this.isEnableAutoDNS = bool2;
        this.userInfoBean = userInfoBean2;
        this.serviceInfoBean = serviceInfoBean2;
        this.secondaryConnection = enumWanConnectType2;
        this.connectionInfo = iPInfoBean2;
        this.ipInfoBean1 = iPInfoBean3;
        this.ipInfoBean2 = iPInfoBean4;
        this.aftrType = str;
        this.aftrName = str2;
        this.supportMtuSize = bool3;
        this.mtuSize = num;
    }

    public String getAftrName() {
        return this.aftrName;
    }

    public String getAftrType() {
        return this.aftrType;
    }

    public Integer getCarrier() {
        return this.carrier;
    }

    public IPInfoBean getConnectionInfo() {
        return this.connectionInfo;
    }

    public String getDsliteType() {
        return this.dsliteType;
    }

    public Boolean getEnableAutoDNS() {
        return this.isEnableAutoDNS;
    }

    public Boolean getEnablePing() {
        return this.isEnablePing;
    }

    public IPInfoBean getIpInfoBean() {
        return this.ipInfoBean;
    }

    public IPInfoBean getIpInfoBean1() {
        return this.ipInfoBean1;
    }

    public IPInfoBean getIpInfoBean2() {
        return this.ipInfoBean2;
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

    public Long getSessionUpTime() {
        return this.sessionUpTime;
    }

    public Boolean getSupportMtuSize() {
        return this.supportMtuSize;
    }

    public UserInfoBean getUserInfoBean() {
        return this.userInfoBean;
    }

    public EnumWanConnectType getWanConnectType() {
        return this.wanConnectType;
    }

    public boolean isAutoDns() {
        Boolean bool = this.isEnableAutoDNS;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public boolean isEnablePing() {
        Boolean bool = this.isEnablePing;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public boolean isSupportMtuSize() {
        Boolean bool = this.supportMtuSize;
        return bool != null && bool.booleanValue();
    }

    public void setAftrName(String str) {
        this.aftrName = str;
    }

    public void setAftrType(String str) {
        this.aftrType = str;
    }

    public void setCarrier(Integer num) {
        this.carrier = num;
    }

    public void setConnectionInfo(IPInfoBean iPInfoBean) {
        this.connectionInfo = iPInfoBean;
    }

    public void setDsliteType(String str) {
        this.dsliteType = str;
    }

    public void setEnableAutoDNS(Boolean bool) {
        this.isEnableAutoDNS = bool;
    }

    public void setEnablePing(Boolean bool) {
        this.isEnablePing = bool;
    }

    public void setIpInfoBean(IPInfoBean iPInfoBean) {
        this.ipInfoBean = iPInfoBean;
    }

    public void setIpInfoBean1(IPInfoBean iPInfoBean) {
        this.ipInfoBean1 = iPInfoBean;
    }

    public void setIpInfoBean2(IPInfoBean iPInfoBean) {
        this.ipInfoBean2 = iPInfoBean;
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

    public void setSessionUpTime(Long l10) {
        this.sessionUpTime = l10;
    }

    public void setSupportMtuSize(Boolean bool) {
        this.supportMtuSize = bool;
    }

    public void setUserInfoBean(UserInfoBean userInfoBean2) {
        this.userInfoBean = userInfoBean2;
    }

    public void setWanConnectType(EnumWanConnectType enumWanConnectType) {
        this.wanConnectType = enumWanConnectType;
    }
}
