package com.tplink.tpm5.component.more.ecomode.general.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class PowerModeBean implements Serializable {
    @SerializedName("schedule_mode")
    private String scheduleMode;
    @SerializedName("time_begin")
    private Integer timeBegin;
    @SerializedName("time_end")
    private Integer timeEnd;
    private String type;

    public PowerModeBean() {
    }

    public PowerModeBean(PowerModeBean powerModeBean) {
        this.type = powerModeBean.getType();
        this.scheduleMode = powerModeBean.getScheduleMode();
        this.timeBegin = powerModeBean.getTimeBegin();
        this.timeEnd = powerModeBean.getTimeEnd();
    }

    public PowerModeBean(String str, String str2, Integer num, Integer num2) {
        this.type = str;
        this.scheduleMode = str2;
        this.timeBegin = num;
        this.timeEnd = num2;
    }

    public String getScheduleMode() {
        return this.scheduleMode;
    }

    public Integer getTimeBegin() {
        return this.timeBegin;
    }

    public Integer getTimeEnd() {
        return this.timeEnd;
    }

    public String getType() {
        return this.type;
    }

    public void setScheduleMode(String str) {
        this.scheduleMode = str;
    }

    public void setTimeBegin(Integer num) {
        this.timeBegin = num;
    }

    public void setTimeEnd(Integer num) {
        this.timeEnd = num;
    }

    public void setType(String str) {
        this.type = str;
    }
}
