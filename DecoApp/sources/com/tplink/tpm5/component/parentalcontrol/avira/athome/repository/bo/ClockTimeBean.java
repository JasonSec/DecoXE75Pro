package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public class ClockTimeBean implements Parcelable {
    public static final Parcelable.Creator<ClockTimeBean> CREATOR = new Parcelable.Creator<ClockTimeBean>() {
        public ClockTimeBean createFromParcel(Parcel parcel) {
            return new ClockTimeBean(parcel);
        }

        public ClockTimeBean[] newArray(int i10) {
            return new ClockTimeBean[i10];
        }
    };
    @SerializedName("time_begin")
    private Integer begin;
    private Boolean enable;
    @SerializedName("time_end")
    private Integer end;

    public ClockTimeBean() {
    }

    public ClockTimeBean(int i10, int i11) {
        this.begin = Integer.valueOf(i10);
        this.end = Integer.valueOf(i11);
    }

    protected ClockTimeBean(Parcel parcel) {
        this.enable = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        Class<Integer> cls = Integer.class;
        this.begin = (Integer) parcel.readValue(cls.getClassLoader());
        this.end = (Integer) parcel.readValue(cls.getClassLoader());
    }

    public ClockTimeBean(boolean z10, int i10, int i11) {
        this.enable = Boolean.valueOf(z10);
        this.begin = Integer.valueOf(i10);
        this.end = Integer.valueOf(i11);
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
        return Objects.equals(this.enable, clockTimeBean.enable) && Objects.equals(this.begin, clockTimeBean.begin) && Objects.equals(this.end, clockTimeBean.end);
    }

    public Integer getBegin() {
        return this.begin;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Integer getEnd() {
        return this.end;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.enable, this.begin, this.end});
    }

    public void setBegin(Integer num) {
        this.begin = num;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setEnd(Integer num) {
        this.end = num;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(this.enable);
        parcel.writeValue(this.begin);
        parcel.writeValue(this.end);
    }
}
