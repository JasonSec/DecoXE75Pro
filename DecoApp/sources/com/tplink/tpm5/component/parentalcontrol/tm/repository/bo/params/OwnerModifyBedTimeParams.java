package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class OwnerModifyBedTimeParams {
    @SerializedName("enable_workday_bed_time")
    private boolean isSetupSchoolNightBedTime;
    @SerializedName("enable_weekend_bed_time")
    private boolean isSetupWeekendNightBedTime;
    @SerializedName("workday_bed_time_begin")
    private Integer schoolNightTimeToSleep;
    @SerializedName("workday_bed_time_end")
    private Integer schoolNightTimeToWeekUp;
    @SerializedName("weekend_bed_time_begin")
    private Integer weekendNightTimeToSleep;
    @SerializedName("weekend_bed_time_end")
    private Integer weekendNightTimeToWeekUp;

    public Integer getSchoolNightTimeToSleep() {
        return this.schoolNightTimeToSleep;
    }

    public Integer getSchoolNightTimeToWeekUp() {
        return this.schoolNightTimeToWeekUp;
    }

    public Integer getWeekendNightTimeToSleep() {
        return this.weekendNightTimeToSleep;
    }

    public Integer getWeekendNightTimeToWeekUp() {
        return this.weekendNightTimeToWeekUp;
    }

    public boolean isSetupSchoolNightBedTime() {
        return this.isSetupSchoolNightBedTime;
    }

    public boolean isSetupWeekendNightBedTime() {
        return this.isSetupWeekendNightBedTime;
    }

    public void setSchoolNightTimeToSleep(Integer num) {
        this.schoolNightTimeToSleep = num;
    }

    public void setSchoolNightTimeToWeekUp(Integer num) {
        this.schoolNightTimeToWeekUp = num;
    }

    public void setSetupSchoolNightBedTime(boolean z10) {
        this.isSetupSchoolNightBedTime = z10;
    }

    public void setSetupWeekendNightBedTime(boolean z10) {
        this.isSetupWeekendNightBedTime = z10;
    }

    public void setWeekendNightTimeToSleep(Integer num) {
        this.weekendNightTimeToSleep = num;
    }

    public void setWeekendNightTimeToWeekUp(Integer num) {
        this.weekendNightTimeToWeekUp = num;
    }
}
