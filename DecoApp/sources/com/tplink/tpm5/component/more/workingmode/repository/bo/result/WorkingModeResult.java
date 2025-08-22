package com.tplink.tpm5.component.more.workingmode.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class WorkingModeResult {
    @SerializedName("need_set_wan")
    private boolean needSetWan;
    @SerializedName("reboot_time")
    private int rebootTime;

    public WorkingModeResult() {
    }

    public WorkingModeResult(int i10) {
        this.rebootTime = i10;
        this.needSetWan = false;
    }

    public int getRebootTime() {
        return this.rebootTime;
    }

    public boolean isNeedSetWan() {
        return this.needSetWan;
    }

    public void setNeedSetWan(boolean z10) {
        this.needSetWan = z10;
    }

    public void setRebootTime(int i10) {
        this.rebootTime = i10;
    }
}
