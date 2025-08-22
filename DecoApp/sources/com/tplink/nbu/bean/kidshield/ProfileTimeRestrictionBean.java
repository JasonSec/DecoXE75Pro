package com.tplink.nbu.bean.kidshield;

import android.os.Parcel;
import android.os.Parcelable;

public class ProfileTimeRestrictionBean implements Parcelable {
    public static final Parcelable.Creator<ProfileTimeRestrictionBean> CREATOR = new Parcelable.Creator<ProfileTimeRestrictionBean>() {
        public ProfileTimeRestrictionBean createFromParcel(Parcel parcel) {
            return new ProfileTimeRestrictionBean(parcel);
        }

        public ProfileTimeRestrictionBean[] newArray(int i10) {
            return new ProfileTimeRestrictionBean[i10];
        }
    };
    private Integer adjustTime;
    private ProfileBedTimeBean bedTime;
    private Integer blockDuration;
    private String blockReason;
    private Long blockTime;
    private ProfileOffTimeBean offTime;
    private ProfileTimeLimitBean timeLimit;
    private Integer todayScreenTimeLimit;
    private Integer todayScreenTimeUsed;

    public ProfileTimeRestrictionBean() {
    }

    protected ProfileTimeRestrictionBean(Parcel parcel) {
        this.bedTime = (ProfileBedTimeBean) parcel.readParcelable(ProfileBedTimeBean.class.getClassLoader());
        this.timeLimit = (ProfileTimeLimitBean) parcel.readParcelable(ProfileTimeLimitBean.class.getClassLoader());
        this.offTime = (ProfileOffTimeBean) parcel.readParcelable(ProfileOffTimeBean.class.getClassLoader());
        Class<Integer> cls = Integer.class;
        this.adjustTime = (Integer) parcel.readValue(cls.getClassLoader());
        this.blockDuration = (Integer) parcel.readValue(cls.getClassLoader());
        this.blockTime = (Long) parcel.readValue(Long.class.getClassLoader());
        this.todayScreenTimeLimit = (Integer) parcel.readValue(cls.getClassLoader());
        this.todayScreenTimeUsed = (Integer) parcel.readValue(cls.getClassLoader());
        this.blockReason = (String) parcel.readValue(String.class.getClassLoader());
    }

    public int describeContents() {
        return 0;
    }

    public Integer getAdjustTime() {
        return this.adjustTime;
    }

    public ProfileBedTimeBean getBedTime() {
        return this.bedTime;
    }

    public Integer getBlockDuration() {
        return this.blockDuration;
    }

    public String getBlockReason() {
        return this.blockReason;
    }

    public Long getBlockTime() {
        return this.blockTime;
    }

    public ProfileOffTimeBean getOffTime() {
        return this.offTime;
    }

    public ProfileTimeLimitBean getTimeLimit() {
        return this.timeLimit;
    }

    public Integer getTodayScreenTimeLimit() {
        return this.todayScreenTimeLimit;
    }

    public Integer getTodayScreenTimeUsed() {
        return this.todayScreenTimeUsed;
    }

    public void readFromParcel(Parcel parcel) {
        this.bedTime = (ProfileBedTimeBean) parcel.readParcelable(ProfileBedTimeBean.class.getClassLoader());
        this.timeLimit = (ProfileTimeLimitBean) parcel.readParcelable(ProfileTimeLimitBean.class.getClassLoader());
        this.offTime = (ProfileOffTimeBean) parcel.readParcelable(ProfileOffTimeBean.class.getClassLoader());
        Class<Integer> cls = Integer.class;
        this.adjustTime = (Integer) parcel.readValue(cls.getClassLoader());
        this.blockDuration = (Integer) parcel.readValue(cls.getClassLoader());
        this.blockTime = (Long) parcel.readValue(Long.class.getClassLoader());
        this.todayScreenTimeLimit = (Integer) parcel.readValue(cls.getClassLoader());
        this.todayScreenTimeUsed = (Integer) parcel.readValue(cls.getClassLoader());
        this.blockReason = (String) parcel.readValue(String.class.getClassLoader());
    }

    public void setAdjustTime(Integer num) {
        this.adjustTime = num;
    }

    public void setBedTime(ProfileBedTimeBean profileBedTimeBean) {
        this.bedTime = profileBedTimeBean;
    }

    public void setBlockDuration(Integer num) {
        this.blockDuration = num;
    }

    public void setBlockReason(String str) {
        this.blockReason = str;
    }

    public void setBlockTime(Long l10) {
        this.blockTime = l10;
    }

    public void setOffTime(ProfileOffTimeBean profileOffTimeBean) {
        this.offTime = profileOffTimeBean;
    }

    public void setTimeLimit(ProfileTimeLimitBean profileTimeLimitBean) {
        this.timeLimit = profileTimeLimitBean;
    }

    public void setTodayScreenTimeLimit(Integer num) {
        this.todayScreenTimeLimit = num;
    }

    public void setTodayScreenTimeUsed(Integer num) {
        this.todayScreenTimeUsed = num;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.bedTime, i10);
        parcel.writeParcelable(this.timeLimit, i10);
        parcel.writeParcelable(this.offTime, i10);
        parcel.writeValue(this.adjustTime);
        parcel.writeValue(this.blockDuration);
        parcel.writeValue(this.blockTime);
        parcel.writeValue(this.todayScreenTimeLimit);
        parcel.writeValue(this.todayScreenTimeUsed);
        parcel.writeValue(this.blockReason);
    }
}
