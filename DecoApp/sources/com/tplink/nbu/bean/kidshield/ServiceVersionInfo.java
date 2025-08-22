package com.tplink.nbu.bean.kidshield;

import android.os.Parcel;
import android.os.Parcelable;

public class ServiceVersionInfo implements Parcelable {
    public static final Parcelable.Creator<ServiceVersionInfo> CREATOR = new Parcelable.Creator<ServiceVersionInfo>() {
        public ServiceVersionInfo createFromParcel(Parcel parcel) {
            return new ServiceVersionInfo(parcel);
        }

        public ServiceVersionInfo[] newArray(int i10) {
            return new ServiceVersionInfo[i10];
        }
    };
    private boolean enableIosMDM;
    private boolean isBetaVersion;

    public ServiceVersionInfo() {
    }

    protected ServiceVersionInfo(Parcel parcel) {
        Class<Boolean> cls = Boolean.class;
        this.isBetaVersion = ((Boolean) parcel.readValue(cls.getClassLoader())).booleanValue();
        this.enableIosMDM = ((Boolean) parcel.readValue(cls.getClassLoader())).booleanValue();
    }

    public int describeContents() {
        return 0;
    }

    public boolean isBetaVersion() {
        return this.isBetaVersion;
    }

    public boolean isEnableIosMDM() {
        return this.enableIosMDM;
    }

    public void readFromParcel(Parcel parcel) {
        Class<Boolean> cls = Boolean.class;
        this.isBetaVersion = ((Boolean) parcel.readValue(cls.getClassLoader())).booleanValue();
        this.enableIosMDM = ((Boolean) parcel.readValue(cls.getClassLoader())).booleanValue();
    }

    public void setBetaVersion(boolean z10) {
        this.isBetaVersion = z10;
    }

    public void setEnableIosMDM(boolean z10) {
        this.enableIosMDM = z10;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(Boolean.valueOf(this.isBetaVersion));
        parcel.writeValue(Boolean.valueOf(this.enableIosMDM));
    }
}
