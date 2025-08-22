package com.tplink.tpm5.component.more.wireless.repository.bo;

import android.text.TextUtils;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class WirelessGuestBean implements Serializable {
    @SerializedName("access_duration")
    private Integer accessDuration;
    @SerializedName("bandwidth_limit")
    private BandwidthLimit bandwidthLimit;
    private Boolean enable;
    @SerializedName("enable_wpa3")
    private Boolean enableWPA3;
    @SerializedName("encryption_mode")
    private String encryptionMode;
    @SerializedName("has_set_guest_network")
    private Boolean hasSetGuestNetwork;
    @SerializedName("host_isolation")
    private Boolean hostIsolation;
    @SerializedName("need_set_vlan")
    private Boolean needSetVlan;
    @JsonAdapter(Base64TypeAdapter.class)
    private String password;
    @SerializedName("remain_time")
    private Integer remainTime;
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid;
    private transient long timestamp;
    @SerializedName("vlan_id")
    private Integer vlanId;

    public static class BandwidthLimit implements Serializable {
        @SerializedName("downstream_bandwidth")
        private int downstreamBandwidth;
        private boolean enable;
        @SerializedName("upstream_bandwidth")
        private int upstreamBandwidth;

        public BandwidthLimit() {
        }

        public BandwidthLimit(boolean z10, int i10, int i11) {
            this.enable = z10;
            this.upstreamBandwidth = i10;
            this.downstreamBandwidth = i11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            BandwidthLimit bandwidthLimit = (BandwidthLimit) obj;
            if (this.enable == bandwidthLimit.enable && this.downstreamBandwidth == bandwidthLimit.downstreamBandwidth) {
                return this.upstreamBandwidth == bandwidthLimit.upstreamBandwidth;
            }
            return false;
        }

        public int getDownstreamBandwidth() {
            return this.downstreamBandwidth;
        }

        public int getUpstreamBandwidth() {
            return this.upstreamBandwidth;
        }

        public int hashCode() {
            return ((((this.enable ? 1 : 0) * true) + this.downstreamBandwidth) * 31) + this.upstreamBandwidth;
        }

        public boolean isEnable() {
            return this.enable;
        }

        public void setDownstreamBandwidth(int i10) {
            this.downstreamBandwidth = i10;
        }

        public void setEnable(boolean z10) {
            this.enable = z10;
        }

        public void setUpstreamBandwidth(int i10) {
            this.upstreamBandwidth = i10;
        }
    }

    public WirelessGuestBean() {
        this.timestamp = System.currentTimeMillis();
    }

    public WirelessGuestBean(String str, String str2, Boolean bool, Boolean bool2, String str3) {
        this.timestamp = System.currentTimeMillis();
        this.ssid = str;
        this.password = str2;
        this.enable = bool;
        this.enableWPA3 = bool2;
        this.encryptionMode = str3;
    }

    public WirelessGuestBean(String str, String str2, Boolean bool, Boolean bool2, String str3, Integer num) {
        this(str, str2, bool, bool2, str3);
        this.vlanId = num;
    }

    public Integer getAccessDuration() {
        return this.accessDuration;
    }

    public BandwidthLimit getBandwidthLimit() {
        return this.bandwidthLimit;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Boolean getEnableWPA3() {
        return this.enableWPA3;
    }

    public String getEncryptionMode() {
        return this.encryptionMode;
    }

    public Boolean getHasSetGuestNetwork() {
        return this.hasSetGuestNetwork;
    }

    public Boolean getHostIsolation() {
        return this.hostIsolation;
    }

    public Boolean getNeedSetVlan() {
        return this.needSetVlan;
    }

    public String getPassword() {
        return this.password;
    }

    public Integer getRemainTime() {
        return this.remainTime;
    }

    public String getSsid() {
        return this.ssid;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public Integer getVlanId() {
        return this.vlanId;
    }

    public String getVlanStringValue() {
        if (this.vlanId == null) {
            return null;
        }
        return this.vlanId + "";
    }

    public boolean isEnable() {
        return Boolean.TRUE.equals(this.enable);
    }

    public boolean isEnableWPA3() {
        Boolean bool = this.enableWPA3;
        return bool != null && bool.booleanValue();
    }

    public boolean isHostIsolation() {
        Boolean bool = this.hostIsolation;
        return bool == null || bool.booleanValue();
    }

    public boolean isNeedSetVlan() {
        return Boolean.TRUE.equals(this.needSetVlan);
    }

    public WirelessGuestBean merge(Boolean bool) {
        WirelessGuestBean wirelessGuestBean = new WirelessGuestBean();
        wirelessGuestBean.setSsid(this.ssid);
        wirelessGuestBean.setPassword(this.password);
        wirelessGuestBean.setTimestamp(this.timestamp);
        wirelessGuestBean.setNeedSetVlan(this.needSetVlan);
        wirelessGuestBean.setVlanId(this.vlanId);
        wirelessGuestBean.setEnable(bool);
        wirelessGuestBean.setHostIsolation(this.hostIsolation);
        wirelessGuestBean.setEnableWPA3(this.enableWPA3);
        wirelessGuestBean.setEncryptionMode(this.encryptionMode);
        wirelessGuestBean.setAccessDuration(this.accessDuration);
        wirelessGuestBean.setRemainTime(this.remainTime);
        wirelessGuestBean.setBandwidthLimit(this.bandwidthLimit);
        wirelessGuestBean.setHasSetGuestNetwork(this.hasSetGuestNetwork);
        return wirelessGuestBean;
    }

    public boolean onBoardingConditionJudge(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = z10 == this.enable.booleanValue() && z11 == (TextUtils.isEmpty(this.password) ^ true);
        return z13 ? z14 : z14 && z12 == WirelessBandBean.enableIoTOnboardingEncryptionMode(this.encryptionMode);
    }

    public void setAccessDuration(Integer num) {
        this.accessDuration = num;
    }

    public void setBandwidthLimit(BandwidthLimit bandwidthLimit2) {
        this.bandwidthLimit = bandwidthLimit2;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setEnableWPA3(Boolean bool) {
        this.enableWPA3 = bool;
    }

    public void setEncryptionMode(String str) {
        this.encryptionMode = str;
    }

    public void setHasSetGuestNetwork(Boolean bool) {
        this.hasSetGuestNetwork = bool;
    }

    public void setHostIsolation(Boolean bool) {
        this.hostIsolation = bool;
    }

    public void setNeedSetVlan(Boolean bool) {
        this.needSetVlan = bool;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setRemainTime(Integer num) {
        this.remainTime = num;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }

    public void setVlanId(Integer num) {
        this.vlanId = num;
    }
}
