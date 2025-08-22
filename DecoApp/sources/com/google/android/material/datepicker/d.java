package com.google.android.material.datepicker;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.internal.a0;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import kotlin.text.y;
import v2.a;

abstract class d extends a0 {

    /* renamed from: g  reason: collision with root package name */
    private static final int f23733g = 1000;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextInputLayout f23734a;

    /* renamed from: b  reason: collision with root package name */
    private final DateFormat f23735b;

    /* renamed from: c  reason: collision with root package name */
    private final CalendarConstraints f23736c;

    /* renamed from: d  reason: collision with root package name */
    private final String f23737d;

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f23738e;

    /* renamed from: f  reason: collision with root package name */
    private Runnable f23739f;

    d(String str, DateFormat dateFormat, @NonNull TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f23735b = dateFormat;
        this.f23734a = textInputLayout;
        this.f23736c = calendarConstraints;
        this.f23737d = textInputLayout.getContext().getString(a.m.mtrl_picker_out_of_range);
        this.f23738e = new b(this, str);
    }

    private Runnable c(long j10) {
        return new c(this, j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(long j10) {
        String c10 = f.c(j10);
        this.f23734a.setError(String.format(this.f23737d, new Object[]{i(c10)}));
        f();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(String str) {
        TextInputLayout textInputLayout = this.f23734a;
        DateFormat dateFormat = this.f23735b;
        Context context = textInputLayout.getContext();
        String string = context.getString(a.m.mtrl_picker_invalid_format);
        String format = String.format(context.getString(a.m.mtrl_picker_invalid_format_use), new Object[]{i(str)});
        String format2 = String.format(context.getString(a.m.mtrl_picker_invalid_format_example), new Object[]{i(dateFormat.format(new Date(c0.t().getTimeInMillis())))});
        textInputLayout.setError(string + "\n" + format + "\n" + format2);
        f();
    }

    private String i(String str) {
        return str.replace(' ', y.f92900g);
    }

    /* access modifiers changed from: package-private */
    public void f() {
    }

    /* access modifiers changed from: package-private */
    public abstract void g(@Nullable Long l10);

    public void h(View view, Runnable runnable) {
        view.postDelayed(runnable, 1000);
    }

    public void onTextChanged(@NonNull CharSequence charSequence, int i10, int i11, int i12) {
        this.f23734a.removeCallbacks(this.f23738e);
        this.f23734a.removeCallbacks(this.f23739f);
        this.f23734a.setError((CharSequence) null);
        g((Long) null);
        if (!TextUtils.isEmpty(charSequence)) {
            try {
                Date parse = this.f23735b.parse(charSequence.toString());
                this.f23734a.setError((CharSequence) null);
                long time = parse.getTime();
                if (!this.f23736c.m().N(time) || !this.f23736c.G(time)) {
                    Runnable c10 = c(time);
                    this.f23739f = c10;
                    h(this.f23734a, c10);
                    return;
                }
                g(Long.valueOf(parse.getTime()));
            } catch (ParseException unused) {
                h(this.f23734a, this.f23738e);
            }
        }
    }
}
