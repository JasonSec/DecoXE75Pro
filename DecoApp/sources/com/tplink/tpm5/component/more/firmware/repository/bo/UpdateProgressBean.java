package com.tplink.tpm5.component.more.firmware.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class UpdateProgressBean implements Serializable {
    @SerializedName("download_progress")
    @JsonAdapter(DownloadProgressAdapter.class)
    private int downloadProgress;
    @SerializedName("reboot_time")
    private int rebootTime;
    private String status;
    @SerializedName("upgrade_time")
    private int upgradeTime;

    @Retention(RetentionPolicy.SOURCE)
    public @interface UpdateStatus {
        public static final String DOWNLOADED = "downloaded";
        public static final String DOWNLOADING = "downloading";
        public static final String FAIL = "fail";
        public static final String IDLE = "idle";
        public static final String PREPARING = "preparing";
        public static final String REBOOTING = "rebooting";
        public static final String UPGRADING = "upgrading";
    }

    public int getDownloadProgress() {
        return this.downloadProgress;
    }

    public int getRebootTime() {
        return this.rebootTime;
    }

    public String getStatus() {
        return this.status;
    }

    public int getUpgradeTime() {
        return this.upgradeTime;
    }

    public void setDownloadProgress(int i10) {
        this.downloadProgress = i10;
    }

    public void setRebootTime(int i10) {
        this.rebootTime = i10;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setUpgradeTime(int i10) {
        this.upgradeTime = i10;
    }
}
