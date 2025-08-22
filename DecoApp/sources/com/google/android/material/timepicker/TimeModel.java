package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import java.util.Arrays;
import v2.a;

class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new a();

    /* renamed from: h  reason: collision with root package name */
    public static final String f25382h = "%02d";

    /* renamed from: i  reason: collision with root package name */
    public static final String f25383i = "%d";

    /* renamed from: a  reason: collision with root package name */
    private final d f25384a;

    /* renamed from: b  reason: collision with root package name */
    private final d f25385b;

    /* renamed from: c  reason: collision with root package name */
    final int f25386c;

    /* renamed from: d  reason: collision with root package name */
    int f25387d;

    /* renamed from: e  reason: collision with root package name */
    int f25388e;

    /* renamed from: f  reason: collision with root package name */
    int f25389f;

    /* renamed from: g  reason: collision with root package name */
    int f25390g;

    class a implements Parcelable.Creator<TimeModel> {
        a() {
        }

        /* renamed from: a */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        /* renamed from: b */
        public TimeModel[] newArray(int i10) {
            return new TimeModel[i10];
        }
    }

    public TimeModel() {
        this(0);
    }

    public TimeModel(int i10) {
        this(0, 0, 10, i10);
    }

    public TimeModel(int i10, int i11, int i12, int i13) {
        this.f25387d = i10;
        this.f25388e = i11;
        this.f25389f = i12;
        this.f25386c = i13;
        this.f25390g = m(i10);
        this.f25384a = new d(59);
        this.f25385b = new d(i13 == 1 ? 23 : 12);
    }

    protected TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    @Nullable
    public static String b(Resources resources, CharSequence charSequence) {
        return c(resources, charSequence, f25382h);
    }

    @Nullable
    public static String c(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, new Object[]{Integer.valueOf(Integer.parseInt(String.valueOf(charSequence)))});
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int m(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    @StringRes
    public int d() {
        return this.f25386c == 1 ? a.m.material_hour_24h_suffix : a.m.material_hour_suffix;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f25387d == timeModel.f25387d && this.f25388e == timeModel.f25388e && this.f25386c == timeModel.f25386c && this.f25389f == timeModel.f25389f;
    }

    public int f() {
        if (this.f25386c == 1) {
            return this.f25387d % 24;
        }
        int i10 = this.f25387d;
        if (i10 % 12 == 0) {
            return 12;
        }
        return this.f25390g == 1 ? i10 - 12 : i10;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f25386c), Integer.valueOf(this.f25387d), Integer.valueOf(this.f25388e), Integer.valueOf(this.f25389f)});
    }

    public d i() {
        return this.f25385b;
    }

    public d k() {
        return this.f25384a;
    }

    public void n(int i10) {
        if (this.f25386c == 1) {
            this.f25387d = i10;
            return;
        }
        int i11 = 12;
        int i12 = i10 % 12;
        if (this.f25390g != 1) {
            i11 = 0;
        }
        this.f25387d = i12 + i11;
    }

    public void o(int i10) {
        this.f25390g = m(i10);
        this.f25387d = i10;
    }

    public void p(@IntRange(from = 0, to = 59) int i10) {
        this.f25388e = i10 % 60;
    }

    public void s(int i10) {
        int i11;
        if (i10 != this.f25390g) {
            this.f25390g = i10;
            int i12 = this.f25387d;
            if (i12 < 12 && i10 == 1) {
                i11 = i12 + 12;
            } else if (i12 >= 12 && i10 == 0) {
                i11 = i12 - 12;
            } else {
                return;
            }
            this.f25387d = i11;
        }
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f25387d);
        parcel.writeInt(this.f25388e);
        parcel.writeInt(this.f25389f);
        parcel.writeInt(this.f25386c);
    }
}
