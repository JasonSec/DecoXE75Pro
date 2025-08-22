package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.n;
import androidx.core.util.r;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.internal.k;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class RangeDateSelector implements DateSelector<n<Long, Long>> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new c();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private CharSequence f23691a;

    /* renamed from: b  reason: collision with root package name */
    private String f23692b;

    /* renamed from: c  reason: collision with root package name */
    private final String f23693c = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public Long f23694d = null;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public Long f23695e = null;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public Long f23696f = null;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public Long f23697g = null;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private SimpleDateFormat f23698h;

    class a extends d {

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ TextInputLayout f23699h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ TextInputLayout f23700i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ k f23701j;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, k kVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f23699h = textInputLayout2;
            this.f23700i = textInputLayout3;
            this.f23701j = kVar;
        }

        /* access modifiers changed from: package-private */
        public void f() {
            Long unused = RangeDateSelector.this.f23696f = null;
            RangeDateSelector.this.t(this.f23699h, this.f23700i, this.f23701j);
        }

        /* access modifiers changed from: package-private */
        public void g(@Nullable Long l10) {
            Long unused = RangeDateSelector.this.f23696f = l10;
            RangeDateSelector.this.t(this.f23699h, this.f23700i, this.f23701j);
        }
    }

    class b extends d {

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ TextInputLayout f23703h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ TextInputLayout f23704i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ k f23705j;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, k kVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f23703h = textInputLayout2;
            this.f23704i = textInputLayout3;
            this.f23705j = kVar;
        }

        /* access modifiers changed from: package-private */
        public void f() {
            Long unused = RangeDateSelector.this.f23697g = null;
            RangeDateSelector.this.t(this.f23703h, this.f23704i, this.f23705j);
        }

        /* access modifiers changed from: package-private */
        public void g(@Nullable Long l10) {
            Long unused = RangeDateSelector.this.f23697g = l10;
            RangeDateSelector.this.t(this.f23703h, this.f23704i, this.f23705j);
        }
    }

    class c implements Parcelable.Creator<RangeDateSelector> {
        c() {
        }

        @NonNull
        /* renamed from: a */
        public RangeDateSelector createFromParcel(@NonNull Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            Class<Long> cls = Long.class;
            Long unused = rangeDateSelector.f23694d = (Long) parcel.readValue(cls.getClassLoader());
            Long unused2 = rangeDateSelector.f23695e = (Long) parcel.readValue(cls.getClassLoader());
            return rangeDateSelector;
        }

        @NonNull
        /* renamed from: b */
        public RangeDateSelector[] newArray(int i10) {
            return new RangeDateSelector[i10];
        }
    }

    private void k(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.f23692b.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError((CharSequence) null);
        }
        if (textInputLayout2.getError() != null && MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR.contentEquals(textInputLayout2.getError())) {
            textInputLayout2.setError((CharSequence) null);
        }
    }

    private boolean n(long j10, long j11) {
        return j10 <= j11;
    }

    private void o(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.f23692b);
        textInputLayout2.setError(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    private void s(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        this.f23691a = !TextUtils.isEmpty(textInputLayout.getError()) ? textInputLayout.getError() : !TextUtils.isEmpty(textInputLayout2.getError()) ? textInputLayout2.getError() : null;
    }

    /* access modifiers changed from: private */
    public void t(@NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull k<n<Long, Long>> kVar) {
        Long l10 = this.f23696f;
        if (l10 == null || this.f23697g == null) {
            k(textInputLayout, textInputLayout2);
        } else if (n(l10.longValue(), this.f23697g.longValue())) {
            this.f23694d = this.f23696f;
            this.f23695e = this.f23697g;
            kVar.b(F3());
            s(textInputLayout, textInputLayout2);
        } else {
            o(textInputLayout, textInputLayout2);
        }
        kVar.a();
        s(textInputLayout, textInputLayout2);
    }

    public int B() {
        return a.m.mtrl_picker_range_header_title;
    }

    @NonNull
    public String F(@NonNull Context context) {
        Resources resources = context.getResources();
        n<String, String> a10 = f.a(this.f23694d, this.f23695e);
        F f10 = a10.f9452a;
        String string = f10 == null ? resources.getString(a.m.mtrl_picker_announce_current_selection_none) : (String) f10;
        S s10 = a10.f9453b;
        return resources.getString(a.m.mtrl_picker_announce_current_range_selection, new Object[]{string, s10 == null ? resources.getString(a.m.mtrl_picker_announce_current_selection_none) : (String) s10});
    }

    @NonNull
    public Collection<n<Long, Long>> H1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new n(this.f23694d, this.f23695e));
        return arrayList;
    }

    public int M(@NonNull Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return com.google.android.material.resources.b.g(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(a.f.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? a.c.materialCalendarTheme : a.c.materialCalendarFullscreenTheme, MaterialDatePicker.class.getCanonicalName());
    }

    public View N2(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle, CalendarConstraints calendarConstraints, @NonNull k<n<Long, Long>> kVar) {
        View inflate = layoutInflater.inflate(a.k.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(a.h.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) inflate.findViewById(a.h.mtrl_picker_text_input_range_end);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        textInputLayout2.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (k.a()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f23692b = inflate.getResources().getString(a.m.mtrl_picker_invalid_range);
        SimpleDateFormat simpleDateFormat = this.f23698h;
        boolean z10 = simpleDateFormat != null;
        if (!z10) {
            simpleDateFormat = c0.g();
        }
        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
        Long l10 = this.f23694d;
        if (l10 != null) {
            editText.setText(simpleDateFormat2.format(l10));
            this.f23696f = this.f23694d;
        }
        Long l11 = this.f23695e;
        if (l11 != null) {
            editText2.setText(simpleDateFormat2.format(l11));
            this.f23697g = this.f23695e;
        }
        String pattern = z10 ? simpleDateFormat2.toPattern() : c0.h(inflate.getResources(), simpleDateFormat2);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        CalendarConstraints calendarConstraints2 = calendarConstraints;
        a aVar = r0;
        TextInputLayout textInputLayout3 = textInputLayout;
        String str = pattern;
        TextInputLayout textInputLayout4 = textInputLayout2;
        SimpleDateFormat simpleDateFormat3 = simpleDateFormat2;
        k<n<Long, Long>> kVar2 = kVar;
        a aVar2 = new a(pattern, simpleDateFormat2, textInputLayout, calendarConstraints2, textInputLayout3, textInputLayout4, kVar2);
        editText.addTextChangedListener(aVar);
        editText2.addTextChangedListener(new b(str, simpleDateFormat3, textInputLayout2, calendarConstraints2, textInputLayout3, textInputLayout4, kVar2));
        DateSelector.K2(editText, editText2);
        return inflate;
    }

    public void R3(long j10) {
        Long l10 = this.f23694d;
        if (l10 != null) {
            if (this.f23695e != null || !n(l10.longValue(), j10)) {
                this.f23695e = null;
            } else {
                this.f23695e = Long.valueOf(j10);
                return;
            }
        }
        this.f23694d = Long.valueOf(j10);
    }

    @NonNull
    public String a1(@NonNull Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f23694d;
        if (l10 == null && this.f23695e == null) {
            return resources.getString(a.m.mtrl_picker_range_header_unselected);
        }
        Long l11 = this.f23695e;
        if (l11 == null) {
            return resources.getString(a.m.mtrl_picker_range_header_only_start_selected, new Object[]{f.c(l10.longValue())});
        } else if (l10 == null) {
            return resources.getString(a.m.mtrl_picker_range_header_only_end_selected, new Object[]{f.c(l11.longValue())});
        } else {
            n<String, String> a10 = f.a(l10, l11);
            return resources.getString(a.m.mtrl_picker_range_header_selected, new Object[]{a10.f9452a, a10.f9453b});
        }
    }

    public int describeContents() {
        return 0;
    }

    public void f3(@Nullable SimpleDateFormat simpleDateFormat) {
        this.f23698h = simpleDateFormat;
    }

    @Nullable
    public String g() {
        if (TextUtils.isEmpty(this.f23691a)) {
            return null;
        }
        return this.f23691a.toString();
    }

    @NonNull
    /* renamed from: m */
    public n<Long, Long> F3() {
        return new n<>(this.f23694d, this.f23695e);
    }

    public boolean m3() {
        Long l10 = this.f23694d;
        return (l10 == null || this.f23695e == null || !n(l10.longValue(), this.f23695e.longValue())) ? false : true;
    }

    /* renamed from: p */
    public void W1(@NonNull n<Long, Long> nVar) {
        F f10 = nVar.f9452a;
        if (!(f10 == null || nVar.f9453b == null)) {
            r.a(n(((Long) f10).longValue(), ((Long) nVar.f9453b).longValue()));
        }
        F f11 = nVar.f9452a;
        Long l10 = null;
        this.f23694d = f11 == null ? null : Long.valueOf(c0.a(((Long) f11).longValue()));
        S s10 = nVar.f9453b;
        if (s10 != null) {
            l10 = Long.valueOf(c0.a(((Long) s10).longValue()));
        }
        this.f23695e = l10;
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeValue(this.f23694d);
        parcel.writeValue(this.f23695e);
    }

    @NonNull
    public Collection<Long> z3() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.f23694d;
        if (l10 != null) {
            arrayList.add(l10);
        }
        Long l11 = this.f23695e;
        if (l11 != null) {
            arrayList.add(l11);
        }
        return arrayList;
    }
}
