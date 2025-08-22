package com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base;

import androidx.annotation.NonNull;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class OwnerBean implements Comparable<OwnerBean>, Serializable {
    @SerializedName("bed_time")
    private BedTimeBean bedTimeBean;
    @SerializedName("client_list")
    @Expose(deserialize = false)
    private List<OwnerClientBean> clientBean = new ArrayList();
    @Expose(deserialize = false, serialize = false)
    private boolean enableWeekend;
    @Expose(deserialize = false, serialize = false)
    private boolean enableWorkday;
    @SerializedName("filter_level")
    private EnumTMPParentalControlFilterLevel filterLevel;
    @SerializedName("filter_level_detail")
    private FilterLevelDetailBean filterLevelDetailBean;
    @SerializedName("insights")
    @Expose(serialize = false)
    private int insightTimes;
    @SerializedName("internet_blocked")
    private boolean isInternetBlock;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    @SerializedName("owner_id")
    private String ownerId;
    @SerializedName("time_limits")
    private TimeLimitBean timeLimitBean;
    private Integer weekend;
    private Integer workday;

    public OwnerBean clone() {
        try {
            return (OwnerBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public int compareTo(@NonNull OwnerBean ownerBean) {
        if (getName() == null && ownerBean.getName() == null) {
            return 0;
        }
        if (getName() == null) {
            return 1;
        }
        if (ownerBean.getName() == null) {
            return -1;
        }
        if (!getName().equals(ownerBean.getName())) {
            return getName().compareTo(ownerBean.getName());
        }
        if (getInsightTimes() != ownerBean.getInsightTimes()) {
            return ownerBean.getInsightTimes() - getInsightTimes();
        }
        if (getOwnerId() == null && ownerBean.getOwnerId() == null) {
            return 0;
        }
        if (getOwnerId() == null) {
            return 1;
        }
        if (ownerBean.getOwnerId() == null) {
            return -1;
        }
        return getOwnerId().compareTo(ownerBean.getOwnerId());
    }

    public BedTimeBean getBedTimeBean() {
        return this.bedTimeBean;
    }

    public List<OwnerClientBean> getClientBean() {
        return this.clientBean;
    }

    public EnumTMPParentalControlFilterLevel getFilterLevel() {
        return this.filterLevel;
    }

    public FilterLevelDetailBean getFilterLevelDetailBean() {
        return this.filterLevelDetailBean;
    }

    public int getInsightTimes() {
        return this.insightTimes;
    }

    public String getName() {
        return this.name;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public TimeLimitBean getTimeLimitBean() {
        return this.timeLimitBean;
    }

    public Integer getWeekend() {
        return this.weekend;
    }

    public int getWeekendValue() {
        Integer num = this.weekend;
        if (num == null) {
            return 96;
        }
        return num.intValue();
    }

    public int getWorkDayValue() {
        Integer num = this.workday;
        if (num == null) {
            return 31;
        }
        return num.intValue();
    }

    public Integer getWorkday() {
        return this.workday;
    }

    public boolean isEnableWeekend() {
        boolean z10 = this.weekend != null;
        this.enableWeekend = z10;
        return z10;
    }

    public boolean isEnableWorkday() {
        boolean z10 = this.workday != null;
        this.enableWorkday = z10;
        return z10;
    }

    public boolean isInternetBlock() {
        return this.isInternetBlock;
    }

    public void merge(BedTimeBean bedTimeBean2) {
        BedTimeBean bedTimeBean3 = this.bedTimeBean;
        if (bedTimeBean3 != null && bedTimeBean2 != null) {
            bedTimeBean3.setSetupSchoolNightBedTime(bedTimeBean2.isSetupSchoolNightBedTime());
            this.bedTimeBean.setSetupWeekendNightBedTime(bedTimeBean2.isSetupWeekendNightBedTime());
            if (bedTimeBean2.isSetupSchoolNightBedTime()) {
                this.bedTimeBean.setSchoolNightTimeToSleep(bedTimeBean2.getSchoolNightTimeToSleep());
                this.bedTimeBean.setSchoolNightTimeToWeekUp(bedTimeBean2.getSchoolNightTimeToWeekUp());
            }
            if (bedTimeBean2.isSetupWeekendNightBedTime()) {
                this.bedTimeBean.setWeekendNightTimeToSleep(bedTimeBean2.getWeekendNightTimeToSleep());
                this.bedTimeBean.setWeekendNightTimeToWeekUp(bedTimeBean2.getWeekendNightTimeToWeekUp());
            }
        }
    }

    public void merge(TimeLimitBean timeLimitBean2) {
        TimeLimitBean timeLimitBean3 = this.timeLimitBean;
        if (timeLimitBean3 != null && timeLimitBean2 != null) {
            timeLimitBean3.setWorkdayLimitTime(timeLimitBean2.isWorkdayLimitTime());
            this.timeLimitBean.setWeekendLimitTime(timeLimitBean2.isWeekendLimitTime());
            if (timeLimitBean2.isWorkdayLimitTime()) {
                this.timeLimitBean.setWorkdayDailyTime(timeLimitBean2.getWorkdayDailyTime());
            }
            if (timeLimitBean2.isWeekendLimitTime()) {
                this.timeLimitBean.setWeekendDailyTime(timeLimitBean2.getWeekendDailyTime());
            }
        }
    }

    public void setBedTimeBean(BedTimeBean bedTimeBean2) {
        this.bedTimeBean = bedTimeBean2;
    }

    public void setClientBean(List<OwnerClientBean> list) {
        this.clientBean = list;
    }

    public void setEnableWeekend(boolean z10) {
        this.enableWeekend = z10;
    }

    public void setEnableWorkday(boolean z10) {
        this.enableWorkday = z10;
    }

    public void setFilterLevel(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel) {
        this.filterLevel = enumTMPParentalControlFilterLevel;
    }

    public void setFilterLevelDetailBean(FilterLevelDetailBean filterLevelDetailBean2) {
        this.filterLevelDetailBean = filterLevelDetailBean2;
    }

    public void setInsightTimes(int i10) {
        this.insightTimes = i10;
    }

    public void setInternetBlock(boolean z10) {
        this.isInternetBlock = z10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setTimeLimitBean(TimeLimitBean timeLimitBean2) {
        this.timeLimitBean = timeLimitBean2;
    }

    public void setWeekend(Integer num) {
        this.weekend = num;
    }

    public void setWorkday(Integer num) {
        this.workday = num;
    }
}
