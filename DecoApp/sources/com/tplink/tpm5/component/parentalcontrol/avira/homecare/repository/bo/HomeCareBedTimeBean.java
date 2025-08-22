package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class HomeCareBedTimeBean {
    @SerializedName("custom")
    private List<HomeCareClockTimeBean> customBedTime;
    @SerializedName("daily")
    private HomeCareClockTimeBean dailyBedTime;
    private Boolean enable;
    private String mode;
    @SerializedName("weekend")
    private HomeCareClockTimeBean weekendBedTime;
    @SerializedName("workday")
    private HomeCareClockTimeBean workdayBedTime;

    public List<HomeCareClockTimeBean> getCustomBedTime() {
        return this.customBedTime;
    }

    public HomeCareClockTimeBean getDailyBedTime() {
        return this.dailyBedTime;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public String getMode() {
        return this.mode;
    }

    public HomeCareClockTimeBean getWeekendBedTime() {
        return this.weekendBedTime;
    }

    public HomeCareClockTimeBean getWorkdayBedTime() {
        return this.workdayBedTime;
    }

    public void setCustomBedTime(List<HomeCareClockTimeBean> list) {
        this.customBedTime = list;
    }

    public void setDailyBedTime(HomeCareClockTimeBean homeCareClockTimeBean) {
        this.dailyBedTime = homeCareClockTimeBean;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setWeekendBedTime(HomeCareClockTimeBean homeCareClockTimeBean) {
        this.weekendBedTime = homeCareClockTimeBean;
    }

    public void setWorkdayBedTime(HomeCareClockTimeBean homeCareClockTimeBean) {
        this.workdayBedTime = homeCareClockTimeBean;
    }
}
