package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.network.qos.repository.bo.CustomDetailBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode;

public class QosAnalysisBean {
    private int clients;
    @SerializedName("custom_detail")
    private CustomDetailBean customDetail;
    @SerializedName("downstream_bandwidth")
    private int downstreamBandwidth;
    private boolean enable;
    @SerializedName("qos_mode")
    private EnumQosMode qosMode;
    @SerializedName("upstream_bandwidth")
    private int upstreamBandwidth;
    private String version;

    public int getClients() {
        return this.clients;
    }

    public CustomDetailBean getCustomDetail() {
        return this.customDetail;
    }

    public int getDownstreamBandwidth() {
        return this.downstreamBandwidth;
    }

    public EnumQosMode getQosMode() {
        return this.qosMode;
    }

    public int getUpstreamBandwidth() {
        return this.upstreamBandwidth;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setClients(int i10) {
        this.clients = i10;
    }

    public void setCustomDetail(CustomDetailBean customDetailBean) {
        this.customDetail = customDetailBean;
    }

    public void setDownstreamBandwidth(int i10) {
        this.downstreamBandwidth = i10;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setQosMode(EnumQosMode enumQosMode) {
        this.qosMode = enumQosMode;
    }

    public void setUpstreamBandwidth(int i10) {
        this.upstreamBandwidth = i10;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
