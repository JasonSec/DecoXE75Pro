package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class TimeLimitBean implements Serializable {
    @SerializedName("enable_weekend_time_limit")
    private boolean isWeekendLimitTime;
    @SerializedName("enable_workday_time_limit")
    private boolean isWorkdayLimitTime;
    @SerializedName("weekend_daily_time")
    private int weekendDailyTime;
    @SerializedName("workday_daily_time")
    private int workdayDailyTime;

    public int getWeekendDailyTime() {
        return this.weekendDailyTime;
    }

    public int getWorkdayDailyTime() {
        return this.workdayDailyTime;
    }

    public boolean isWeekendLimitTime() {
        return this.isWeekendLimitTime;
    }

    public boolean isWorkdayLimitTime() {
        return this.isWorkdayLimitTime;
    }

    public void setWeekendDailyTime(int i10) {
        this.weekendDailyTime = i10;
    }

    public void setWeekendLimitTime(boolean z10) {
        this.isWeekendLimitTime = z10;
    }

    public void setWorkdayDailyTime(int i10) {
        this.workdayDailyTime = i10;
    }

    public void setWorkdayLimitTime(boolean z10) {
        this.isWorkdayLimitTime = z10;
    }
}
