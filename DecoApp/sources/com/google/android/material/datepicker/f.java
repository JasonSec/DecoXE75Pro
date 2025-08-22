package com.google.android.material.datepicker;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import v2.a;

class f {
    private f() {
    }

    static n<String, String> a(@Nullable Long l10, @Nullable Long l11) {
        return b(l10, l11, (SimpleDateFormat) null);
    }

    static n<String, String> b(@Nullable Long l10, @Nullable Long l11, @Nullable SimpleDateFormat simpleDateFormat) {
        if (l10 == null && l11 == null) {
            return n.a(null, null);
        }
        if (l10 == null) {
            return n.a(null, d(l11.longValue(), simpleDateFormat));
        }
        if (l11 == null) {
            return n.a(d(l10.longValue(), simpleDateFormat), null);
        }
        Calendar t10 = c0.t();
        Calendar v10 = c0.v();
        v10.setTimeInMillis(l10.longValue());
        Calendar v11 = c0.v();
        v11.setTimeInMillis(l11.longValue());
        if (simpleDateFormat == null) {
            return v10.get(1) == v11.get(1) ? v10.get(1) == t10.get(1) ? n.a(g(l10.longValue(), Locale.getDefault()), g(l11.longValue(), Locale.getDefault())) : n.a(g(l10.longValue(), Locale.getDefault()), n(l11.longValue(), Locale.getDefault())) : n.a(n(l10.longValue(), Locale.getDefault()), n(l11.longValue(), Locale.getDefault()));
        }
        return n.a(simpleDateFormat.format(new Date(l10.longValue())), simpleDateFormat.format(new Date(l11.longValue())));
    }

    static String c(long j10) {
        return d(j10, (SimpleDateFormat) null);
    }

    static String d(long j10, @Nullable SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat != null ? simpleDateFormat.format(new Date(j10)) : q(j10) ? f(j10) : m(j10);
    }

    static String e(Context context, long j10, boolean z10, boolean z11, boolean z12) {
        String j11 = j(j10);
        if (z10) {
            j11 = String.format(context.getString(a.m.mtrl_picker_today_description), new Object[]{j11});
        }
        if (z11) {
            return String.format(context.getString(a.m.mtrl_picker_start_date_description), new Object[]{j11});
        } else if (!z12) {
            return j11;
        } else {
            return String.format(context.getString(a.m.mtrl_picker_end_date_description), new Object[]{j11});
        }
    }

    static String f(long j10) {
        return g(j10, Locale.getDefault());
    }

    static String g(long j10, Locale locale) {
        return c0.c(locale).format(new Date(j10));
    }

    static String h(long j10) {
        return i(j10, Locale.getDefault());
    }

    static String i(long j10, Locale locale) {
        return c0.d(locale).format(new Date(j10));
    }

    static String j(long j10) {
        return q(j10) ? h(j10) : o(j10);
    }

    static String k(Context context, int i10) {
        if (c0.t().get(1) == i10) {
            return String.format(context.getString(a.m.mtrl_picker_navigate_to_current_year_description), new Object[]{Integer.valueOf(i10)});
        }
        return String.format(context.getString(a.m.mtrl_picker_navigate_to_year_description), new Object[]{Integer.valueOf(i10)});
    }

    static String l(long j10) {
        return c0.z(Locale.getDefault()).format(new Date(j10));
    }

    static String m(long j10) {
        return n(j10, Locale.getDefault());
    }

    static String n(long j10, Locale locale) {
        return c0.x(locale).format(new Date(j10));
    }

    static String o(long j10) {
        return p(j10, Locale.getDefault());
    }

    static String p(long j10, Locale locale) {
        return c0.y(locale).format(new Date(j10));
    }

    private static boolean q(long j10) {
        Calendar t10 = c0.t();
        Calendar v10 = c0.v();
        v10.setTimeInMillis(j10);
        return t10.get(1) == v10.get(1);
    }
}
