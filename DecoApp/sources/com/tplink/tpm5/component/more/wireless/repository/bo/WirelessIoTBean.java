package com.tplink.tpm5.component.more.wireless.repository.bo;

import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class WirelessIoTBean implements Serializable {
    private Boolean enable;
    @SerializedName("enable_wpa3")
    private Boolean enableWPA3;
    @SerializedName("encryption_mode")
    private String encryptionMode;
    @SerializedName("need_set_vlan")
    @Expose(serialize = false)
    private Boolean needSetVlan;
    @JsonAdapter(Base64TypeAdapter.class)
    private String password;
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid;
    private transient long timestamp;
    @SerializedName("vlan_id")
    private Integer vlanId;

    public WirelessIoTBean() {
        this.timestamp = System.currentTimeMillis();
        this.needSetVlan = Boolean.FALSE;
    }

    public WirelessIoTBean(String str, String str2, Boolean bool, String str3) {
        this.timestamp = System.currentTimeMillis();
        this.needSetVlan = Boolean.FALSE;
        this.ssid = str;
        this.password = str2;
        this.enable = Boolean.TRUE;
        this.enableWPA3 = bool;
        this.encryptionMode = str3;
    }

    public WirelessIoTBean(String str, String str2, Boolean bool, String str3, int i10) {
        this(str, str2, bool, str3);
        this.vlanId = Integer.valueOf(i10);
        this.needSetVlan = Boolean.TRUE;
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

    public Boolean getNeedSetVlan() {
        return this.needSetVlan;
    }

    public String getPassword() {
        return this.password;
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

    public boolean isNeedSetVlan() {
        return Boolean.TRUE.equals(this.needSetVlan);
    }

    public WirelessIoTBean merge(boolean z10) {
        WirelessIoTBean wirelessIoTBean = new WirelessIoTBean();
        wirelessIoTBean.setSsid(this.ssid);
        wirelessIoTBean.setPassword(this.password);
        wirelessIoTBean.setTimestamp(this.timestamp);
        wirelessIoTBean.setNeedSetVlan(this.needSetVlan);
        wirelessIoTBean.setVlanId(this.vlanId);
        wirelessIoTBean.setEnable(Boolean.valueOf(z10));
        wirelessIoTBean.setEnableWPA3(this.enableWPA3);
        wirelessIoTBean.setEncryptionMode(this.encryptionMode);
        return wirelessIoTBean;
    }

    public boolean onBoardingConditionJudge(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = z10 == this.enable.booleanValue() && z11 == (TextUtils.isEmpty(this.password) ^ true);
        return z13 ? z14 : z14 && z12 == WirelessBandBean.enableIoTOnboardingEncryptionMode(this.encryptionMode);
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

    public void setNeedSetVlan(Boolean bool) {
        this.needSetVlan = bool;
    }

    public void setPassword(String str) {
        this.password = str;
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
