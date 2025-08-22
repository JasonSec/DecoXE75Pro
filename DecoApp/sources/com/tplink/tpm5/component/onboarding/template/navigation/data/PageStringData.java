package com.tplink.tpm5.component.onboarding.template.navigation.data;

import android.os.Parcel;
import android.os.Parcelable;

public class PageStringData implements DataWrapper {
    public static final Parcelable.Creator<PageStringData> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f75312a;

    class a implements Parcelable.Creator<PageStringData> {
        a() {
        }

        /* renamed from: a */
        public PageStringData createFromParcel(Parcel parcel) {
            return new PageStringData(parcel);
        }

        /* renamed from: b */
        public PageStringData[] newArray(int i10) {
            return new PageStringData[i10];
        }
    }

    protected PageStringData(Parcel parcel) {
        this.f75312a = parcel.readString();
    }

    public PageStringData(String str) {
        this.f75312a = str;
    }

    public String b() {
        return this.f75312a;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f75312a);
    }
}
