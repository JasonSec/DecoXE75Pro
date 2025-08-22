package com.tplink.apps.network.tapo.bean.quicksetup.params;

import com.google.gson.annotations.SerializedName;

public class DeviceTimeParams {
    private Integer latitude;
    private Integer longitude;
    private String region;
    @SerializedName("time_diff")
    private int timeDiff;
    private long timestamp;

    public DeviceTimeParams() {
    }

    public DeviceTimeParams(long j10, int i10, String str) {
        this.timestamp = j10;
        this.timeDiff = i10;
        this.region = str;
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public String getRegion() {
        return this.region;
    }

    public int getTimeDiff() {
        return this.timeDiff;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setLatitude(Integer num) {
        this.latitude = num;
    }

    public void setLongitude(Integer num) {
        this.longitude = num;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setTimeDiff(int i10) {
        this.timeDiff = i10;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
