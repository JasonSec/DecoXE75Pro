package com.tplink.tpm5.component.analysis.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class DeviceResourceAnalysisResult {
    @SerializedName("cpu_frequency")
    private int cpuFrequency;
    @SerializedName("cpu_idle_percentage")
    private int cpuIdlePercentage;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("free_memory")
    private int freeMemory;
    @SerializedName("total_memory")
    private int totalMemory;

    public int getCpuFrequency() {
        return this.cpuFrequency;
    }

    public int getCpuIdlePercentage() {
        return this.cpuIdlePercentage;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getFreeMemory() {
        return this.freeMemory;
    }

    public int getTotalMemory() {
        return this.totalMemory;
    }

    public void setCpuFrequency(int i10) {
        this.cpuFrequency = i10;
    }

    public void setCpuIdlePercentage(int i10) {
        this.cpuIdlePercentage = i10;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setFreeMemory(int i10) {
        this.freeMemory = i10;
    }

    public void setTotalMemory(int i10) {
        this.totalMemory = i10;
    }
}
