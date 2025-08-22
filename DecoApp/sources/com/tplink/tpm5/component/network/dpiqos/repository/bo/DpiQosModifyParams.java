package com.tplink.tpm5.component.network.dpiqos.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DpiQosModifyParams extends DpiQosModeInfo {
    @SerializedName("downstream_bandwidth")
    private Integer downstreamBandwidth;
    private boolean enable;
    @SerializedName("upstream_bandwidth")
    private Integer upstreamBandwidth;

    public DpiQosModifyParams() {
    }

    public DpiQosModifyParams(List<DpiQosModeBean> list, boolean z10) {
        super(list);
        this.enable = z10;
    }

    public DpiQosModifyParams(boolean z10) {
        this.enable = z10;
    }

    public DpiQosModifyParams(boolean z10, Integer num, Integer num2) {
        this.enable = z10;
        this.upstreamBandwidth = num;
        this.downstreamBandwidth = num2;
    }

    public DpiQosModifyParams(boolean z10, Integer num, Integer num2, List<DpiQosModeBean> list) {
        super(list);
        this.enable = z10;
        this.upstreamBandwidth = num;
        this.downstreamBandwidth = num2;
    }

    public Integer getDownstreamBandwidth() {
        return this.downstreamBandwidth;
    }

    public Integer getUpstreamBandwidth() {
        return this.upstreamBandwidth;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setDownstreamBandwidth(Integer num) {
        this.downstreamBandwidth = num;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setUpstreamBandwidth(Integer num) {
        this.upstreamBandwidth = num;
    }
}
