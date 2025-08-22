package com.tplink.tpm5.component.more.speedtest.repository.bo;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.sql.Timestamp;

public class SpeedTestBean implements Serializable, Comparable<SpeedTestBean> {
    @SerializedName("down_speed")
    private long downloadSpeed;
    @SerializedName("ever_tested")
    private boolean isEverTested = true;
    @SerializedName("last_speed_test_time")
    private long lastSpeedTestTime;
    private String mac;
    @SerializedName("ping_jitter")
    private Double pingJitter;
    @SerializedName("ping_time")
    private Double pingTime;
    @SerializedName("status")
    private EnumTMPSpeedTestStatus status;
    @SerializedName("up_speed")
    private long uploadSpeed;

    public int compareTo(@NonNull SpeedTestBean speedTestBean) {
        return -new Timestamp(this.lastSpeedTestTime * 1000).compareTo(new Timestamp(speedTestBean.getLastSpeedTestTime() * 1000));
    }

    public long getDownloadSpeed() {
        return this.downloadSpeed;
    }

    public long getLastSpeedTestTime() {
        return this.lastSpeedTestTime;
    }

    public String getMac() {
        return this.mac;
    }

    public Double getPingJitter() {
        return this.pingJitter;
    }

    public Double getPingTime() {
        return this.pingTime;
    }

    public EnumTMPSpeedTestStatus getStatus() {
        return this.status;
    }

    public long getUploadSpeed() {
        return this.uploadSpeed;
    }

    public boolean isEverTested() {
        return this.isEverTested;
    }

    public void setDownloadSpeed(long j10) {
        this.downloadSpeed = j10;
    }

    public void setEverTested(boolean z10) {
        this.isEverTested = z10;
    }

    public void setLastSpeedTestTime(long j10) {
        this.lastSpeedTestTime = j10;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setPingJitter(Double d10) {
        this.pingJitter = d10;
    }

    public void setPingTime(Double d10) {
        this.pingTime = d10;
    }

    public void setStatus(EnumTMPSpeedTestStatus enumTMPSpeedTestStatus) {
        this.status = enumTMPSpeedTestStatus;
    }

    public void setUploadSpeed(long j10) {
        this.uploadSpeed = j10;
    }
}
