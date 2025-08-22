package com.tplink.tpm5.component.more.pin.repository.bo;

import com.google.gson.annotations.SerializedName;

public class PinSettingsBean {
    @SerializedName("auto_unlock")
    private Boolean autoUnlock;
    @SerializedName("pin_code")
    private String pinCode;
    @SerializedName("pin_lock")
    private Boolean pinLock;
    @SerializedName("remaining_unlock_trial")
    private Integer remainingUnlockTrial;
    @SerializedName("sim_status")
    private String simStatus;

    public PinSettingsBean() {
    }

    public PinSettingsBean(boolean z10) {
        this.autoUnlock = Boolean.valueOf(z10);
    }

    public PinSettingsBean(boolean z10, String str) {
        this.pinLock = Boolean.valueOf(z10);
        this.pinCode = str;
    }

    public Boolean getAutoUnlock() {
        return this.autoUnlock;
    }

    public String getPinCode() {
        return this.pinCode;
    }

    public Boolean getPinLock() {
        return this.pinLock;
    }

    public Integer getRemainingUnlockTrial() {
        return this.remainingUnlockTrial;
    }

    public String getSimStatus() {
        return this.simStatus;
    }

    public void setAutoUnlock(Boolean bool) {
        this.autoUnlock = bool;
    }

    public void setPinCode(String str) {
        this.pinCode = str;
    }

    public void setPinLock(Boolean bool) {
        this.pinLock = bool;
    }

    public void setRemainingUnlockTrial(Integer num) {
        this.remainingUnlockTrial = num;
    }

    public void setSimStatus(String str) {
        this.simStatus = str;
    }
}
