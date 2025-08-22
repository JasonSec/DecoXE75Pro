package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HomeCareAppLimitItemBean {
    @SerializedName("app_list")
    private List<Integer> appList;
    @SerializedName("category_list")
    private List<Integer> categoryList;
    @SerializedName("custom_time")
    private List<Integer> customTime;
    @SerializedName("daily_time")
    private Integer dailyTime;
    private Boolean enable;
    @SerializedName("enable_custom_day")
    private Byte enableCustomDay;

    /* renamed from: id  reason: collision with root package name */
    private Integer f75551id;
    private String mode;
    @SerializedName("weekend_time")
    private Integer weekendTime;
    @SerializedName("enable_weekend")
    private Boolean weekendTimeLimit;
    @SerializedName("workday_time")
    private Integer workdayTime;
    @SerializedName("enable_workday")
    private Boolean workdayTimeLimit;

    public HomeCareAppLimitItemBean() {
    }

    public HomeCareAppLimitItemBean(HomeCareAppLimitItemBean homeCareAppLimitItemBean) {
        this.f75551id = homeCareAppLimitItemBean.f75551id;
        this.enable = homeCareAppLimitItemBean.getEnable();
        this.categoryList = homeCareAppLimitItemBean.getCategoryList() == null ? new ArrayList() : new ArrayList(homeCareAppLimitItemBean.getCategoryList());
        this.appList = homeCareAppLimitItemBean.getAppList() == null ? new ArrayList() : new ArrayList(homeCareAppLimitItemBean.getAppList());
        this.mode = homeCareAppLimitItemBean.getMode();
        this.dailyTime = homeCareAppLimitItemBean.getDailyTime();
        this.workdayTimeLimit = homeCareAppLimitItemBean.getWorkdayTimeLimit();
        this.workdayTime = homeCareAppLimitItemBean.getWorkdayTime();
        this.weekendTimeLimit = homeCareAppLimitItemBean.getWeekendTimeLimit();
        this.weekendTime = homeCareAppLimitItemBean.getWeekendTime();
        this.enableCustomDay = homeCareAppLimitItemBean.getEnableCustomDay();
        if (homeCareAppLimitItemBean.getCustomTime() != null) {
            this.customTime = new ArrayList(homeCareAppLimitItemBean.getCustomTime());
        } else {
            this.customTime = new ArrayList(Arrays.asList(new Integer[]{0, 0, 0, 0, 0, 0, 0}));
        }
    }

    public HomeCareAppLimitItemBean(List<Integer> list, List<Integer> list2) {
        this.categoryList = list;
        this.appList = list2;
    }

    public List<Integer> getAppList() {
        return this.appList;
    }

    public List<Integer> getCategoryList() {
        return this.categoryList;
    }

    public List<Integer> getCustomTime() {
        return this.customTime;
    }

    public Integer getDailyTime() {
        return this.dailyTime;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Byte getEnableCustomDay() {
        return this.enableCustomDay;
    }

    public Integer getId() {
        return this.f75551id;
    }

    public String getMode() {
        return this.mode;
    }

    public Integer getWeekendTime() {
        return this.weekendTime;
    }

    public Boolean getWeekendTimeLimit() {
        return this.weekendTimeLimit;
    }

    public Integer getWorkdayTime() {
        return this.workdayTime;
    }

    public Boolean getWorkdayTimeLimit() {
        return this.workdayTimeLimit;
    }

    public void merge(HomeCareAppLimitItemBean homeCareAppLimitItemBean) {
        if (homeCareAppLimitItemBean.getId() != null) {
            this.f75551id = homeCareAppLimitItemBean.f75551id;
        }
        if (homeCareAppLimitItemBean.getEnable() != null) {
            this.enable = homeCareAppLimitItemBean.enable;
        }
        this.categoryList = new ArrayList();
        if (homeCareAppLimitItemBean.getCategoryList() != null) {
            this.categoryList.addAll(homeCareAppLimitItemBean.categoryList);
        }
        this.appList = new ArrayList();
        if (homeCareAppLimitItemBean.getAppList() != null) {
            this.appList.addAll(homeCareAppLimitItemBean.appList);
        }
        if (homeCareAppLimitItemBean.getMode() != null) {
            this.mode = homeCareAppLimitItemBean.mode;
        }
        if (homeCareAppLimitItemBean.getDailyTime() != null) {
            this.dailyTime = homeCareAppLimitItemBean.dailyTime;
        }
        if (homeCareAppLimitItemBean.getWorkdayTimeLimit() != null) {
            this.workdayTimeLimit = homeCareAppLimitItemBean.workdayTimeLimit;
        }
        if (homeCareAppLimitItemBean.getWorkdayTime() != null) {
            this.workdayTime = homeCareAppLimitItemBean.workdayTime;
        }
        if (homeCareAppLimitItemBean.getWeekendTimeLimit() != null) {
            this.weekendTimeLimit = homeCareAppLimitItemBean.weekendTimeLimit;
        }
        if (homeCareAppLimitItemBean.getWeekendTime() != null) {
            this.weekendTime = homeCareAppLimitItemBean.weekendTime;
        }
        if (homeCareAppLimitItemBean.getEnableCustomDay() != null) {
            this.enableCustomDay = homeCareAppLimitItemBean.enableCustomDay;
        }
        if (homeCareAppLimitItemBean.getCustomTime() != null) {
            this.customTime = new ArrayList(homeCareAppLimitItemBean.customTime);
        }
    }

    public void setAppList(List<Integer> list) {
        this.appList = list;
    }

    public void setCategoryList(List<Integer> list) {
        this.categoryList = list;
    }

    public void setCustomTime(List<Integer> list) {
        this.customTime = list;
    }

    public void setDailyTime(Integer num) {
        this.dailyTime = num;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setEnableCustomDay(Byte b10) {
        this.enableCustomDay = b10;
    }

    public void setId(Integer num) {
        this.f75551id = num;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setWeekendTime(Integer num) {
        this.weekendTime = num;
    }

    public void setWeekendTimeLimit(Boolean bool) {
        this.weekendTimeLimit = bool;
    }

    public void setWorkdayTime(Integer num) {
        this.workdayTime = num;
    }

    public void setWorkdayTimeLimit(Boolean bool) {
        this.workdayTimeLimit = bool;
    }
}
