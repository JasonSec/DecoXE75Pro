package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import rd.b;

public class ThirdPartyVpnAnalysisBean {
    @SerializedName("is_support_customized")
    private Boolean customizeSupported;
    private String deviceModel;
    @SerializedName("already_have_account")
    private Boolean hasAccount;
    private String region;
    @SerializedName("third_party_vendor")
    private String vendor;
    @SerializedName("vendor_type")
    private String vendorType;
    @SerializedName("vpn_type")
    private String vpnType;

    public ThirdPartyVpnAnalysisBean() {
    }

    public ThirdPartyVpnAnalysisBean(String str) {
        this.vendorType = str;
    }

    public ThirdPartyVpnAnalysisBean(String str, Boolean bool) {
        this.vendor = str;
        this.hasAccount = bool;
    }

    public ThirdPartyVpnAnalysisBean(String str, String str2, String str3) {
        this.vendor = str;
        this.region = str2;
        this.deviceModel = str3;
    }

    public ThirdPartyVpnAnalysisBean(String str, String str2, boolean z10) {
        this.vendorType = str;
        this.vpnType = str2;
        this.customizeSupported = Boolean.valueOf(z10);
    }

    public Boolean getCustomizeSupported() {
        return this.customizeSupported;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public Boolean getHasAccount() {
        return this.hasAccount;
    }

    public String getRegion() {
        return this.region;
    }

    public String getVendor() {
        return this.vendor;
    }

    public String getVendorType() {
        return this.vendorType;
    }

    public String getVpnType() {
        return this.vpnType;
    }

    public void setCustomizeSupported(Boolean bool) {
        this.customizeSupported = bool;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setHasAccount(Boolean bool) {
        this.hasAccount = bool;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setVendor(String str) {
        this.vendor = str;
    }

    public void setVendorType(String str) {
        this.vendorType = str;
    }

    public void setVpnType(String str) {
        this.vpnType = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
