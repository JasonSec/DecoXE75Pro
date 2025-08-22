package com.tplink.tpm5.component.analysis.bean.functionusage;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult;

public class SpeedTestUsageLabel extends BaseUsageLabel {
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("down_speed")
    private long downloadSpeed;
    @SerializedName("host_name")
    private String hostName;
    @SerializedName("is_auto")
    private Boolean isAuto;
    @SerializedName("last_speed_test_time")
    private long lastSpeedTestTime;
    @SerializedName("name")
    private String locationName;
    @SerializedName("up_speed")
    private long uploadSpeed;

    public SpeedTestUsageLabel(String str, String str2, UserRole userRole, String str3, SpeedTestBean speedTestBean, SpeedTestServerResult speedTestServerResult) {
        super(str, str2, userRole);
        this.deviceModel = str3;
        this.uploadSpeed = speedTestBean.getUploadSpeed();
        this.downloadSpeed = speedTestBean.getDownloadSpeed();
        this.lastSpeedTestTime = speedTestBean.getLastSpeedTestTime();
        if (speedTestServerResult != null) {
            this.isAuto = speedTestServerResult.getAutoSelect();
            String serverId = speedTestServerResult.getServerId();
            Boolean bool = this.isAuto;
            if (bool != null && !bool.booleanValue() && serverId != null) {
                for (SpeedTestServerBean next : speedTestServerResult.getServerList()) {
                    if (serverId.equals(next.getServerId())) {
                        this.hostName = next.getHostName();
                        this.locationName = next.getLocationName();
                        return;
                    }
                }
            }
        }
    }

    public Boolean getAuto() {
        return this.isAuto;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public long getDownloadSpeed() {
        return this.downloadSpeed;
    }

    public String getHostName() {
        return this.hostName;
    }

    public long getLastSpeedTestTime() {
        return this.lastSpeedTestTime;
    }

    public String getLocationName() {
        return this.locationName;
    }

    public long getUploadSpeed() {
        return this.uploadSpeed;
    }

    public void setAuto(Boolean bool) {
        this.isAuto = bool;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDownloadSpeed(long j10) {
        this.downloadSpeed = j10;
    }

    public void setHostName(String str) {
        this.hostName = str;
    }

    public void setLastSpeedTestTime(long j10) {
        this.lastSpeedTestTime = j10;
    }

    public void setLocationName(String str) {
        this.locationName = str;
    }

    public void setUploadSpeed(long j10) {
        this.uploadSpeed = j10;
    }
}
