package com.tplink.tpm5.component.more.pin.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class PinVerifyParams {
    @SerializedName("pin_code")
    private String pinCode;

    public PinVerifyParams() {
    }

    public PinVerifyParams(String str) {
        this.pinCode = str;
    }

    public String getPinCode() {
        return this.pinCode;
    }

    public void setPinCode(String str) {
        this.pinCode = str;
    }
}
