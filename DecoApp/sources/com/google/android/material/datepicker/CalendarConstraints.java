package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.m;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.Objects;

public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final Month f23603a;
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Month f23604b;
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final DateValidator f23605c;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public Month f23606d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final int f23607e;

    /* renamed from: f  reason: collision with root package name */
    private final int f23608f;

    /* renamed from: g  reason: collision with root package name */
    private final int f23609g;

    public interface DateValidator extends Parcelable {
        boolean N(long j10);
    }

    class a implements Parcelable.Creator<CalendarConstraints> {
        a() {
        }

        @NonNull
        /* renamed from: a */
        public CalendarConstraints createFromParcel(@NonNull Parcel parcel) {
            Class<Month> cls = Month.class;
            return new CalendarConstraints((Month) parcel.readParcelable(cls.getClassLoader()), (Month) parcel.readParcelable(cls.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(cls.getClassLoader()), parcel.readInt(), (a) null);
        }

        @NonNull
        /* renamed from: b */
        public CalendarConstraints[] newArray(int i10) {
            return new CalendarConstraints[i10];
        }
    }

    public static final class b {

        /* renamed from: f  reason: collision with root package name */
        static final long f23610f = c0.a(Month.k(com.tplink.base.util.wireless.ssdp.a.f45792b, 0).f23687f);

        /* renamed from: g  reason: collision with root package name */
        static final long f23611g = c0.a(Month.k(2100, 11).f23687f);

        /* renamed from: h  reason: collision with root package name */
        private static final String f23612h = "DEEP_COPY_VALIDATOR_KEY";

        /* renamed from: a  reason: collision with root package name */
        private long f23613a = f23610f;

        /* renamed from: b  reason: collision with root package name */
        private long f23614b = f23611g;

        /* renamed from: c  reason: collision with root package name */
        private Long f23615c;

        /* renamed from: d  reason: collision with root package name */
        private int f23616d;

        /* renamed from: e  reason: collision with root package name */
        private DateValidator f23617e = DateValidatorPointForward.b(Long.MIN_VALUE);

        public b() {
        }

        b(@NonNull CalendarConstraints calendarConstraints) {
            this.f23613a = calendarConstraints.f23603a.f23687f;
            this.f23614b = calendarConstraints.f23604b.f23687f;
            this.f23615c = Long.valueOf(calendarConstraints.f23606d.f23687f);
            this.f23616d = calendarConstraints.f23607e;
            this.f23617e = calendarConstraints.f23605c;
        }

        @NonNull
        public CalendarConstraints a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(f23612h, this.f23617e);
            Month m10 = Month.m(this.f23613a);
            Month m11 = Month.m(this.f23614b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable(f23612h);
            Long l10 = this.f23615c;
            return new CalendarConstraints(m10, m11, dateValidator, l10 == null ? null : Month.m(l10.longValue()), this.f23616d, (a) null);
        }

        @NonNull
        @CanIgnoreReturnValue
        public b b(long j10) {
            this.f23614b = j10;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b c(int i10) {
            this.f23616d = i10;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b d(long j10) {
            this.f23615c = Long.valueOf(j10);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b e(long j10) {
            this.f23613a = j10;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public b f(@NonNull DateValidator dateValidator) {
            Objects.requireNonNull(dateValidator, "validator cannot be null");
            this.f23617e = dateValidator;
            return this;
        }
    }

    private CalendarConstraints(@NonNull Month month, @NonNull Month month2, @NonNull DateValidator dateValidator, @Nullable Month month3, int i10) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f23603a = month;
        this.f23604b = month2;
        this.f23606d = month3;
        this.f23607e = i10;
        this.f23605c = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        } else if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        } else if (i10 < 0 || i10 > c0.v().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        } else {
            this.f23609g = month.G(month2) + 1;
            this.f23608f = (month2.f23684c - month.f23684c) + 1;
        }
    }

    /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i10, a aVar) {
        this(month, month2, dateValidator, month3, i10);
    }

    /* access modifiers changed from: package-private */
    public int E() {
        return this.f23608f;
    }

    /* access modifiers changed from: package-private */
    public boolean G(long j10) {
        if (this.f23603a.t(1) <= j10) {
            Month month = this.f23604b;
            if (j10 <= month.t(month.f23686e)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void H(@Nullable Month month) {
        this.f23606d = month;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f23603a.equals(calendarConstraints.f23603a) && this.f23604b.equals(calendarConstraints.f23604b) && m.a(this.f23606d, calendarConstraints.f23606d) && this.f23607e == calendarConstraints.f23607e && this.f23605c.equals(calendarConstraints.f23605c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23603a, this.f23604b, this.f23606d, Integer.valueOf(this.f23607e), this.f23605c});
    }

    /* access modifiers changed from: package-private */
    public Month k(Month month) {
        return month.compareTo(this.f23603a) < 0 ? this.f23603a : month.compareTo(this.f23604b) > 0 ? this.f23604b : month;
    }

    public DateValidator m() {
        return this.f23605c;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Month n() {
        return this.f23604b;
    }

    public long o() {
        return this.f23604b.f23687f;
    }

    /* access modifiers changed from: package-private */
    public int p() {
        return this.f23607e;
    }

    /* access modifiers changed from: package-private */
    public int s() {
        return this.f23609g;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Month t() {
        return this.f23606d;
    }

    @Nullable
    public Long u() {
        Month month = this.f23606d;
        if (month == null) {
            return null;
        }
        return Long.valueOf(month.f23687f);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Month v() {
        return this.f23603a;
    }

    public long w() {
        return this.f23603a.f23687f;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f23603a, 0);
        parcel.writeParcelable(this.f23604b, 0);
        parcel.writeParcelable(this.f23606d, 0);
        parcel.writeParcelable(this.f23605c, 0);
        parcel.writeInt(this.f23607e);
    }
}
