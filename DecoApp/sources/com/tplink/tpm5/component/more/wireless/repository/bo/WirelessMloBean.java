package com.tplink.tpm5.component.more.wireless.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class WirelessMloBean implements Serializable {
    private List<String> band;
    @SerializedName("band_list")
    private List<List<String>> bandList;
    private Boolean enable;
    @SerializedName("enable_hide_ssid")
    private boolean enableHideSsid;
    @SerializedName("encryption_mode")
    private String encryptionMode;
    @JsonAdapter(Base64TypeAdapter.class)
    private String password;
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid;

    @Retention(RetentionPolicy.SOURCE)
    public @interface WirelessMloBand {
        public static final String BAND2 = "band2";
        public static final String BAND5 = "band5";
        public static final String BAND6 = "band6";
    }

    public WirelessMloBean() {
    }

    public WirelessMloBean(boolean z10, String str, String str2, String str3, boolean z11, List<String> list) {
        this.enable = Boolean.valueOf(z10);
        this.ssid = str;
        this.password = str2;
        this.enableHideSsid = z11;
        this.encryptionMode = str3;
        this.band = list;
    }

    public List<String> getBand() {
        return this.band;
    }

    public List<List<String>> getBandList() {
        return this.bandList;
    }

    public Boolean getEnable() {
        return this.enable;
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

    public boolean isEnable() {
        return Boolean.TRUE.equals(this.enable);
    }

    public boolean isEnableHideSsid() {
        return this.enableHideSsid;
    }

    public void setBand(List<String> list) {
        this.band = list;
    }

    public void setBandList(List<List<String>> list) {
        this.bandList = list;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setEnableHideSsid(boolean z10) {
        this.enableHideSsid = z10;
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
}
