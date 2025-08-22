package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.BedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.TimeLimitBean;

public class OwnerModifyTimeParams {
    @SerializedName("bed_time")
    private OwnerModifyBedTimeParams bedTimeBean;
    @SerializedName("owner_id")
    private String ownerId;
    @SerializedName("time_limits")
    private OwnerModifyTimeLimitParams timeLimitBean;
    private Integer weekend;
    private Integer workday;

    public OwnerModifyTimeParams() {
    }

    public OwnerModifyTimeParams(String str, TimeLimitBean timeLimitBean2, BedTimeBean bedTimeBean2, Integer num, Integer num2) {
        this.ownerId = str;
        this.workday = num;
        this.weekend = num2;
        insertTimeLimit(timeLimitBean2);
        insertBedTime(bedTimeBean2);
    }

    public OwnerModifyTimeParams(String str, OwnerModifyTimeLimitParams ownerModifyTimeLimitParams, OwnerModifyBedTimeParams ownerModifyBedTimeParams, Integer num, Integer num2) {
        this.ownerId = str;
        this.timeLimitBean = ownerModifyTimeLimitParams;
        this.bedTimeBean = ownerModifyBedTimeParams;
        this.workday = num;
        this.weekend = num2;
    }

    public OwnerModifyBedTimeParams getBedTimeBean() {
        return this.bedTimeBean;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public OwnerModifyTimeLimitParams getTimeLimitBean() {
        return this.timeLimitBean;
    }

    public Integer getWeekend() {
        return this.weekend;
    }

    public Integer getWorkday() {
        return this.workday;
    }

    public void insertBedTime(BedTimeBean bedTimeBean2) {
        OwnerModifyBedTimeParams ownerModifyBedTimeParams = new OwnerModifyBedTimeParams();
        this.bedTimeBean = ownerModifyBedTimeParams;
        ownerModifyBedTimeParams.setSetupSchoolNightBedTime(bedTimeBean2.isSetupSchoolNightBedTime());
        this.bedTimeBean.setSetupWeekendNightBedTime(bedTimeBean2.isSetupWeekendNightBedTime());
        int schoolNightTimeToSleep = bedTimeBean2.getSchoolNightTimeToSleep();
        int schoolNightTimeToWeekUp = bedTimeBean2.getSchoolNightTimeToWeekUp();
        int weekendNightTimeToSleep = bedTimeBean2.getWeekendNightTimeToSleep();
        int weekendNightTimeToWeekUp = bedTimeBean2.getWeekendNightTimeToWeekUp();
        Integer num = null;
        this.bedTimeBean.setSchoolNightTimeToSleep(schoolNightTimeToSleep >= 0 ? Integer.valueOf(schoolNightTimeToSleep) : null);
        this.bedTimeBean.setSchoolNightTimeToWeekUp(schoolNightTimeToWeekUp >= 0 ? Integer.valueOf(schoolNightTimeToWeekUp) : null);
        this.bedTimeBean.setWeekendNightTimeToSleep(weekendNightTimeToSleep >= 0 ? Integer.valueOf(weekendNightTimeToSleep) : null);
        OwnerModifyBedTimeParams ownerModifyBedTimeParams2 = this.bedTimeBean;
        if (weekendNightTimeToWeekUp >= 0) {
            num = Integer.valueOf(weekendNightTimeToWeekUp);
        }
        ownerModifyBedTimeParams2.setWeekendNightTimeToWeekUp(num);
    }

    public void insertTimeLimit(TimeLimitBean timeLimitBean2) {
        OwnerModifyTimeLimitParams ownerModifyTimeLimitParams = new OwnerModifyTimeLimitParams();
        this.timeLimitBean = ownerModifyTimeLimitParams;
        ownerModifyTimeLimitParams.setWorkdayLimitTime(timeLimitBean2.isWorkdayLimitTime());
        this.timeLimitBean.setWeekendLimitTime(timeLimitBean2.isWeekendLimitTime());
        int workdayDailyTime = timeLimitBean2.getWorkdayDailyTime();
        int weekendDailyTime = timeLimitBean2.getWeekendDailyTime();
        Integer num = null;
        this.timeLimitBean.setWorkdayDailyTime(workdayDailyTime > 0 ? Integer.valueOf(workdayDailyTime) : null);
        OwnerModifyTimeLimitParams ownerModifyTimeLimitParams2 = this.timeLimitBean;
        if (weekendDailyTime > 0) {
            num = Integer.valueOf(weekendDailyTime);
        }
        ownerModifyTimeLimitParams2.setWeekendDailyTime(num);
    }

    public void setBedTimeBean(OwnerModifyBedTimeParams ownerModifyBedTimeParams) {
        this.bedTimeBean = ownerModifyBedTimeParams;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setTimeLimitBean(OwnerModifyTimeLimitParams ownerModifyTimeLimitParams) {
        this.timeLimitBean = ownerModifyTimeLimitParams;
    }

    public void setWeekend(Integer num) {
        this.weekend = num;
    }

    public void setWorkday(Integer num) {
        this.workday = num;
    }
}
