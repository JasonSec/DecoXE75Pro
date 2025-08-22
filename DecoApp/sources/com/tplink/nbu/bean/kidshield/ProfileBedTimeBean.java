package com.tplink.nbu.bean.kidshield;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public class ProfileBedTimeBean implements Parcelable {
    public static final Parcelable.Creator<ProfileBedTimeBean> CREATOR = new Parcelable.Creator<ProfileBedTimeBean>() {
        public ProfileBedTimeBean createFromParcel(Parcel parcel) {
            return new ProfileBedTimeBean(parcel);
        }

        public ProfileBedTimeBean[] newArray(int i10) {
            return new ProfileBedTimeBean[i10];
        }
    };
    private List<ClockTimeBean> customBedTime;
    private ClockTimeBean dailyBedTime;
    private Boolean enable;
    private String mode;
    @SerializedName("unlockBedTimeLimitEndsAt")
    private Long unlockBedTimeLimitEnd;
    private ClockTimeBean weekendBedTime;
    private ClockTimeBean workdayBedTime;

    public static class ClockTimeBean implements Parcelable {
        public static final Parcelable.Creator<ClockTimeBean> CREATOR = new Parcelable.Creator<ClockTimeBean>() {
            public ClockTimeBean createFromParcel(Parcel parcel) {
                return new ClockTimeBean(parcel);
            }

            public ClockTimeBean[] newArray(int i10) {
                return new ClockTimeBean[i10];
            }
        };
        private Integer beginTime;
        private Boolean enable;
        private Integer endTime;

        public ClockTimeBean() {
        }

        public ClockTimeBean(int i10, int i11) {
            this.beginTime = Integer.valueOf(i10);
            this.endTime = Integer.valueOf(i11);
        }

        protected ClockTimeBean(Parcel parcel) {
            this.enable = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
            Class<Integer> cls = Integer.class;
            this.beginTime = (Integer) parcel.readValue(cls.getClassLoader());
            this.endTime = (Integer) parcel.readValue(cls.getClassLoader());
        }

        public ClockTimeBean(boolean z10, int i10, int i11) {
            this.enable = Boolean.valueOf(z10);
            this.beginTime = Integer.valueOf(i10);
            this.endTime = Integer.valueOf(i11);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ClockTimeBean clockTimeBean = (ClockTimeBean) obj;
            return Objects.equals(this.enable, clockTimeBean.enable) && Objects.equals(this.beginTime, clockTimeBean.beginTime) && Objects.equals(this.endTime, clockTimeBean.endTime);
        }

        public Integer getBegin() {
            return this.beginTime;
        }

        public Boolean getEnable() {
            return this.enable;
        }

        public Integer getEnd() {
            return this.endTime;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.enable, this.beginTime, this.endTime});
        }

        public void setBegin(Integer num) {
            this.beginTime = num;
        }

        public void setEnable(Boolean bool) {
            this.enable = bool;
        }

        public void setEnd(Integer num) {
            this.endTime = num;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeValue(this.enable);
            parcel.writeValue(this.beginTime);
            parcel.writeValue(this.endTime);
        }
    }

    public ProfileBedTimeBean() {
    }

    protected ProfileBedTimeBean(Parcel parcel) {
        this.mode = parcel.readString();
        this.enable = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.unlockBedTimeLimitEnd = (Long) parcel.readValue(Long.class.getClassLoader());
        Class<ClockTimeBean> cls = ClockTimeBean.class;
        this.dailyBedTime = (ClockTimeBean) parcel.readParcelable(cls.getClassLoader());
        this.workdayBedTime = (ClockTimeBean) parcel.readParcelable(cls.getClassLoader());
        this.weekendBedTime = (ClockTimeBean) parcel.readParcelable(cls.getClassLoader());
        this.customBedTime = parcel.createTypedArrayList(ClockTimeBean.CREATOR);
    }

    public int describeContents() {
        return 0;
    }

    public List<ClockTimeBean> getCustomBedTime() {
        return this.customBedTime;
    }

    public ClockTimeBean getDailyBedTime() {
        return this.dailyBedTime;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public String getMode() {
        return this.mode;
    }

    public Long getUnlockBedTimeLimitEnd() {
        return this.unlockBedTimeLimitEnd;
    }

    public ClockTimeBean getWeekendBedTime() {
        return this.weekendBedTime;
    }

    public ClockTimeBean getWorkdayBedTime() {
        return this.workdayBedTime;
    }

    public void readFromParcel(Parcel parcel) {
        this.mode = parcel.readString();
        this.enable = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.unlockBedTimeLimitEnd = (Long) parcel.readValue(Long.class.getClassLoader());
        Class<ClockTimeBean> cls = ClockTimeBean.class;
        this.dailyBedTime = (ClockTimeBean) parcel.readParcelable(cls.getClassLoader());
        this.workdayBedTime = (ClockTimeBean) parcel.readParcelable(cls.getClassLoader());
        this.weekendBedTime = (ClockTimeBean) parcel.readParcelable(cls.getClassLoader());
        this.customBedTime = parcel.createTypedArrayList(ClockTimeBean.CREATOR);
    }

    public void setCustomBedTime(List<ClockTimeBean> list) {
        this.customBedTime = list;
    }

    public void setDailyBedTime(ClockTimeBean clockTimeBean) {
        this.dailyBedTime = clockTimeBean;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setUnlockBedTimeLimitEnd(Long l10) {
        this.unlockBedTimeLimitEnd = l10;
    }

    public void setWeekendBedTime(ClockTimeBean clockTimeBean) {
        this.weekendBedTime = clockTimeBean;
    }

    public void setWorkdayBedTime(ClockTimeBean clockTimeBean) {
        this.workdayBedTime = clockTimeBean;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.mode);
        parcel.writeValue(this.enable);
        parcel.writeValue(this.unlockBedTimeLimitEnd);
        parcel.writeParcelable(this.dailyBedTime, i10);
        parcel.writeParcelable(this.workdayBedTime, i10);
        parcel.writeParcelable(this.weekendBedTime, i10);
        parcel.writeTypedList(this.customBedTime);
    }
}
