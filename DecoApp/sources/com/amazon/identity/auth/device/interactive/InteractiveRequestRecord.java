package com.amazon.identity.auth.device.interactive;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class InteractiveRequestRecord implements Parcelable {
    public static final Parcelable.Creator<InteractiveRequestRecord> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f17890a;

    /* renamed from: b  reason: collision with root package name */
    private final Bundle f17891b;

    /* renamed from: c  reason: collision with root package name */
    private Bundle f17892c;

    static class a implements Parcelable.Creator<InteractiveRequestRecord> {
        a() {
        }

        /* renamed from: a */
        public InteractiveRequestRecord createFromParcel(Parcel parcel) {
            return new InteractiveRequestRecord(parcel, (a) null);
        }

        /* renamed from: b */
        public InteractiveRequestRecord[] newArray(int i10) {
            return new InteractiveRequestRecord[i10];
        }
    }

    @SuppressLint({"ParcelClassLoader"})
    private InteractiveRequestRecord(Parcel parcel) {
        this.f17890a = parcel.readString();
        this.f17891b = parcel.readBundle();
        this.f17892c = parcel.readBundle();
    }

    /* synthetic */ InteractiveRequestRecord(Parcel parcel, a aVar) {
        this(parcel);
    }

    public InteractiveRequestRecord(String str, Bundle bundle) {
        this.f17890a = str;
        this.f17891b = bundle;
    }

    /* access modifiers changed from: package-private */
    public Bundle b() {
        return this.f17892c;
    }

    public Bundle c() {
        return this.f17891b;
    }

    public String d() {
        return this.f17890a;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InteractiveRequestRecord.class != obj.getClass()) {
            return false;
        }
        InteractiveRequestRecord interactiveRequestRecord = (InteractiveRequestRecord) obj;
        Bundle bundle = this.f17892c;
        if (bundle == null) {
            if (interactiveRequestRecord.f17892c != null) {
                return false;
            }
        } else if (!bundle.equals(interactiveRequestRecord.f17892c)) {
            return false;
        }
        Bundle bundle2 = this.f17891b;
        if (bundle2 == null) {
            if (interactiveRequestRecord.f17891b != null) {
                return false;
            }
        } else if (!bundle2.equals(interactiveRequestRecord.f17891b)) {
            return false;
        }
        String str = this.f17890a;
        String str2 = interactiveRequestRecord.f17890a;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void f(Bundle bundle) {
        this.f17892c = bundle;
    }

    public int hashCode() {
        Bundle bundle = this.f17892c;
        int i10 = 0;
        int hashCode = ((bundle == null ? 0 : bundle.hashCode()) + 31) * 31;
        Bundle bundle2 = this.f17891b;
        int hashCode2 = (hashCode + (bundle2 == null ? 0 : bundle2.hashCode())) * 31;
        String str = this.f17890a;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode2 + i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" id=");
        sb2.append(this.f17890a);
        sb2.append(" hasFragment=");
        sb2.append(this.f17892c != null);
        return sb2.toString();
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f17890a);
        parcel.writeBundle(this.f17891b);
        parcel.writeBundle(this.f17892c);
    }
}
