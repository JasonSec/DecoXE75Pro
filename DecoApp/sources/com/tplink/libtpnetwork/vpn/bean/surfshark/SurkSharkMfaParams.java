package com.tplink.libtpnetwork.vpn.bean.surfshark;

public class SurkSharkMfaParams {
    private String otp;

    public SurkSharkMfaParams(String str) {
        this.otp = str;
    }

    public String getOtp() {
        return this.otp;
    }

    public void setOtp(String str) {
        this.otp = str;
    }
}
