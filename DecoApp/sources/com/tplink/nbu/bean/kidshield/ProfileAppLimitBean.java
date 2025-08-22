package com.tplink.nbu.bean.kidshield;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public class ProfileAppLimitBean implements Parcelable {
    public static final Parcelable.Creator<ProfileAppLimitBean> CREATOR = new Parcelable.Creator<ProfileAppLimitBean>() {
        public ProfileAppLimitBean createFromParcel(Parcel parcel) {
            return new ProfileAppLimitBean(parcel);
        }

        public ProfileAppLimitBean[] newArray(int i10) {
            return new ProfileAppLimitBean[i10];
        }
    };
    private List<ProfileAppLimitRule> appLimitRule;
    private boolean enable;

    public ProfileAppLimitBean() {
    }

    protected ProfileAppLimitBean(Parcel parcel) {
        this.enable = parcel.readByte() != 0;
        this.appLimitRule = parcel.createTypedArrayList(ProfileAppLimitRule.CREATOR);
    }

    public ProfileAppLimitBean(boolean z10, List<ProfileAppLimitRule> list) {
        this.enable = z10;
        this.appLimitRule = list;
    }

    public int describeContents() {
        return 0;
    }

    public List<ProfileAppLimitRule> getAppLimitRule() {
        return this.appLimitRule;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void readFromParcel(Parcel parcel) {
        this.enable = parcel.readByte() != 0;
        this.appLimitRule = parcel.createTypedArrayList(ProfileAppLimitRule.CREATOR);
    }

    public void setAppLimitRule(List<ProfileAppLimitRule> list) {
        this.appLimitRule = list;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByte(this.enable ? (byte) 1 : 0);
        parcel.writeTypedList(this.appLimitRule);
    }
}
