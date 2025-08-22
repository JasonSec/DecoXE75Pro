package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;

public class PhoneNumberSettingBean {
    @SerializedName("country_code")
    private String country;
    @SerializedName("sec_reg_address")
    private Boolean secRegAddress;
    @SerializedName("t38_support")
    private boolean t38Support;
    @SerializedName("via_ipv6")
    private boolean viaIpv6;

    public PhoneNumberSettingBean() {
    }

    public PhoneNumberSettingBean(Boolean bool, Boolean bool2, String str) {
        this.viaIpv6 = bool.booleanValue();
        this.t38Support = bool2.booleanValue();
        this.country = str;
    }

    public String getCountry() {
        return this.country;
    }

    public Boolean getSecRegAddress() {
        return this.secRegAddress;
    }

    public boolean isT38Support() {
        return this.t38Support;
    }

    public boolean isViaIpv6() {
        return this.viaIpv6;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setSecRegAddress(Boolean bool) {
        this.secRegAddress = bool;
    }

    public void setT38Support(boolean z10) {
        this.t38Support = z10;
    }

    public void setViaIpv6(boolean z10) {
        this.viaIpv6 = z10;
    }
}
