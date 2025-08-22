package com.tplink.tpm5.component.antivirus.tm.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class SettingDatabaseUpdateBean implements Serializable {
    @SerializedName("checked_time")
    private long checkedTime;
    @SerializedName("is_updating")
    private boolean isUpdating;
    private transient long timestamp = System.currentTimeMillis();

    public long getCheckedTime() {
        return this.checkedTime;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public boolean isUpdating() {
        return this.isUpdating;
    }

    public void setCheckedTime(long j10) {
        this.checkedTime = j10;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }

    public void setUpdating(boolean z10) {
        this.isUpdating = z10;
    }
}
