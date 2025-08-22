package com.tplink.nbu.bean.kidshield;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public class ProfileAppAccessBean implements Parcelable {
    public static final Parcelable.Creator<ProfileAppAccessBean> CREATOR = new Parcelable.Creator<ProfileAppAccessBean>() {
        public ProfileAppAccessBean createFromParcel(Parcel parcel) {
            return new ProfileAppAccessBean(parcel);
        }

        public ProfileAppAccessBean[] newArray(int i10) {
            return new ProfileAppAccessBean[i10];
        }
    };
    private List<String> appId;
    private List<String> categoryList;

    public ProfileAppAccessBean() {
    }

    protected ProfileAppAccessBean(Parcel parcel) {
        this.appId = parcel.createStringArrayList();
        this.categoryList = parcel.createStringArrayList();
    }

    public ProfileAppAccessBean(List<String> list, List<String> list2) {
        this.appId = list;
        this.categoryList = list2;
    }

    public int describeContents() {
        return 0;
    }

    public List<String> getAppId() {
        return this.appId;
    }

    public List<String> getCategoryList() {
        return this.categoryList;
    }

    public void readFromParcel(Parcel parcel) {
        this.appId = parcel.createStringArrayList();
        this.categoryList = parcel.createStringArrayList();
    }

    public void setAppId(List<String> list) {
        this.appId = list;
    }

    public void setCategoryList(List<String> list) {
        this.categoryList = list;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.appId);
        parcel.writeStringList(this.categoryList);
    }
}
