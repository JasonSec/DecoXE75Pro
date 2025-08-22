package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new a();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Calendar f23682a;

    /* renamed from: b  reason: collision with root package name */
    final int f23683b;

    /* renamed from: c  reason: collision with root package name */
    final int f23684c;

    /* renamed from: d  reason: collision with root package name */
    final int f23685d;

    /* renamed from: e  reason: collision with root package name */
    final int f23686e;

    /* renamed from: f  reason: collision with root package name */
    final long f23687f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f23688g;

    class a implements Parcelable.Creator<Month> {
        a() {
        }

        @NonNull
        /* renamed from: a */
        public Month createFromParcel(@NonNull Parcel parcel) {
            return Month.k(parcel.readInt(), parcel.readInt());
        }

        @NonNull
        /* renamed from: b */
        public Month[] newArray(int i10) {
            return new Month[i10];
        }
    }

    private Month(@NonNull Calendar calendar) {
        calendar.set(5, 1);
        Calendar f10 = c0.f(calendar);
        this.f23682a = f10;
        this.f23683b = f10.get(2);
        this.f23684c = f10.get(1);
        this.f23685d = f10.getMaximum(7);
        this.f23686e = f10.getActualMaximum(5);
        this.f23687f = f10.getTimeInMillis();
    }

    @NonNull
    static Month k(int i10, int i11) {
        Calendar v10 = c0.v();
        v10.set(1, i10);
        v10.set(2, i11);
        return new Month(v10);
    }

    @NonNull
    static Month m(long j10) {
        Calendar v10 = c0.v();
        v10.setTimeInMillis(j10);
        return new Month(v10);
    }

    @NonNull
    static Month p() {
        return new Month(c0.t());
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Month E(int i10) {
        Calendar f10 = c0.f(this.f23682a);
        f10.add(2, i10);
        return new Month(f10);
    }

    /* access modifiers changed from: package-private */
    public int G(@NonNull Month month) {
        if (this.f23682a instanceof GregorianCalendar) {
            return ((month.f23684c - this.f23684c) * 12) + (month.f23683b - this.f23683b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    /* renamed from: c */
    public int compareTo(@NonNull Month month) {
        return this.f23682a.compareTo(month.f23682a);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f23683b == month.f23683b && this.f23684c == month.f23684c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f23683b), Integer.valueOf(this.f23684c)});
    }

    /* access modifiers changed from: package-private */
    public int s(int i10) {
        int i11 = this.f23682a.get(7);
        if (i10 <= 0) {
            i10 = this.f23682a.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.f23685d : i12;
    }

    /* access modifiers changed from: package-private */
    public long t(int i10) {
        Calendar f10 = c0.f(this.f23682a);
        f10.set(5, i10);
        return f10.getTimeInMillis();
    }

    /* access modifiers changed from: package-private */
    public int u(long j10) {
        Calendar f10 = c0.f(this.f23682a);
        f10.setTimeInMillis(j10);
        return f10.get(5);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String v() {
        if (this.f23688g == null) {
            this.f23688g = f.l(this.f23682a.getTimeInMillis());
        }
        return this.f23688g;
    }

    /* access modifiers changed from: package-private */
    public long w() {
        return this.f23682a.getTimeInMillis();
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeInt(this.f23684c);
        parcel.writeInt(this.f23683b);
    }
}
