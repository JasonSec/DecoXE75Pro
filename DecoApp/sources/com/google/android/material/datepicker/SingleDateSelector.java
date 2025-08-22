package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.n;
import com.google.android.material.internal.k;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new b();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public CharSequence f23707a;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public Long f23708b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private SimpleDateFormat f23709c;

    class a extends d {

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ k f23710h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ TextInputLayout f23711i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, k kVar, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f23710h = kVar;
            this.f23711i = textInputLayout2;
        }

        /* access modifiers changed from: package-private */
        public void f() {
            CharSequence unused = SingleDateSelector.this.f23707a = this.f23711i.getError();
            this.f23710h.a();
        }

        /* access modifiers changed from: package-private */
        public void g(@Nullable Long l10) {
            if (l10 == null) {
                SingleDateSelector.this.f();
            } else {
                SingleDateSelector.this.R3(l10.longValue());
            }
            CharSequence unused = SingleDateSelector.this.f23707a = null;
            this.f23710h.b(SingleDateSelector.this.F3());
        }
    }

    class b implements Parcelable.Creator<SingleDateSelector> {
        b() {
        }

        @NonNull
        /* renamed from: a */
        public SingleDateSelector createFromParcel(@NonNull Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            Long unused = singleDateSelector.f23708b = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        @NonNull
        /* renamed from: b */
        public SingleDateSelector[] newArray(int i10) {
            return new SingleDateSelector[i10];
        }
    }

    /* access modifiers changed from: private */
    public void f() {
        this.f23708b = null;
    }

    public int B() {
        return a.m.mtrl_picker_date_header_title;
    }

    @NonNull
    public String F(@NonNull Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f23708b;
        return resources.getString(a.m.mtrl_picker_announce_current_selection, new Object[]{l10 == null ? resources.getString(a.m.mtrl_picker_announce_current_selection_none) : f.m(l10.longValue())});
    }

    @NonNull
    public Collection<n<Long, Long>> H1() {
        return new ArrayList();
    }

    public int M(Context context) {
        return com.google.android.material.resources.b.g(context, a.c.materialCalendarTheme, MaterialDatePicker.class.getCanonicalName());
    }

    public View N2(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle, CalendarConstraints calendarConstraints, @NonNull k<Long> kVar) {
        View inflate = layoutInflater.inflate(a.k.mtrl_picker_text_input_date, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(a.h.mtrl_picker_text_input_date);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        if (k.a()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormat = this.f23709c;
        boolean z10 = simpleDateFormat != null;
        if (!z10) {
            simpleDateFormat = c0.g();
        }
        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
        String pattern = z10 ? simpleDateFormat2.toPattern() : c0.h(inflate.getResources(), simpleDateFormat2);
        textInputLayout.setPlaceholderText(pattern);
        Long l10 = this.f23708b;
        if (l10 != null) {
            editText.setText(simpleDateFormat2.format(l10));
        }
        editText.addTextChangedListener(new a(pattern, simpleDateFormat2, textInputLayout, calendarConstraints, kVar, textInputLayout));
        DateSelector.K2(editText);
        return inflate;
    }

    public void R3(long j10) {
        this.f23708b = Long.valueOf(j10);
    }

    @NonNull
    public String a1(@NonNull Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f23708b;
        if (l10 == null) {
            return resources.getString(a.m.mtrl_picker_date_header_unselected);
        }
        String m10 = f.m(l10.longValue());
        return resources.getString(a.m.mtrl_picker_date_header_selected, new Object[]{m10});
    }

    public int describeContents() {
        return 0;
    }

    public void f3(@Nullable SimpleDateFormat simpleDateFormat) {
        this.f23709c = simpleDateFormat;
    }

    @Nullable
    public String g() {
        if (TextUtils.isEmpty(this.f23707a)) {
            return null;
        }
        return this.f23707a.toString();
    }

    @Nullable
    /* renamed from: i */
    public Long F3() {
        return this.f23708b;
    }

    /* renamed from: k */
    public void W1(@Nullable Long l10) {
        this.f23708b = l10 == null ? null : Long.valueOf(c0.a(l10.longValue()));
    }

    public boolean m3() {
        return this.f23708b != null;
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeValue(this.f23708b);
    }

    @NonNull
    public Collection<Long> z3() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.f23708b;
        if (l10 != null) {
            arrayList.add(l10);
        }
        return arrayList;
    }
}
