package org.apache.commons.net.ftp.parser;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import org.apache.commons.net.ftp.a;
import org.apache.commons.net.ftp.d;

public class g implements f, a {

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f94938h = {14, 13, 12, 11, 5, 2, 1};

    /* renamed from: c  reason: collision with root package name */
    private SimpleDateFormat f94939c;

    /* renamed from: d  reason: collision with root package name */
    private int f94940d;

    /* renamed from: e  reason: collision with root package name */
    private SimpleDateFormat f94941e;

    /* renamed from: f  reason: collision with root package name */
    private int f94942f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f94943g = false;

    public g() {
        m(f.f94936a, (DateFormatSymbols) null);
        p(f.f94937b, (DateFormatSymbols) null);
    }

    private static int e(SimpleDateFormat simpleDateFormat) {
        int i10;
        if (simpleDateFormat == null) {
            return 0;
        }
        String pattern = simpleDateFormat.toPattern();
        for (char c10 : "SsmHdM".toCharArray()) {
            if (pattern.indexOf(c10) != -1) {
                if (c10 == 'H') {
                    i10 = 11;
                } else if (c10 == 'M') {
                    i10 = 2;
                } else if (c10 == 'S') {
                    i10 = 14;
                } else if (c10 == 'd') {
                    i10 = 5;
                } else if (c10 == 'm') {
                    i10 = 12;
                } else if (c10 == 's') {
                    i10 = 13;
                }
                return j(i10);
            }
        }
        return 0;
    }

    private static int j(int i10) {
        int i11 = 0;
        while (true) {
            int[] iArr = f94938h;
            if (i11 >= iArr.length) {
                return 0;
            }
            if (i10 == iArr[i11]) {
                return i11;
            }
            i11++;
        }
    }

    private void m(String str, DateFormatSymbols dateFormatSymbols) {
        if (str != null) {
            if (dateFormatSymbols != null) {
                this.f94939c = new SimpleDateFormat(str, dateFormatSymbols);
            } else {
                this.f94939c = new SimpleDateFormat(str);
            }
            this.f94939c.setLenient(false);
        } else {
            this.f94939c = null;
        }
        this.f94940d = e(this.f94939c);
    }

    private static void o(int i10, Calendar calendar) {
        if (i10 > 0) {
            int i11 = f94938h[i10 - 1];
            if (calendar.get(i11) == 0) {
                calendar.clear(i11);
            }
        }
    }

    private void p(String str, DateFormatSymbols dateFormatSymbols) {
        if (str != null) {
            if (dateFormatSymbols != null) {
                this.f94941e = new SimpleDateFormat(str, dateFormatSymbols);
            } else {
                this.f94941e = new SimpleDateFormat(str);
            }
            this.f94941e.setLenient(false);
        } else {
            this.f94941e = null;
        }
        this.f94942f = e(this.f94941e);
    }

    private void q(String str) {
        TimeZone timeZone = TimeZone.getDefault();
        if (str != null) {
            timeZone = TimeZone.getTimeZone(str);
        }
        this.f94939c.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat = this.f94941e;
        if (simpleDateFormat != null) {
            simpleDateFormat.setTimeZone(timeZone);
        }
    }

    public Calendar a(String str) throws ParseException {
        return l(str, Calendar.getInstance());
    }

    public SimpleDateFormat b() {
        return this.f94939c;
    }

    public String c() {
        return this.f94939c.toPattern();
    }

    public void d(d dVar) {
        DateFormatSymbols dateFormatSymbols;
        String d10 = dVar.d();
        String g10 = dVar.g();
        if (g10 != null) {
            dateFormatSymbols = d.a(g10);
        } else {
            if (d10 == null) {
                d10 = "en";
            }
            dateFormatSymbols = d.k(d10);
        }
        p(dVar.c(), dateFormatSymbols);
        String b10 = dVar.b();
        if (b10 != null) {
            m(b10, dateFormatSymbols);
            q(dVar.f());
            this.f94943g = dVar.j();
            return;
        }
        throw new IllegalArgumentException("defaultFormatString cannot be null");
    }

    public SimpleDateFormat f() {
        return this.f94941e;
    }

    public String g() {
        return this.f94941e.toPattern();
    }

    public TimeZone h() {
        return this.f94939c.getTimeZone();
    }

    public String[] i() {
        return this.f94939c.getDateFormatSymbols().getShortMonths();
    }

    /* access modifiers changed from: package-private */
    public boolean k() {
        return this.f94943g;
    }

    public Calendar l(String str, Calendar calendar) throws ParseException {
        int i10;
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.setTimeZone(h());
        if (this.f94941e != null) {
            Calendar calendar3 = (Calendar) calendar.clone();
            calendar3.setTimeZone(h());
            if (this.f94943g) {
                calendar3.add(5, 1);
            }
            String str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Integer.toString(calendar3.get(1));
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.f94941e.toPattern() + " yyyy", this.f94941e.getDateFormatSymbols());
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(this.f94941e.getTimeZone());
            ParsePosition parsePosition = new ParsePosition(0);
            Date parse = simpleDateFormat.parse(str2, parsePosition);
            if (parse != null && parsePosition.getIndex() == str2.length()) {
                calendar2.setTime(parse);
                if (calendar2.after(calendar3)) {
                    calendar2.add(1, -1);
                }
                i10 = this.f94942f;
                o(i10, calendar2);
                return calendar2;
            }
        }
        ParsePosition parsePosition2 = new ParsePosition(0);
        Date parse2 = this.f94939c.parse(str, parsePosition2);
        if (parse2 == null || parsePosition2.getIndex() != str.length()) {
            throw new ParseException("Timestamp '" + str + "' could not be parsed using a server time of " + calendar.getTime().toString(), parsePosition2.getErrorIndex());
        }
        calendar2.setTime(parse2);
        i10 = this.f94940d;
        o(i10, calendar2);
        return calendar2;
    }

    /* access modifiers changed from: package-private */
    public void n(boolean z10) {
        this.f94943g = z10;
    }
}
