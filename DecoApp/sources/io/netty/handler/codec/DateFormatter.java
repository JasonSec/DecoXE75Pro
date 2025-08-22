package io.netty.handler.codec;

import cb.f;
import com.tplink.base.util.wireless.ssdp.a;
import io.netty.util.AsciiString;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.ObjectUtil;
import java.util.BitSet;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public final class DateFormatter {
    private static final String[] CALENDAR_MONTH_TO_SHORT_NAME = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    private static final String[] DAY_OF_WEEK_TO_SHORT_NAME = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
    private static final BitSet DELIMITERS;
    private static final FastThreadLocal<DateFormatter> INSTANCES = new FastThreadLocal<DateFormatter>() {
        /* access modifiers changed from: protected */
        public DateFormatter initialValue() {
            return new DateFormatter();
        }
    };
    private final GregorianCalendar cal;
    private int dayOfMonth;
    private boolean dayOfMonthFound;
    private int hours;
    private int minutes;
    private int month;
    private boolean monthFound;

    /* renamed from: sb  reason: collision with root package name */
    private final StringBuilder f87871sb;
    private int seconds;
    private boolean timeFound;
    private int year;
    private boolean yearFound;

    static {
        BitSet bitSet = new BitSet();
        DELIMITERS = bitSet;
        bitSet.set(9);
        for (char c10 = ' '; c10 <= '/'; c10 = (char) (c10 + 1)) {
            DELIMITERS.set(c10);
        }
        for (char c11 = ';'; c11 <= '@'; c11 = (char) (c11 + 1)) {
            DELIMITERS.set(c11);
        }
        for (char c12 = '['; c12 <= '`'; c12 = (char) (c12 + 1)) {
            DELIMITERS.set(c12);
        }
        for (char c13 = '{'; c13 <= '~'; c13 = (char) (c13 + 1)) {
            DELIMITERS.set(c13);
        }
    }

    private DateFormatter() {
        this.cal = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        this.f87871sb = new StringBuilder(29);
        reset();
    }

    public static StringBuilder append(Date date, StringBuilder sb2) {
        return formatter().append0((Date) ObjectUtil.checkNotNull(date, "date"), (StringBuilder) ObjectUtil.checkNotNull(sb2, "sb"));
    }

    private StringBuilder append0(Date date, StringBuilder sb2) {
        this.cal.setTime(date);
        sb2.append(DAY_OF_WEEK_TO_SHORT_NAME[this.cal.get(7) - 1]);
        sb2.append(", ");
        appendZeroLeftPadded(this.cal.get(5), sb2).append(' ');
        sb2.append(CALENDAR_MONTH_TO_SHORT_NAME[this.cal.get(2)]);
        sb2.append(' ');
        sb2.append(this.cal.get(1));
        sb2.append(' ');
        appendZeroLeftPadded(this.cal.get(11), sb2).append(':');
        appendZeroLeftPadded(this.cal.get(12), sb2).append(':');
        StringBuilder appendZeroLeftPadded = appendZeroLeftPadded(this.cal.get(13), sb2);
        appendZeroLeftPadded.append(" GMT");
        return appendZeroLeftPadded;
    }

    private static StringBuilder appendZeroLeftPadded(int i10, StringBuilder sb2) {
        if (i10 < 10) {
            sb2.append('0');
        }
        sb2.append(i10);
        return sb2;
    }

    private Date computeDate() {
        this.cal.set(5, this.dayOfMonth);
        this.cal.set(2, this.month);
        this.cal.set(1, this.year);
        this.cal.set(11, this.hours);
        this.cal.set(12, this.minutes);
        this.cal.set(13, this.seconds);
        return this.cal.getTime();
    }

    public static String format(Date date) {
        return formatter().format0((Date) ObjectUtil.checkNotNull(date, "date"));
    }

    private String format0(Date date) {
        append0(date, this.f87871sb);
        return this.f87871sb.toString();
    }

    private static DateFormatter formatter() {
        DateFormatter dateFormatter = INSTANCES.get();
        dateFormatter.reset();
        return dateFormatter;
    }

    private static int getNumericalValue(char c10) {
        return c10 - '0';
    }

    private static boolean isDelim(char c10) {
        return DELIMITERS.get(c10);
    }

    private static boolean isDigit(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    private boolean normalizeAndValidate() {
        int i10;
        int i11 = this.dayOfMonth;
        if (i11 < 1 || i11 > 31 || this.hours > 23 || this.minutes > 59 || this.seconds > 59) {
            return false;
        }
        int i12 = this.year;
        if (i12 >= 70 && i12 <= 99) {
            i10 = i12 + a.f45792b;
        } else if (i12 < 0 || i12 >= 70) {
            return i12 >= 1601;
        } else {
            i10 = i12 + 2000;
        }
        this.year = i10;
    }

    private Date parse0(CharSequence charSequence, int i10, int i11) {
        if (!parse1(charSequence, i10, i11) || !normalizeAndValidate()) {
            return null;
        }
        return computeDate();
    }

    private boolean parse1(CharSequence charSequence, int i10, int i11) {
        int i12 = -1;
        while (i10 < i11) {
            if (isDelim(charSequence.charAt(i10))) {
                if (i12 == -1) {
                    continue;
                } else if (parseToken(charSequence, i12, i10)) {
                    return true;
                } else {
                    i12 = -1;
                }
            } else if (i12 == -1) {
                i12 = i10;
            }
            i10++;
        }
        return i12 != -1 && parseToken(charSequence, i12, charSequence.length());
    }

    public static Date parseHttpDate(CharSequence charSequence) {
        return parseHttpDate(charSequence, 0, charSequence.length());
    }

    public static Date parseHttpDate(CharSequence charSequence, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 == 0) {
            return null;
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("Can't have end < start");
        } else if (i12 <= 64) {
            return formatter().parse0((CharSequence) ObjectUtil.checkNotNull(charSequence, f.f35659n), i10, i11);
        } else {
            throw new IllegalArgumentException("Can't parse more than 64 chars, looks like a user error or a malformed header");
        }
    }

    private boolean parseToken(CharSequence charSequence, int i10, int i11) {
        if (!this.timeFound) {
            boolean tryParseTime = tryParseTime(charSequence, i10, i11);
            this.timeFound = tryParseTime;
            if (tryParseTime) {
                return this.dayOfMonthFound && this.monthFound && this.yearFound;
            }
        }
        if (!this.dayOfMonthFound) {
            boolean tryParseDayOfMonth = tryParseDayOfMonth(charSequence, i10, i11);
            this.dayOfMonthFound = tryParseDayOfMonth;
            if (tryParseDayOfMonth) {
                return this.timeFound && this.monthFound && this.yearFound;
            }
        }
        if (!this.monthFound) {
            boolean tryParseMonth = tryParseMonth(charSequence, i10, i11);
            this.monthFound = tryParseMonth;
            if (tryParseMonth) {
                return this.timeFound && this.dayOfMonthFound && this.yearFound;
            }
        }
        if (!this.yearFound) {
            this.yearFound = tryParseYear(charSequence, i10, i11);
        }
        return this.timeFound && this.dayOfMonthFound && this.monthFound && this.yearFound;
    }

    private boolean tryParseDayOfMonth(CharSequence charSequence, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 == 1) {
            char charAt = charSequence.charAt(i10);
            if (!isDigit(charAt)) {
                return false;
            }
            this.dayOfMonth = getNumericalValue(charAt);
            return true;
        } else if (i12 != 2) {
            return false;
        } else {
            char charAt2 = charSequence.charAt(i10);
            char charAt3 = charSequence.charAt(i10 + 1);
            if (!isDigit(charAt2) || !isDigit(charAt3)) {
                return false;
            }
            this.dayOfMonth = (getNumericalValue(charAt2) * 10) + getNumericalValue(charAt3);
            return true;
        }
    }

    private boolean tryParseMonth(CharSequence charSequence, int i10, int i11) {
        int i12;
        if (i11 - i10 != 3) {
            return false;
        }
        char lowerCase = AsciiString.toLowerCase(charSequence.charAt(i10));
        char lowerCase2 = AsciiString.toLowerCase(charSequence.charAt(i10 + 1));
        char lowerCase3 = AsciiString.toLowerCase(charSequence.charAt(i10 + 2));
        if (lowerCase == 'j' && lowerCase2 == 'a' && lowerCase3 == 'n') {
            this.month = 0;
        } else if (lowerCase == 'f' && lowerCase2 == 'e' && lowerCase3 == 'b') {
            this.month = 1;
        } else if (lowerCase == 'm' && lowerCase2 == 'a' && lowerCase3 == 'r') {
            this.month = 2;
        } else if (lowerCase == 'a' && lowerCase2 == 'p' && lowerCase3 == 'r') {
            this.month = 3;
        } else {
            if (lowerCase == 'm' && lowerCase2 == 'a' && lowerCase3 == 'y') {
                i12 = 4;
            } else if (lowerCase == 'j' && lowerCase2 == 'u' && lowerCase3 == 'n') {
                i12 = 5;
            } else if (lowerCase == 'j' && lowerCase2 == 'u' && lowerCase3 == 'l') {
                i12 = 6;
            } else if (lowerCase == 'a' && lowerCase2 == 'u' && lowerCase3 == 'g') {
                i12 = 7;
            } else if (lowerCase == 's' && lowerCase2 == 'e' && lowerCase3 == 'p') {
                i12 = 8;
            } else if (lowerCase == 'o' && lowerCase2 == 'c' && lowerCase3 == 't') {
                i12 = 9;
            } else if (lowerCase == 'n' && lowerCase2 == 'o' && lowerCase3 == 'v') {
                i12 = 10;
            } else if (lowerCase != 'd' || lowerCase2 != 'e' || lowerCase3 != 'c') {
                return false;
            } else {
                i12 = 11;
            }
            this.month = i12;
        }
        return true;
    }

    private boolean tryParseTime(CharSequence charSequence, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 >= 5 && i12 <= 8) {
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i10 < i11) {
                char charAt = charSequence.charAt(i10);
                if (isDigit(charAt)) {
                    i17 = (i17 * 10) + getNumericalValue(charAt);
                    i16++;
                    if (i16 > 2) {
                        return false;
                    }
                } else if (charAt != ':' || i16 == 0) {
                    return false;
                } else {
                    if (i18 != 0) {
                        if (i18 != 1) {
                            return false;
                        }
                        i15 = i17;
                        i17 = i14;
                    }
                    i18++;
                    i16 = 0;
                    i14 = i17;
                    i17 = 0;
                }
                i10++;
            }
            if (i16 > 0) {
                i13 = i17;
            }
            if (i14 >= 0 && i15 >= 0 && i13 >= 0) {
                this.hours = i14;
                this.minutes = i15;
                this.seconds = i13;
                return true;
            }
        }
        return false;
    }

    private boolean tryParseYear(CharSequence charSequence, int i10, int i11) {
        char charAt;
        int numericalValue;
        int i12 = i11 - i10;
        if (i12 == 2) {
            char charAt2 = charSequence.charAt(i10);
            charAt = charSequence.charAt(i10 + 1);
            if (!isDigit(charAt2) || !isDigit(charAt)) {
                return false;
            }
            numericalValue = getNumericalValue(charAt2) * 10;
        } else if (i12 != 4) {
            return false;
        } else {
            char charAt3 = charSequence.charAt(i10);
            char charAt4 = charSequence.charAt(i10 + 1);
            char charAt5 = charSequence.charAt(i10 + 2);
            charAt = charSequence.charAt(i10 + 3);
            if (!isDigit(charAt3) || !isDigit(charAt4) || !isDigit(charAt5) || !isDigit(charAt)) {
                return false;
            }
            numericalValue = (getNumericalValue(charAt3) * 1000) + (getNumericalValue(charAt4) * 100) + (getNumericalValue(charAt5) * 10);
        }
        this.year = numericalValue + getNumericalValue(charAt);
        return true;
    }

    public void reset() {
        this.timeFound = false;
        this.hours = -1;
        this.minutes = -1;
        this.seconds = -1;
        this.dayOfMonthFound = false;
        this.dayOfMonth = -1;
        this.monthFound = false;
        this.month = -1;
        this.yearFound = false;
        this.year = -1;
        this.cal.clear();
        this.f87871sb.setLength(0);
    }
}
