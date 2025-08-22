package com.tplink.nbu.bean.kidshield;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public class ProfileBean implements Parcelable {
    public static final Parcelable.Creator<ProfileBean> CREATOR = new Parcelable.Creator<ProfileBean>() {
        public ProfileBean createFromParcel(Parcel parcel) {
            return new ProfileBean(parcel);
        }

        public ProfileBean[] newArray(int i10) {
            return new ProfileBean[i10];
        }
    };
    private ProfileInfoBean profileInfo;
    private List<TerminalInfoBean> terminalInfo;

    public ProfileBean() {
    }

    protected ProfileBean(Parcel parcel) {
        this.terminalInfo = parcel.createTypedArrayList(TerminalInfoBean.CREATOR);
        this.profileInfo = (ProfileInfoBean) parcel.readParcelable(ProfileInfoBean.class.getClassLoader());
    }

    public int describeContents() {
        return 0;
    }

    public ProfileInfoBean getProfileInfo() {
        return this.profileInfo;
    }

    public List<TerminalInfoBean> getTerminalInfo() {
        return this.terminalInfo;
    }

    public void readFromParcel(Parcel parcel) {
        this.terminalInfo = parcel.createTypedArrayList(TerminalInfoBean.CREATOR);
        this.profileInfo = (ProfileInfoBean) parcel.readParcelable(ProfileInfoBean.class.getClassLoader());
    }

    public void setProfileInfo(ProfileInfoBean profileInfoBean) {
        this.profileInfo = profileInfoBean;
    }

    public void setTerminalInfo(List<TerminalInfoBean> list) {
        this.terminalInfo = list;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeTypedList(this.terminalInfo);
        parcel.writeParcelable(this.profileInfo, i10);
    }
}
