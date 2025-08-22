package com.tplink.tpm5.component.parentalcontrol.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

@Deprecated
public class HomeCareServerInfoBean implements Serializable {
    @SerializedName("expired_timestamp")
    private long expiredTimestamp;
    @SerializedName("has_pay_firmware")
    private boolean hasPayFirmware;
    @SerializedName("is_expired")
    private boolean isExpired;

    public boolean getExpired() {
        return this.isExpired;
    }

    public long getExpiredTimestamp() {
        return this.expiredTimestamp;
    }

    public boolean getHasPayFirmware() {
        return this.hasPayFirmware;
    }

    public void setExpired(boolean z10) {
        this.isExpired = z10;
    }

    public void setExpiredTimestamp(long j10) {
        this.expiredTimestamp = j10;
    }

    public void setHasPayFirmware(boolean z10) {
        this.hasPayFirmware = z10;
    }
}
