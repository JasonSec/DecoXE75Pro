package com.tplink.tpm5.component.onboarding.template.navigation.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

public class PageNavigationData implements DataWrapper {
    public static final Parcelable.Creator<PageNavigationData> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final int f75309a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f75310b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final DataWrapper f75311c;

    class a implements Parcelable.Creator<PageNavigationData> {
        a() {
        }

        /* renamed from: a */
        public PageNavigationData createFromParcel(Parcel parcel) {
            return new PageNavigationData(parcel);
        }

        /* renamed from: b */
        public PageNavigationData[] newArray(int i10) {
            return new PageNavigationData[i10];
        }
    }

    public PageNavigationData(int i10) {
        this.f75310b = true;
        this.f75309a = i10;
        this.f75311c = null;
    }

    public PageNavigationData(int i10, Object obj) {
        this.f75310b = true;
        this.f75309a = i10;
        this.f75311c = DataWrapper.wrap(obj);
    }

    public PageNavigationData(int i10, boolean z10) {
        this.f75309a = i10;
        this.f75310b = z10;
        this.f75311c = null;
    }

    public PageNavigationData(int i10, boolean z10, Object obj) {
        this.f75309a = i10;
        this.f75310b = z10;
        this.f75311c = DataWrapper.wrap(obj);
    }

    protected PageNavigationData(Parcel parcel) {
        boolean z10 = true;
        this.f75310b = true;
        this.f75309a = parcel.readInt();
        this.f75310b = parcel.readInt() == 0 ? false : z10;
        this.f75311c = (DataWrapper) parcel.readParcelable(getClass().getClassLoader());
    }

    public PageNavigationData(Object obj) {
        this.f75310b = true;
        this.f75309a = 0;
        this.f75311c = DataWrapper.wrap(obj);
    }

    @Nullable
    public Object b() {
        return DataWrapper.R(this.f75311c);
    }

    @Nullable
    public DataWrapper c() {
        return this.f75311c;
    }

    public int d() {
        return this.f75309a;
    }

    public int describeContents() {
        return 0;
    }

    public boolean f() {
        return this.f75310b;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f75309a);
        parcel.writeInt(this.f75310b ? 1 : 0);
        parcel.writeParcelable(this.f75311c, i10);
    }
}
