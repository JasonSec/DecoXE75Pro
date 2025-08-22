package com.tplink.tpm5.component.more.wan.repository.bo.base;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanDialStatus;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanInternetStatus;

public class InternetStatusBean {
    @SerializedName("dial_status")
    private EnumWanDialStatus dialStatus;
    @SerializedName("error_code")
    private int errorCode;
    @SerializedName("inet_status")
    private EnumWanInternetStatus internetStatus;

    public EnumWanDialStatus getDialStatus() {
        return this.dialStatus;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public EnumWanInternetStatus getInternetStatus() {
        return this.internetStatus;
    }

    public void setDialStatus(EnumWanDialStatus enumWanDialStatus) {
        this.dialStatus = enumWanDialStatus;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setInternetStatus(EnumWanInternetStatus enumWanInternetStatus) {
        this.internetStatus = enumWanInternetStatus;
    }
}
