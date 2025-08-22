package com.tplink.tpm5.component.more.firmware.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class UpdateTimeBean implements Serializable {
    @SerializedName("reboot_time")
    private int rebootTime;
    @SerializedName("sync_time")
    private int syncTime;
    @SerializedName("upgrade_time")
    private int upgradeTime;

    public int getRebootTime() {
        return this.rebootTime;
    }

    public int getSyncTime() {
        return this.syncTime;
    }

    public int getUpgradeTime() {
        return this.upgradeTime;
    }

    public void setRebootTime(int i10) {
        this.rebootTime = i10;
    }

    public void setSyncTime(int i10) {
        this.syncTime = i10;
    }

    public void setUpgradeTime(int i10) {
        this.upgradeTime = i10;
    }
}
