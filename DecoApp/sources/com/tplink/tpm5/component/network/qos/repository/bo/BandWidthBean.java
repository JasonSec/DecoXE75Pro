package com.tplink.tpm5.component.network.qos.repository.bo;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class BandWidthBean implements Serializable, Cloneable {
    @SerializedName("bandwidth_mode")
    private EnumBandwidthMode bandwidthMode;
    @SerializedName("downstream_bandwidth")
    private int downstreamBandwidth;
    @SerializedName("downstream_bandwidth_max")
    @Expose(serialize = false)
    private int downstreamBandwidthMax;
    private boolean enable;
    @SerializedName("has_set_bandwidth")
    @Expose(serialize = false)
    private boolean hasSetBandwidth;
    @SerializedName("network_services")
    private List<String> networkServices;
    @SerializedName("support_service_priority")
    @Expose(serialize = false)
    private boolean supportServicePriority;
    @SerializedName("upstream_bandwidth")
    private int upstreamBandwidth;
    @SerializedName("upstream_bandwidth_max")
    @Expose(serialize = false)
    private int upstreamBandwidthMax;

    @Retention(RetentionPolicy.SOURCE)
    public @interface NetworkService {
        public static final String INTERNET = "internet";
        public static final String IPTV = "iptv";
        public static final String VOIP = "voip";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface QosAviraMode {
        public static final String CLIENT = "client";
        public static final String NETWORK = "network";
    }

    public BandWidthBean clone() {
        try {
            return (BandWidthBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumBandwidthMode getBandwidthMode() {
        return this.bandwidthMode;
    }

    public int getDownstreamBandwidth() {
        return this.downstreamBandwidth;
    }

    public int getDownstreamBandwidthMax() {
        return this.downstreamBandwidthMax;
    }

    public List<String> getNetworkServices() {
        return this.networkServices;
    }

    public int getUpstreamBandwidth() {
        return this.upstreamBandwidth;
    }

    public int getUpstreamBandwidthMax() {
        return this.upstreamBandwidthMax;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isHasSetBandwidth() {
        return this.hasSetBandwidth;
    }

    public boolean isSupportServicePriority() {
        return false;
    }

    public void setBandwidthMode(EnumBandwidthMode enumBandwidthMode) {
        this.bandwidthMode = enumBandwidthMode;
    }

    public void setDownstreamBandwidth(int i10) {
        this.downstreamBandwidth = i10;
    }

    public void setDownstreamBandwidthMax(int i10) {
        this.downstreamBandwidthMax = i10;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setHasSetBandwidth(boolean z10) {
        this.hasSetBandwidth = z10;
    }

    public void setNetworkServices(List<String> list) {
        this.networkServices = list;
    }

    public void setSupportServicePriority(boolean z10) {
        this.supportServicePriority = z10;
    }

    public void setUpstreamBandwidth(int i10) {
        this.upstreamBandwidth = i10;
    }

    public void setUpstreamBandwidthMax(int i10) {
        this.upstreamBandwidthMax = i10;
    }
}
