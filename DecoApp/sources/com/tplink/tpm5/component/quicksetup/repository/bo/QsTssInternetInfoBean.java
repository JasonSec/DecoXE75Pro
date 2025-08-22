package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.base.ServiceInfoBean;

public class QsTssInternetInfoBean {
    @SerializedName("aftr_name")
    private String aftrName;
    @SerializedName("aftr_type")
    private String aftrType;
    @SerializedName("enable_auto_dns")
    private Boolean autoDns;
    @SerializedName("connection_info")
    private QsIpInfoBean connectionInfo;
    @SerializedName("dial_type")
    private String dialType;
    @SerializedName("ip_info")
    private QsIpInfoBean ipInfo;
    @SerializedName("secondary_connection")
    private String secondaryConnection;
    @SerializedName("service_info")
    private ServiceInfoBean serviceInfo;
    @SerializedName("user_info")
    private QsIpAccountBean userInfo;

    public String getAftrName() {
        return this.aftrName;
    }

    public String getAftrType() {
        return this.aftrType;
    }

    public Boolean getAutoDns() {
        return this.autoDns;
    }

    public QsIpInfoBean getConnectionInfo() {
        return this.connectionInfo;
    }

    public String getDialType() {
        return this.dialType;
    }

    public QsIpInfoBean getIpInfo() {
        return this.ipInfo;
    }

    public String getSecondaryConnection() {
        return this.secondaryConnection;
    }

    public ServiceInfoBean getServiceInfo() {
        return this.serviceInfo;
    }

    public QsIpAccountBean getUserInfo() {
        return this.userInfo;
    }

    public void setAftrName(String str) {
        this.aftrName = str;
    }

    public void setAftrType(String str) {
        this.aftrType = str;
    }

    public void setAutoDns(Boolean bool) {
        this.autoDns = bool;
    }

    public void setConnectionInfo(QsIpInfoBean qsIpInfoBean) {
        this.connectionInfo = qsIpInfoBean;
    }

    public void setDialType(String str) {
        this.dialType = str;
    }

    public void setIpInfo(QsIpInfoBean qsIpInfoBean) {
        this.ipInfo = qsIpInfoBean;
    }

    public void setSecondaryConnection(String str) {
        this.secondaryConnection = str;
    }

    public void setServiceInfo(ServiceInfoBean serviceInfoBean) {
        this.serviceInfo = serviceInfoBean;
    }

    public void setUserInfo(QsIpAccountBean qsIpAccountBean) {
        this.userInfo = qsIpAccountBean;
    }
}
