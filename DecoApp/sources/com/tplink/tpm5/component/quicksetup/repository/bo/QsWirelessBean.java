package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.util.List;

public class QsWirelessBean implements Serializable {
    @JsonAdapter(Base64TypeAdapter.class)
    private String password;
    @SerializedName("password_6g")
    @JsonAdapter(Base64TypeAdapter.class)
    private String password6g;
    @SerializedName("password_mlo")
    @JsonAdapter(Base64TypeAdapter.class)
    private String passwordMlo;
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid;
    @SerializedName("ssid_6g")
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssid6g;
    @SerializedName("ssid_mlo")
    @JsonAdapter(Base64TypeAdapter.class)
    private String ssidMlo;
    @SerializedName("suggest_band_mlo")
    private List<String> suggestBandMlo;

    public QsWirelessBean() {
    }

    public QsWirelessBean(String str, String str2) {
        this.ssid = str;
        this.password = str2;
    }

    public QsWirelessBean(String str, String str2, String str3, String str4, String str5, String str6) {
        this.ssid = str;
        this.password = str2;
        this.ssidMlo = str3;
        this.passwordMlo = str4;
        this.ssid6g = str5;
        this.password6g = str6;
    }

    public String getPassword() {
        return this.password;
    }

    public String getPassword6g() {
        return this.password6g;
    }

    public String getPasswordMlo() {
        return this.passwordMlo;
    }

    public String getSsid() {
        return this.ssid;
    }

    public String getSsid6g() {
        return this.ssid6g;
    }

    public String getSsidMlo() {
        return this.ssidMlo;
    }

    public List<String> getSuggestBandMlo() {
        return this.suggestBandMlo;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setPassword6g(String str) {
        this.password6g = str;
    }

    public void setPasswordMlo(String str) {
        this.passwordMlo = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public void setSsid6g(String str) {
        this.ssid6g = str;
    }

    public void setSsidMlo(String str) {
        this.ssidMlo = str;
    }

    public void setSuggestBandMlo(List<String> list) {
        this.suggestBandMlo = list;
    }
}
