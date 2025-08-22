package com.tplink.cloud.bean.mfa.result;

import com.google.gson.annotations.SerializedName;

public class CheckOldMFAEmailResult {
    @SerializedName("MFAEmailChangeId")
    private String mfaEmailChangeID;

    public String getMfaEmailChangeID() {
        return this.mfaEmailChangeID;
    }

    public void setMfaEmailChangeID(String str) {
        this.mfaEmailChangeID = str;
    }
}
