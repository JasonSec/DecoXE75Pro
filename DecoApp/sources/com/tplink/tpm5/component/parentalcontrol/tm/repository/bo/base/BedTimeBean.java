package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base;

import android.os.Parcel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class BedTimeBean implements Serializable {
    @SerializedName("enable_workday_bed_time")
    private boolean isSetupSchoolNightBedTime;
    @SerializedName("enable_weekend_bed_time")
    private boolean isSetupWeekendNightBedTime;
    @SerializedName("workday_bed_time_begin")
    private int schoolNightTimeToSleep;
    @SerializedName("workday_bed_time_end")
    private int schoolNightTimeToWeekUp;
    @SerializedName("weekend_bed_time_begin")
    private int weekendNightTimeToSleep;
    @SerializedName("weekend_bed_time_end")
    private int weekendNightTimeToWeekUp;

    public BedTimeBean() {
    }

    protected BedTimeBean(Parcel parcel) {
        boolean z10 = true;
        this.isSetupSchoolNightBedTime = parcel.readByte() != 0;
        this.schoolNightTimeToSleep = parcel.readInt();
        this.schoolNightTimeToWeekUp = parcel.readInt();
        this.isSetupWeekendNightBedTime = parcel.readByte() == 0 ? false : z10;
        this.weekendNightTimeToSleep = parcel.readInt();
        this.weekendNightTimeToWeekUp = parcel.readInt();
    }

    public int getSchoolNightTimeToSleep() {
        return this.schoolNightTimeToSleep;
    }

    public int getSchoolNightTimeToWeekUp() {
        return this.schoolNightTimeToWeekUp;
    }

    public int getWeekendNightTimeToSleep() {
        return this.weekendNightTimeToSleep;
    }

    public int getWeekendNightTimeToWeekUp() {
        return this.weekendNightTimeToWeekUp;
    }

    public boolean isSetupSchoolNightBedTime() {
        return this.isSetupSchoolNightBedTime;
    }

    public boolean isSetupWeekendNightBedTime() {
        return this.isSetupWeekendNightBedTime;
    }

    public void setSchoolNightTimeToSleep(int i10) {
        this.schoolNightTimeToSleep = i10;
    }

    public void setSchoolNightTimeToWeekUp(int i10) {
        this.schoolNightTimeToWeekUp = i10;
    }

    public void setSetupSchoolNightBedTime(boolean z10) {
        this.isSetupSchoolNightBedTime = z10;
    }

    public void setSetupWeekendNightBedTime(boolean z10) {
        this.isSetupWeekendNightBedTime = z10;
    }

    public void setWeekendNightTimeToSleep(int i10) {
        this.weekendNightTimeToSleep = i10;
    }

    public void setWeekendNightTimeToWeekUp(int i10) {
        this.weekendNightTimeToWeekUp = i10;
    }
}
