package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.core.util.r;
import com.google.android.material.datepicker.CalendarConstraints;
import java.util.ArrayList;
import java.util.List;

public final class CompositeDateValidator implements CalendarConstraints.DateValidator {
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new c();

    /* renamed from: c  reason: collision with root package name */
    private static final int f23618c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f23619d = 2;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final d f23620e = new a();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static final d f23621f = new b();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final d f23622a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final List<CalendarConstraints.DateValidator> f23623b;

    class a implements d {
        a() {
        }

        public boolean a(@NonNull List<CalendarConstraints.DateValidator> list, long j10) {
            for (CalendarConstraints.DateValidator next : list) {
                if (next != null && next.N(j10)) {
                    return true;
                }
            }
            return false;
        }

        public int getId() {
            return 1;
        }
    }

    class b implements d {
        b() {
        }

        public boolean a(@NonNull List<CalendarConstraints.DateValidator> list, long j10) {
            for (CalendarConstraints.DateValidator next : list) {
                if (next != null && !next.N(j10)) {
                    return false;
                }
            }
            return true;
        }

        public int getId() {
            return 2;
        }
    }

    class c implements Parcelable.Creator<CompositeDateValidator> {
        c() {
        }

        @NonNull
        /* renamed from: a */
        public CompositeDateValidator createFromParcel(@NonNull Parcel parcel) {
            ArrayList readArrayList = parcel.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
            int readInt = parcel.readInt();
            return new CompositeDateValidator((List) r.l(readArrayList), (readInt != 2 && readInt == 1) ? CompositeDateValidator.f23620e : CompositeDateValidator.f23621f, (a) null);
        }

        @NonNull
        /* renamed from: b */
        public CompositeDateValidator[] newArray(int i10) {
            return new CompositeDateValidator[i10];
        }
    }

    private interface d {
        boolean a(@NonNull List<CalendarConstraints.DateValidator> list, long j10);

        int getId();
    }

    private CompositeDateValidator(@NonNull List<CalendarConstraints.DateValidator> list, d dVar) {
        this.f23623b = list;
        this.f23622a = dVar;
    }

    /* synthetic */ CompositeDateValidator(List list, d dVar, a aVar) {
        this(list, dVar);
    }

    @NonNull
    public static CalendarConstraints.DateValidator d(@NonNull List<CalendarConstraints.DateValidator> list) {
        return new CompositeDateValidator(list, f23621f);
    }

    @NonNull
    public static CalendarConstraints.DateValidator f(@NonNull List<CalendarConstraints.DateValidator> list) {
        return new CompositeDateValidator(list, f23620e);
    }

    public boolean N(long j10) {
        return this.f23622a.a(this.f23623b, j10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.f23623b.equals(compositeDateValidator.f23623b) && this.f23622a.getId() == compositeDateValidator.f23622a.getId();
    }

    public int hashCode() {
        return this.f23623b.hashCode();
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeList(this.f23623b);
        parcel.writeInt(this.f23622a.getId());
    }
}
