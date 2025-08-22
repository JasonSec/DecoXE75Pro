package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;

public class QsEasyMeshBean {
    private static final int EASY_MESH_WPS_SUCCESS = 0;
    private static final int ERROR_NOT_SUPPORT_EASY_MESH = 3;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("last_error_code")
    private Integer lastErrorCode;
    private String mac;
    @SerializedName("scanning_time")
    private Integer maxScanningTime;
    @SerializedName("wps_state")
    private String status;

    public QsEasyMeshBean() {
    }

    public QsEasyMeshBean(String str) {
        this.deviceId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceMac() {
        return this.mac;
    }

    public Integer getLastErrorCode() {
        return this.lastErrorCode;
    }

    public Integer getMaxScanningTime() {
        return this.maxScanningTime;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isEasyMeshWpsSuccess() {
        return this.lastErrorCode.intValue() == 0;
    }

    public boolean isNotSupportEasyMesh() {
        return this.lastErrorCode.intValue() == 3;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceMac(String str) {
        this.mac = str;
    }

    public void setLastErrorCode(int i10) {
        this.lastErrorCode = Integer.valueOf(i10);
    }

    public void setMaxScanningTime(int i10) {
        this.maxScanningTime = Integer.valueOf(i10);
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
