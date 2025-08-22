package com.tplink.nbu.bean.kidshield;

import android.os.Parcel;
import android.os.Parcelable;

public class ProfileSystemPermissionBean implements Parcelable {
    public static final Parcelable.Creator<ProfileSystemPermissionBean> CREATOR = new Parcelable.Creator<ProfileSystemPermissionBean>() {
        public ProfileSystemPermissionBean createFromParcel(Parcel parcel) {
            return new ProfileSystemPermissionBean(parcel);
        }

        public ProfileSystemPermissionBean[] newArray(int i10) {
            return new ProfileSystemPermissionBean[i10];
        }
    };
    private boolean adTracking;
    private Boolean airDrop;
    private boolean appInstallment;
    private boolean appRemoval;
    private Boolean bluetooth;
    private Boolean deviceSetting;
    private Boolean factoryReset;
    private Boolean inAppPurchases;
    private Boolean passcodeChange;
    private Boolean siri;
    private boolean timeChanges;

    public ProfileSystemPermissionBean() {
    }

    protected ProfileSystemPermissionBean(Parcel parcel) {
        boolean z10 = true;
        this.appInstallment = parcel.readByte() != 0;
        this.appRemoval = parcel.readByte() != 0;
        this.timeChanges = parcel.readByte() != 0;
        this.adTracking = parcel.readByte() == 0 ? false : z10;
        Class<Boolean> cls = Boolean.class;
        this.factoryReset = (Boolean) parcel.readValue(cls.getClassLoader());
        this.passcodeChange = (Boolean) parcel.readValue(cls.getClassLoader());
        this.siri = (Boolean) parcel.readValue(cls.getClassLoader());
        this.airDrop = (Boolean) parcel.readValue(cls.getClassLoader());
        this.inAppPurchases = (Boolean) parcel.readValue(cls.getClassLoader());
        this.deviceSetting = (Boolean) parcel.readValue(cls.getClassLoader());
        this.bluetooth = (Boolean) parcel.readValue(cls.getClassLoader());
    }

    public int describeContents() {
        return 0;
    }

    public Boolean getAirDrop() {
        return this.airDrop;
    }

    public Boolean getBluetooth() {
        return this.bluetooth;
    }

    public Boolean getDeviceSetting() {
        return this.deviceSetting;
    }

    public Boolean getFactoryReset() {
        return this.factoryReset;
    }

    public Boolean getInAppPurchases() {
        return this.inAppPurchases;
    }

    public Boolean getPasscodeChange() {
        return this.passcodeChange;
    }

    public Boolean getSiri() {
        return this.siri;
    }

    public boolean isAdTracking() {
        return this.adTracking;
    }

    public boolean isAppInstallment() {
        return this.appInstallment;
    }

    public boolean isAppRemoval() {
        return this.appRemoval;
    }

    public boolean isTimeChanges() {
        return this.timeChanges;
    }

    public void readFromParcel(Parcel parcel) {
        boolean z10 = true;
        this.appInstallment = parcel.readByte() != 0;
        this.appRemoval = parcel.readByte() != 0;
        this.timeChanges = parcel.readByte() != 0;
        if (parcel.readByte() == 0) {
            z10 = false;
        }
        this.adTracking = z10;
        Class<Boolean> cls = Boolean.class;
        this.factoryReset = (Boolean) parcel.readValue(cls.getClassLoader());
        this.passcodeChange = (Boolean) parcel.readValue(cls.getClassLoader());
        this.siri = (Boolean) parcel.readValue(cls.getClassLoader());
        this.airDrop = (Boolean) parcel.readValue(cls.getClassLoader());
        this.inAppPurchases = (Boolean) parcel.readValue(cls.getClassLoader());
        this.deviceSetting = (Boolean) parcel.readValue(cls.getClassLoader());
        this.bluetooth = (Boolean) parcel.readValue(cls.getClassLoader());
    }

    public void setAdTracking(boolean z10) {
        this.adTracking = z10;
    }

    public void setAirDrop(Boolean bool) {
        this.airDrop = bool;
    }

    public void setAppInstallment(boolean z10) {
        this.appInstallment = z10;
    }

    public void setAppRemoval(boolean z10) {
        this.appRemoval = z10;
    }

    public void setBluetooth(Boolean bool) {
        this.bluetooth = bool;
    }

    public void setDeviceSetting(Boolean bool) {
        this.deviceSetting = bool;
    }

    public void setFactoryReset(Boolean bool) {
        this.factoryReset = bool;
    }

    public void setInAppPurchases(Boolean bool) {
        this.inAppPurchases = bool;
    }

    public void setPasscodeChange(Boolean bool) {
        this.passcodeChange = bool;
    }

    public void setSiri(Boolean bool) {
        this.siri = bool;
    }

    public void setTimeChanges(boolean z10) {
        this.timeChanges = z10;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeByte(this.appInstallment ? (byte) 1 : 0);
        parcel.writeByte(this.appRemoval ? (byte) 1 : 0);
        parcel.writeByte(this.timeChanges ? (byte) 1 : 0);
        parcel.writeByte(this.adTracking ? (byte) 1 : 0);
        parcel.writeValue(this.factoryReset);
        parcel.writeValue(this.passcodeChange);
        parcel.writeValue(this.siri);
        parcel.writeValue(this.airDrop);
        parcel.writeValue(this.inAppPurchases);
        parcel.writeValue(this.deviceSetting);
        parcel.writeValue(this.bluetooth);
    }
}
