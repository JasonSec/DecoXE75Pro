package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.base.ServiceInfoBean;
import java.io.Serializable;

public class QsWanBean implements Serializable {
    private static final long serialVersionUID = 7777745511387310035L;
    @SerializedName("aftr_name")
    private String aftrName;
    @SerializedName("aftr_type")
    private String aftrType;
    @SerializedName("carrier")
    private Integer carrier;
    @SerializedName("connection_info")
    private QsIpInfoBean connectionInfo;
    @SerializedName("dial_type")
    private String dialType;
    @SerializedName("dslite_type")
    private String dsliteType;
    @SerializedName("enable_auto_dns")
    private Boolean enableAutoDns;
    @SerializedName("ip_info")
    private QsIpInfoBean ipInfo;
    private QsIptvBean iptv;
    private QsWanIPv6Bean ipv6;
    @SerializedName("mac_clone")
    private QsMacCloneBean macClone;
    @SerializedName("mer_enable")
    private Boolean merEnable;
    @SerializedName("mtu_size")
    private Integer mtuSize;
    @SerializedName("secondary_connection")
    private String secondaryConnection;
    @SerializedName("service_info")
    private ServiceInfoBean serviceInfoBean;
    @SerializedName("support_mtu_size")
    private Boolean supportMtuSize;
    @SerializedName("user_info")
    private QsIpAccountBean userInfo;
    @SerializedName("username_append_supported")
    private Boolean usernameAppendSupported;
    private Integer vci;
    private QsVlanBean vlan;
    private QsVoipBean voip;
    private Integer vpi;

    public QsWanBean() {
        this.dialType = "dynamic_ip";
    }

    public QsWanBean(String str, boolean z10) {
        this.dialType = str;
        this.enableAutoDns = Boolean.valueOf(z10);
    }

    public QsWanBean(String str, boolean z10, QsIpAccountBean qsIpAccountBean) {
        this.userInfo = qsIpAccountBean;
        this.dialType = str;
        this.enableAutoDns = Boolean.valueOf(z10);
    }

    public QsWanBean(String str, boolean z10, QsIpInfoBean qsIpInfoBean) {
        this.dialType = str;
        this.enableAutoDns = Boolean.valueOf(z10);
        this.ipInfo = qsIpInfoBean;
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

    public QsIpInfoBean getConnectionInfo() {
        return this.connectionInfo;
    }

    public String getDialType() {
        return this.dialType;
    }

    public String getDsliteType() {
        return this.dsliteType;
    }

    public Boolean getEnableAutoDns() {
        return this.enableAutoDns;
    }

    public QsIpInfoBean getIpInfo() {
        return this.ipInfo;
    }

    public QsIptvBean getIptv() {
        return this.iptv;
    }

    public QsWanIPv6Bean getIpv6() {
        return this.ipv6;
    }

    public QsMacCloneBean getMacClone() {
        return this.macClone;
    }

    public Boolean getMerEnable() {
        return this.merEnable;
    }

    public Integer getMtuSize() {
        return this.mtuSize;
    }

    public String getSecondaryConnection() {
        return this.secondaryConnection;
    }

    public ServiceInfoBean getServiceInfoBean() {
        return this.serviceInfoBean;
    }

    public Boolean getSupportMtuSize() {
        return this.supportMtuSize;
    }

    public QsIpAccountBean getUserInfo() {
        return this.userInfo;
    }

    public Boolean getUsernameAppendSupported() {
        return this.usernameAppendSupported;
    }

    public Integer getVci() {
        return this.vci;
    }

    public QsVlanBean getVlan() {
        return this.vlan;
    }

    public QsVoipBean getVoip() {
        return this.voip;
    }

    public Integer getVpi() {
        return this.vpi;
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

    public void setConnectionInfo(QsIpInfoBean qsIpInfoBean) {
        this.connectionInfo = qsIpInfoBean;
    }

    public void setDialType(String str) {
        this.dialType = str;
    }

    public void setDsliteType(String str) {
        this.dsliteType = str;
    }

    public void setEnableAutoDns(Boolean bool) {
        this.enableAutoDns = bool;
    }

    public void setIpInfo(QsIpInfoBean qsIpInfoBean) {
        this.ipInfo = qsIpInfoBean;
    }

    public void setIptv(QsIptvBean qsIptvBean) {
        this.iptv = qsIptvBean;
    }

    public void setIpv6(QsWanIPv6Bean qsWanIPv6Bean) {
        this.ipv6 = qsWanIPv6Bean;
    }

    public void setMacClone(QsMacCloneBean qsMacCloneBean) {
        this.macClone = qsMacCloneBean;
    }

    public void setMerEnable(Boolean bool) {
        this.merEnable = bool;
    }

    public void setMtuSize(Integer num) {
        this.mtuSize = num;
    }

    public void setSecondaryConnection(String str) {
        this.secondaryConnection = str;
    }

    public void setServiceInfoBean(ServiceInfoBean serviceInfoBean2) {
        this.serviceInfoBean = serviceInfoBean2;
    }

    public void setSupportMtuSize(Boolean bool) {
        this.supportMtuSize = bool;
    }

    public void setUserInfo(QsIpAccountBean qsIpAccountBean) {
        this.userInfo = qsIpAccountBean;
    }

    public void setUsernameAppendSupported(Boolean bool) {
        this.usernameAppendSupported = bool;
    }

    public void setVci(Integer num) {
        this.vci = num;
    }

    public void setVlan(QsVlanBean qsVlanBean) {
        this.vlan = qsVlanBean;
    }

    public void setVoip(QsVoipBean qsVoipBean) {
        this.voip = qsVoipBean;
    }

    public void setVpi(Integer num) {
        this.vpi = num;
    }
}
