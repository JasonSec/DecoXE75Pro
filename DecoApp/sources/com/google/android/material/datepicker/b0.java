package com.google.android.material.datepicker;

import androidx.annotation.Nullable;
import java.util.Calendar;
import java.util.TimeZone;

class b0 {

    /* renamed from: c  reason: collision with root package name */
    private static final b0 f23726c = new b0((Long) null, (TimeZone) null);
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Long f23727a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final TimeZone f23728b;

    private b0(@Nullable Long l10, @Nullable TimeZone timeZone) {
        this.f23727a = l10;
        this.f23728b = timeZone;
    }

    static b0 a(long j10) {
        return new b0(Long.valueOf(j10), (TimeZone) null);
    }

    static b0 b(long j10, @Nullable TimeZone timeZone) {
        return new b0(Long.valueOf(j10), timeZone);
    }

    static b0 e() {
        return f23726c;
    }

    /* access modifiers changed from: package-private */
    public Calendar c() {
        return d(this.f23728b);
    }

    /* access modifiers changed from: package-private */
    public Calendar d(@Nullable TimeZone timeZone) {
        Calendar instance = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f23727a;
        if (l10 != null) {
            instance.setTimeInMillis(l10.longValue());
        }
        return instance;
    }
}
