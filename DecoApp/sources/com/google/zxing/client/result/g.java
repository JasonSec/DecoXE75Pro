package com.google.zxing.client.result;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class g extends q {

    /* renamed from: m  reason: collision with root package name */
    private static final Pattern f26912m = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");

    /* renamed from: n  reason: collision with root package name */
    private static final long[] f26913n = {604800000, 86400000, 3600000, 60000, 1000};

    /* renamed from: o  reason: collision with root package name */
    private static final Pattern f26914o = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");

    /* renamed from: b  reason: collision with root package name */
    private final String f26915b;

    /* renamed from: c  reason: collision with root package name */
    private final long f26916c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f26917d;

    /* renamed from: e  reason: collision with root package name */
    private final long f26918e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f26919f;

    /* renamed from: g  reason: collision with root package name */
    private final String f26920g;

    /* renamed from: h  reason: collision with root package name */
    private final String f26921h;

    /* renamed from: i  reason: collision with root package name */
    private final String[] f26922i;

    /* renamed from: j  reason: collision with root package name */
    private final String f26923j;

    /* renamed from: k  reason: collision with root package name */
    private final double f26924k;

    /* renamed from: l  reason: collision with root package name */
    private final double f26925l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7, double d10, double d11) {
        super(ParsedResultType.CALENDAR);
        this.f26915b = str;
        try {
            long s10 = s(str2);
            this.f26916c = s10;
            if (str3 == null) {
                long u10 = u(str4);
                this.f26918e = u10 < 0 ? -1 : s10 + u10;
            } else {
                try {
                    this.f26918e = s(str3);
                } catch (ParseException e10) {
                    throw new IllegalArgumentException(e10.toString());
                }
            }
            boolean z10 = true;
            this.f26917d = str2.length() == 8;
            this.f26919f = (str3 == null || str3.length() != 8) ? false : z10;
            this.f26920g = str5;
            this.f26921h = str6;
            this.f26922i = strArr;
            this.f26923j = str7;
            this.f26924k = d10;
            this.f26925l = d11;
        } catch (ParseException e11) {
            throw new IllegalArgumentException(e11.toString());
        }
    }

    private static String e(boolean z10, long j10) {
        if (j10 < 0) {
            return null;
        }
        return (z10 ? DateFormat.getDateInstance(2) : DateFormat.getDateTimeInstance(2, 2)).format(Long.valueOf(j10));
    }

    private static long s(String str) throws ParseException {
        if (!f26914o.matcher(str).matches()) {
            throw new ParseException(str, 0);
        } else if (str.length() == 8) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } else if (str.length() != 16 || str.charAt(15) != 'Z') {
            return t(str);
        } else {
            long t10 = t(str.substring(0, 15));
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            long j10 = t10 + ((long) gregorianCalendar.get(15));
            gregorianCalendar.setTime(new Date(j10));
            return j10 + ((long) gregorianCalendar.get(16));
        }
    }

    private static long t(String str) throws ParseException {
        return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str).getTime();
    }

    private static long u(CharSequence charSequence) {
        if (charSequence == null) {
            return -1;
        }
        Matcher matcher = f26912m.matcher(charSequence);
        if (!matcher.matches()) {
            return -1;
        }
        long j10 = 0;
        int i10 = 0;
        while (true) {
            long[] jArr = f26913n;
            if (i10 >= jArr.length) {
                return j10;
            }
            int i11 = i10 + 1;
            String group = matcher.group(i11);
            if (group != null) {
                j10 += jArr[i10] * ((long) Integer.parseInt(group));
            }
            i10 = i11;
        }
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder(100);
        q.c(this.f26915b, sb2);
        q.c(e(this.f26917d, this.f26916c), sb2);
        q.c(e(this.f26919f, this.f26918e), sb2);
        q.c(this.f26920g, sb2);
        q.c(this.f26921h, sb2);
        q.d(this.f26922i, sb2);
        q.c(this.f26923j, sb2);
        return sb2.toString();
    }

    public String[] f() {
        return this.f26922i;
    }

    public String g() {
        return this.f26923j;
    }

    @Deprecated
    public Date h() {
        if (this.f26918e < 0) {
            return null;
        }
        return new Date(this.f26918e);
    }

    public long i() {
        return this.f26918e;
    }

    public double j() {
        return this.f26924k;
    }

    public String k() {
        return this.f26920g;
    }

    public double l() {
        return this.f26925l;
    }

    public String m() {
        return this.f26921h;
    }

    @Deprecated
    public Date n() {
        return new Date(this.f26916c);
    }

    public long o() {
        return this.f26916c;
    }

    public String p() {
        return this.f26915b;
    }

    public boolean q() {
        return this.f26919f;
    }

    public boolean r() {
        return this.f26917d;
    }
}
