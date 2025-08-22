package com.tplink.apps.design.view.flow.template.navigation.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

public class PageNavigationData implements DataWrapper {
    public static final Parcelable.Creator<PageNavigationData> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final int f29653a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f29654b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final DataWrapper f29655c;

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
        this.f29654b = true;
        this.f29653a = i10;
        this.f29655c = null;
    }

    public PageNavigationData(int i10, Object obj) {
        this.f29654b = true;
        this.f29653a = i10;
        this.f29655c = DataWrapper.wrap(obj);
    }

    public PageNavigationData(int i10, boolean z10) {
        this.f29653a = i10;
        this.f29654b = z10;
        this.f29655c = null;
    }

    public PageNavigationData(int i10, boolean z10, Object obj) {
        this.f29653a = i10;
        this.f29654b = z10;
        this.f29655c = DataWrapper.wrap(obj);
    }

    protected PageNavigationData(Parcel parcel) {
        boolean z10 = true;
        this.f29654b = true;
        this.f29653a = parcel.readInt();
        this.f29654b = parcel.readInt() == 0 ? false : z10;
        this.f29655c = (DataWrapper) parcel.readParcelable(getClass().getClassLoader());
    }

    public PageNavigationData(Object obj) {
        this.f29654b = true;
        this.f29653a = 0;
        this.f29655c = DataWrapper.wrap(obj);
    }

    @Nullable
    public Object b() {
        return DataWrapper.D0(this.f29655c);
    }

    @Nullable
    public DataWrapper c() {
        return this.f29655c;
    }

    public int d() {
        return this.f29653a;
    }

    public int describeContents() {
        return 0;
    }

    public boolean f() {
        return this.f29654b;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f29653a);
        parcel.writeInt(this.f29654b ? 1 : 0);
        parcel.writeParcelable(this.f29655c, i10);
    }
}
