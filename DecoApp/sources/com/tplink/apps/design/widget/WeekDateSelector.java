package com.tplink.apps.design.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.core.util.r;
import b7.b;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateSelector;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.k;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import v2.a;

@SuppressLint({"RestrictedApi"})
public class WeekDateSelector implements DateSelector<n<Long, Long>> {
    public static final Parcelable.Creator<WeekDateSelector> CREATOR = new a();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public Long f29703a;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public Long f29704b;

    /* renamed from: c  reason: collision with root package name */
    private final Calendar f29705c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f29706d;

    class a implements Parcelable.Creator<WeekDateSelector> {
        a() {
        }

        @NonNull
        /* renamed from: a */
        public WeekDateSelector createFromParcel(@NonNull Parcel parcel) {
            WeekDateSelector weekDateSelector = new WeekDateSelector();
            Class<Long> cls = Long.class;
            Long unused = weekDateSelector.f29703a = (Long) parcel.readValue(cls.getClassLoader());
            Long unused2 = weekDateSelector.f29704b = (Long) parcel.readValue(cls.getClassLoader());
            return weekDateSelector;
        }

        @NonNull
        /* renamed from: b */
        public WeekDateSelector[] newArray(int i10) {
            return new WeekDateSelector[i10];
        }
    }

    public WeekDateSelector() {
        this.f29703a = null;
        this.f29704b = null;
        this.f29705c = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        this.f29706d = false;
    }

    public WeekDateSelector(boolean z10) {
        this.f29703a = null;
        this.f29704b = null;
        this.f29705c = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        this.f29706d = z10;
    }

    private Long d(int i10) {
        Calendar calendar;
        int i11;
        Calendar I;
        if (!this.f29706d) {
            calendar = this.f29705c;
            i11 = 6 - i10;
            I = b.I(calendar, i11);
        } else if (this.f29705c.get(7) == 1) {
            I = this.f29705c;
        } else {
            calendar = this.f29705c;
            i11 = (6 - i10) + 1;
            I = b.I(calendar, i11);
        }
        return Long.valueOf(I.getTimeInMillis());
    }

    private Long f(int i10) {
        Calendar calendar;
        int i11;
        Calendar I;
        if (!this.f29706d) {
            calendar = this.f29705c;
            i11 = -i10;
            I = b.I(calendar, i11);
        } else if (this.f29705c.get(7) == 1) {
            I = b.I(this.f29705c, -6);
        } else {
            calendar = this.f29705c;
            i11 = (-i10) + 1;
            I = b.I(calendar, i11);
        }
        return Long.valueOf(I.getTimeInMillis());
    }

    private boolean k(long j10, long j11) {
        return j10 <= j11;
    }

    public int B() {
        return a.m.mtrl_picker_range_header_title;
    }

    @NonNull
    public String F(@NonNull Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f29703a;
        if (l10 == null && this.f29704b == null) {
            return resources.getString(a.m.mtrl_picker_range_header_unselected);
        }
        if (this.f29704b == null) {
            return resources.getString(a.m.mtrl_picker_range_header_only_start_selected);
        }
        if (l10 == null) {
            return resources.getString(a.m.mtrl_picker_range_header_only_end_selected);
        }
        String format = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Long.valueOf(b.t0(this.f29703a.longValue())));
        String format2 = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Long.valueOf(b.t0(this.f29704b.longValue())));
        return resources.getString(a.m.mtrl_picker_announce_current_range_selection, new Object[]{format, format2});
    }

    @NonNull
    public Collection<n<Long, Long>> H1() {
        if (this.f29703a == null || this.f29704b == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new n(this.f29703a, this.f29704b));
        return arrayList;
    }

    public int M(@NonNull Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return com.google.android.material.resources.b.g(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(a.f.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? a.c.materialCalendarTheme : a.c.materialCalendarFullscreenTheme, MaterialDatePicker.class.getCanonicalName());
    }

    public View N2(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle, @NonNull CalendarConstraints calendarConstraints, @NonNull k<n<Long, Long>> kVar) {
        return layoutInflater.inflate(a.k.mtrl_picker_text_input_date_range, viewGroup, false);
    }

    public void R3(long j10) {
        int T = b.T(new Date(j10)) - 1;
        this.f29705c.setTimeInMillis(j10);
        this.f29703a = f(T);
        Long d10 = d(T);
        this.f29704b = d10;
        W1(new n(this.f29703a, d10));
    }

    @NonNull
    public String a1(@NonNull Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f29703a;
        if (l10 == null && this.f29704b == null) {
            return resources.getString(a.m.mtrl_picker_range_header_unselected);
        }
        if (this.f29704b == null) {
            return resources.getString(a.m.mtrl_picker_range_header_only_start_selected);
        }
        if (l10 == null) {
            return resources.getString(a.m.mtrl_picker_range_header_only_end_selected);
        }
        n nVar = new n(new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Long.valueOf(b.t0(this.f29703a.longValue()))), new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Long.valueOf(b.t0(this.f29704b.longValue()))));
        return resources.getString(a.m.mtrl_picker_range_header_selected, new Object[]{nVar.f9452a, nVar.f9453b});
    }

    public int describeContents() {
        return 0;
    }

    public void f3(@Nullable SimpleDateFormat simpleDateFormat) {
    }

    @Nullable
    public String g() {
        return null;
    }

    @NonNull
    /* renamed from: i */
    public n<Long, Long> F3() {
        return new n<>(this.f29703a, this.f29704b);
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: m */
    public void W1(@NonNull n<Long, Long> nVar) {
        F f10 = nVar.f9452a;
        if (!(f10 == null || nVar.f9453b == null)) {
            r.a(k(((Long) f10).longValue(), ((Long) nVar.f9453b).longValue()));
        }
        this.f29703a = (Long) nVar.f9452a;
        this.f29704b = (Long) nVar.f9453b;
    }

    public boolean m3() {
        Long l10 = this.f29703a;
        return (l10 == null || this.f29704b == null || !k(l10.longValue(), this.f29704b.longValue())) ? false : true;
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeValue(this.f29703a);
        parcel.writeValue(this.f29704b);
    }

    @NonNull
    public Collection<Long> z3() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.f29703a;
        if (l10 != null) {
            arrayList.add(l10);
        }
        Long l11 = this.f29704b;
        if (l11 != null) {
            arrayList.add(l11);
        }
        return arrayList;
    }
}
