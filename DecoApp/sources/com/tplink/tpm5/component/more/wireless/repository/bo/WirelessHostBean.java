package com.tplink.tpm5.component.more.wireless.repository.bo;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.util.Objects;

public class WirelessHostBean implements Serializable {
    private Boolean enable;
    @SerializedName("enable_hide_ssid")
    private Boolean enableHideSSID;
    @SerializedName("enable_wpa3")
    private Boolean enableWPA3;
    @SerializedName("encryption_mode")
    private String encryptionMode;
    @JsonAdapter(Base64TypeAdapter.class)
    private String password;
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid;
    private transient long timestamp = System.currentTimeMillis();

    public WirelessHostBean() {
    }

    public WirelessHostBean(boolean z10, String str, String str2, Boolean bool, Boolean bool2, String str3) {
        this.enable = Boolean.valueOf(z10);
        this.ssid = str;
        this.password = str2;
        this.enableHideSSID = bool;
        this.enableWPA3 = bool2;
        this.encryptionMode = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        WirelessHostBean wirelessHostBean = (WirelessHostBean) obj;
        if (Objects.equals(this.ssid, wirelessHostBean.ssid) && Objects.equals(this.password, wirelessHostBean.password) && Objects.equals(this.enableHideSSID, wirelessHostBean.enableHideSSID) && Objects.equals(this.enable, wirelessHostBean.enable)) {
            return Objects.equals(this.encryptionMode, wirelessHostBean.encryptionMode);
        }
        return false;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Boolean getEnableHideSSID() {
        return this.enableHideSSID;
    }

    public Boolean getEnableWPA3() {
        return this.enableWPA3;
    }

    public String getEncryptionMode() {
        return this.encryptionMode;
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

    public int hashCode() {
        return Objects.hash(new Object[]{this.ssid, this.password, this.enableHideSSID, this.enable, this.encryptionMode});
    }

    public boolean isEnable() {
        return Boolean.TRUE.equals(this.enable);
    }

    public boolean isEnableHideSSID() {
        return Boolean.TRUE.equals(this.enableHideSSID);
    }

    public boolean isEnableWPA3() {
        Boolean bool = this.enableWPA3;
        return bool != null && bool.booleanValue();
    }

    public WirelessHostBean merge(boolean z10) {
        WirelessHostBean wirelessHostBean = new WirelessHostBean();
        wirelessHostBean.setSsid(this.ssid);
        wirelessHostBean.setPassword(this.password);
        wirelessHostBean.setEnableHideSSID(this.enableHideSSID);
        wirelessHostBean.setTimestamp(this.timestamp);
        wirelessHostBean.setEnable(Boolean.valueOf(z10));
        wirelessHostBean.setEnableWPA3(this.enableWPA3);
        wirelessHostBean.setEncryptionMode(this.encryptionMode);
        return wirelessHostBean;
    }

    public boolean onBoardingConditionJudge(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = z10 == this.enable.booleanValue() && z11 == (TextUtils.isEmpty(this.password) ^ true);
        return z13 ? z14 : z14 && z12 == WirelessBandBean.enableIoTOnboardingEncryptionMode(this.encryptionMode);
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setEnableHideSSID(Boolean bool) {
        this.enableHideSSID = bool;
    }

    public void setEnableWPA3(Boolean bool) {
        this.enableWPA3 = bool;
    }

    public void setEncryptionMode(String str) {
        this.encryptionMode = str;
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
}
