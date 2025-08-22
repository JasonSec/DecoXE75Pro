package com.tplink.apps.network.tapo.bean.common.result;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.extensions.json.Base64TypeAdapter;

public class DeviceRunningInfoResult {
    protected String avatar;
    @SerializedName("device_on")
    protected boolean deviceOn;
    @SerializedName("fw_ver")
    protected String fwVer;
    @SerializedName("has_set_location_info")
    protected boolean hasSetLocationInfo;

    /* renamed from: ip  reason: collision with root package name */
    protected String f44756ip;
    protected String lang;
    protected Integer latitude;
    protected String location;
    protected Integer longitude;
    @JsonAdapter(Base64TypeAdapter.class)
    protected String nickname;
    @SerializedName("on_time")
    protected long onTime;
    @SerializedName("overheated")
    protected boolean overheated;
    protected Integer rssi;
    @SerializedName("signal_level")
    protected int signalLevel;

    public String getAvatar() {
        return this.avatar;
    }

    public String getFwVer() {
        return this.fwVer;
    }

    public String getIp() {
        return this.f44756ip;
    }

    public String getLang() {
        return this.lang;
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public String getLocation() {
        return this.location;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public String getNickname() {
        return this.nickname;
    }

    public long getOnTime() {
        return this.onTime;
    }

    public Integer getRssi() {
        return this.rssi;
    }

    public int getSignalLevel() {
        return this.signalLevel;
    }

    public boolean isDeviceOn() {
        return this.deviceOn;
    }

    public boolean isHasSetLocationInfo() {
        Integer num = this.longitude;
        return num != null && this.latitude != null && Math.abs(num.intValue()) <= 1800000 && Math.abs(this.latitude.intValue()) <= 900000;
    }

    public boolean isOverheated() {
        return this.overheated;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setDeviceOn(boolean z10) {
        this.deviceOn = z10;
    }

    public void setFwVer(String str) {
        this.fwVer = str;
    }

    public void setHasSetLocationInfo(boolean z10) {
        this.hasSetLocationInfo = z10;
    }

    public void setIp(String str) {
        this.f44756ip = str;
    }

    public void setLang(String str) {
        this.lang = str;
    }

    public void setLatitude(Integer num) {
        this.latitude = num;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setLongitude(Integer num) {
        this.longitude = num;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setOnTime(long j10) {
        this.onTime = j10;
    }

    public void setOverheated(boolean z10) {
        this.overheated = z10;
    }

    public void setRssi(Integer num) {
        this.rssi = num;
    }

    public void setSignalLevel(int i10) {
        this.signalLevel = i10;
    }
}
