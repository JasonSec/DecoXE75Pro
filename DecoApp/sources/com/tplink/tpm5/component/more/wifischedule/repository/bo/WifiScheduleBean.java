package com.tplink.tpm5.component.more.wifischedule.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class WifiScheduleBean implements Serializable {
    private boolean enable;
    @SerializedName("enable_band2_4")
    private Boolean enableBand24;
    @SerializedName("has_set_wifi_schedule")
    private boolean hasSetWifiSchedule;
    @SerializedName("time_begin")
    private Integer timeBegin;
    @SerializedName("time_end")
    private Integer timeEnd;

    public WifiScheduleBean() {
    }

    public WifiScheduleBean(boolean z10) {
        this.hasSetWifiSchedule = true;
        this.enable = z10;
    }

    public WifiScheduleBean(boolean z10, Integer num, Integer num2, Boolean bool) {
        this.hasSetWifiSchedule = true;
        this.enable = z10;
        this.timeBegin = num;
        this.timeEnd = num2;
        this.enableBand24 = bool;
    }

    public Integer getTimeBegin() {
        return this.timeBegin;
    }

    public Integer getTimeEnd() {
        return this.timeEnd;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public Boolean isEnableBand24() {
        return this.enableBand24;
    }

    public boolean isSetWifiSchedule() {
        return this.hasSetWifiSchedule;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setEnableBand24(Boolean bool) {
        this.enableBand24 = bool;
    }

    public void setTimeBegin(Integer num) {
        this.timeBegin = num;
    }

    public void setTimeEnd(Integer num) {
        this.timeEnd = num;
    }

    public void setWifiSchedule(boolean z10) {
        this.hasSetWifiSchedule = z10;
    }
}
