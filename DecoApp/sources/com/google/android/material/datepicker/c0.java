package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import v2.a;

class c0 {

    /* renamed from: a  reason: collision with root package name */
    static final String f23731a = "UTC";

    /* renamed from: b  reason: collision with root package name */
    static AtomicReference<b0> f23732b = new AtomicReference<>();

    private c0() {
    }

    @NonNull
    private static String A(@NonNull String str) {
        int b10 = b(str, "yY", 1, 0);
        if (b10 >= str.length()) {
            return str;
        }
        String str2 = "EMd";
        int b11 = b(str, str2, 1, b10);
        if (b11 < str.length()) {
            str2 = str2 + AppInfo.f17638o;
        }
        return str.replace(str.substring(b(str, str2, -1, b10) + 1, b11), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).trim();
    }

    static void B(@Nullable b0 b0Var) {
        f23732b.set(b0Var);
    }

    static long a(long j10) {
        Calendar v10 = v();
        v10.setTimeInMillis(j10);
        return f(v10).getTimeInMillis();
    }

    private static int b(@NonNull String str, @NonNull String str2, int i10, int i11) {
        while (i11 >= 0 && i11 < str.length() && str2.indexOf(str.charAt(i11)) == -1) {
            if (str.charAt(i11) == '\'') {
                do {
                    i11 += i10;
                    if (i11 < 0) {
                        break;
                    } else if (i11 >= str.length()) {
                        break;
                    }
                } while (str.charAt(i11) == '\'');
            }
            i11 += i10;
        }
        return i11;
    }

    @TargetApi(24)
    static DateFormat c(Locale locale) {
        return e("MMMd", locale);
    }

    @TargetApi(24)
    static DateFormat d(Locale locale) {
        return e("MMMEd", locale);
    }

    @TargetApi(24)
    private static DateFormat e(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(u());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    static Calendar f(Calendar calendar) {
        Calendar w10 = w(calendar);
        Calendar v10 = v();
        v10.set(w10.get(1), w10.get(2), w10.get(5));
        return v10;
    }

    static SimpleDateFormat g() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern().replaceAll("\\s+", ""), Locale.getDefault());
        simpleDateFormat.setTimeZone(s());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    static String h(Resources resources, SimpleDateFormat simpleDateFormat) {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(a.m.mtrl_picker_text_input_year_abbr);
        String string2 = resources.getString(a.m.mtrl_picker_text_input_month_abbr);
        String string3 = resources.getString(a.m.mtrl_picker_text_input_day_abbr);
        if (pattern.replaceAll("[^y]", "").length() == 1) {
            pattern = pattern.replace("y", "yyyy");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    private static java.text.DateFormat i(int i10, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i10, locale);
        dateInstance.setTimeZone(s());
        return dateInstance;
    }

    static java.text.DateFormat j() {
        return k(Locale.getDefault());
    }

    static java.text.DateFormat k(Locale locale) {
        return i(0, locale);
    }

    static java.text.DateFormat l() {
        return m(Locale.getDefault());
    }

    static java.text.DateFormat m(Locale locale) {
        return i(2, locale);
    }

    static java.text.DateFormat n() {
        return o(Locale.getDefault());
    }

    static java.text.DateFormat o(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) m(locale);
        simpleDateFormat.applyPattern(A(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    static SimpleDateFormat p(String str) {
        return q(str, Locale.getDefault());
    }

    private static SimpleDateFormat q(String str, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(s());
        return simpleDateFormat;
    }

    static b0 r() {
        b0 b0Var = f23732b.get();
        return b0Var == null ? b0.e() : b0Var;
    }

    private static TimeZone s() {
        return TimeZone.getTimeZone(f23731a);
    }

    static Calendar t() {
        Calendar c10 = r().c();
        c10.set(11, 0);
        c10.set(12, 0);
        c10.set(13, 0);
        c10.set(14, 0);
        c10.setTimeZone(s());
        return c10;
    }

    @TargetApi(24)
    private static android.icu.util.TimeZone u() {
        return android.icu.util.TimeZone.getTimeZone(f23731a);
    }

    static Calendar v() {
        return w((Calendar) null);
    }

    static Calendar w(@Nullable Calendar calendar) {
        Calendar instance = Calendar.getInstance(s());
        if (calendar == null) {
            instance.clear();
        } else {
            instance.setTimeInMillis(calendar.getTimeInMillis());
        }
        return instance;
    }

    @TargetApi(24)
    static DateFormat x(Locale locale) {
        return e("yMMMd", locale);
    }

    @TargetApi(24)
    static DateFormat y(Locale locale) {
        return e("yMMMEd", locale);
    }

    @TargetApi(24)
    static DateFormat z(Locale locale) {
        return e("yMMMM", locale);
    }
}
