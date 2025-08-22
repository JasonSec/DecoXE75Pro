package com.tplink.nbu.bean.kidshield;

import android.os.Parcel;
import android.os.Parcelable;

public class ProfileInfoBean implements Parcelable {
    public static final Parcelable.Creator<ProfileInfoBean> CREATOR = new Parcelable.Creator<ProfileInfoBean>() {
        public ProfileInfoBean createFromParcel(Parcel parcel) {
            return new ProfileInfoBean(parcel);
        }

        public ProfileInfoBean[] newArray(int i10) {
            return new ProfileInfoBean[i10];
        }
    };
    private String ageGroup;
    private String avatarId;
    private String name;
    private String profileId;

    public ProfileInfoBean() {
    }

    protected ProfileInfoBean(Parcel parcel) {
        this.profileId = parcel.readString();
        this.name = parcel.readString();
        this.avatarId = parcel.readString();
        this.ageGroup = parcel.readString();
    }

    public ProfileInfoBean(String str, String str2, String str3) {
        this.name = str;
        this.avatarId = str2;
        this.ageGroup = str3;
    }

    public int describeContents() {
        return 0;
    }

    public String getAgeGroup() {
        return this.ageGroup;
    }

    public String getAvatarId() {
        return this.avatarId;
    }

    public String getName() {
        return this.name;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public void readFromParcel(Parcel parcel) {
        this.profileId = parcel.readString();
        this.name = parcel.readString();
        this.avatarId = parcel.readString();
        this.ageGroup = parcel.readString();
    }

    public void setAgeGroup(String str) {
        this.ageGroup = str;
    }

    public void setAvatarId(String str) {
        this.avatarId = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setProfileId(String str) {
        this.profileId = str;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.profileId);
        parcel.writeString(this.name);
        parcel.writeString(this.avatarId);
        parcel.writeString(this.ageGroup);
    }
}
