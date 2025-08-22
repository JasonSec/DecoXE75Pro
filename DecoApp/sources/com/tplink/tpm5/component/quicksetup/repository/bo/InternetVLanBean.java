package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class InternetVLanBean implements Serializable {
    @SerializedName("isp_name")
    @JsonAdapter(Base64TypeAdapter.class)
    private String ispName;
    @SerializedName("max_port")
    private Integer maxPort;
    @SerializedName("port_count")
    private Integer portCount;
    @SerializedName("support_iptv_802_1q")
    private Boolean supportTagIPTV;
    @SerializedName("support_tag_802_1q")
    private boolean supportTagVLAN;
    @SerializedName("wan_port")
    private Integer wanPort;

    public String getIspName() {
        return this.ispName;
    }

    public Integer getMaxPort() {
        return this.maxPort;
    }

    public Integer getPortCount() {
        return this.portCount;
    }

    public Boolean getSupportTagIPTV() {
        return this.supportTagIPTV;
    }

    public Integer getWanPort() {
        return this.wanPort;
    }

    public boolean isSupportTagIPTV() {
        Boolean bool = this.supportTagIPTV;
        return bool == null || bool.booleanValue();
    }

    public boolean isSupportTagVLAN() {
        return this.supportTagVLAN;
    }

    public void setIspName(String str) {
        this.ispName = str;
    }

    public void setMaxPort(Integer num) {
        this.maxPort = num;
    }

    public void setPortCount(Integer num) {
        this.portCount = num;
    }

    public void setSupportTagIPTV(Boolean bool) {
        this.supportTagIPTV = bool;
    }

    public void setSupportTagVLAN(boolean z10) {
        this.supportTagVLAN = z10;
    }

    public void setWanPort(Integer num) {
        this.wanPort = num;
    }
}
