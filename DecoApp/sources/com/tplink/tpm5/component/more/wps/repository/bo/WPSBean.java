package com.tplink.tpm5.component.more.wps.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class WPSBean implements Serializable {
    @SerializedName("client_accessed")
    private boolean clientAccessed;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("last_error_code")
    private int lastErrorCode;
    @SerializedName("remaing_time")
    private int remaingTime;
    @SerializedName("wps_state")
    private EnumWPSStatus wpsState;

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getLastErrorCode() {
        return this.lastErrorCode;
    }

    public int getRemaingTime() {
        return this.remaingTime;
    }

    public EnumWPSStatus getWpsState() {
        return this.wpsState;
    }

    public boolean isClientAccessed() {
        return this.clientAccessed;
    }

    public void setClientAccessed(boolean z10) {
        this.clientAccessed = z10;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setLastErrorCode(int i10) {
        this.lastErrorCode = i10;
    }

    public void setRemaingTime(int i10) {
        this.remaingTime = i10;
    }

    public void setWpsState(EnumWPSStatus enumWPSStatus) {
        this.wpsState = enumWPSStatus;
    }
}
