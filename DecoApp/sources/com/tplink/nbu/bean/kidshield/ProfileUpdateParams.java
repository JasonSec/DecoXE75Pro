package com.tplink.nbu.bean.kidshield;

import android.os.Parcel;
import android.os.Parcelable;

public class ProfileUpdateParams extends ProfileDetailBean {
    public static final Parcelable.Creator<ProfileUpdateParams> CREATOR = new Parcelable.Creator<ProfileUpdateParams>() {
        public ProfileUpdateParams createFromParcel(Parcel parcel) {
            return new ProfileUpdateParams(parcel);
        }

        public ProfileUpdateParams[] newArray(int i10) {
            return new ProfileUpdateParams[i10];
        }
    };
    private String profileId;
    private String terminalId;

    public ProfileUpdateParams() {
    }

    protected ProfileUpdateParams(Parcel parcel) {
        super(parcel);
        this.profileId = parcel.readString();
        this.terminalId = parcel.readString();
    }

    public int describeContents() {
        return 0;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public void readFromParcel(Parcel parcel) {
        super.readFromParcel(parcel);
        this.profileId = parcel.readString();
        this.terminalId = parcel.readString();
    }

    public void setProfileId(String str) {
        this.profileId = str;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(this.profileId);
        parcel.writeString(this.terminalId);
    }
}
