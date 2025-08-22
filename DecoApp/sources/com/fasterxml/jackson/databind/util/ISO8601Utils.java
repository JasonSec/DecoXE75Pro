package com.fasterxml.jackson.databind.util;

import java.io.PrintStream;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import org.apache.commons.codec.language.l;
import org.bouncycastle.pqc.math.linearalgebra.w;

public class ISO8601Utils {
    @Deprecated
    private static final String GMT_ID = "GMT";
    @Deprecated
    private static final TimeZone TIMEZONE_GMT = TimeZone.getTimeZone(GMT_ID);
    private static final TimeZone TIMEZONE_UTC;
    private static final TimeZone TIMEZONE_Z;
    private static final String UTC_ID = "UTC";

    static {
        TimeZone timeZone = TimeZone.getTimeZone(UTC_ID);
        TIMEZONE_UTC = timeZone;
        TIMEZONE_Z = timeZone;
    }

    private static boolean checkOffset(String str, int i10, char c10) {
        return i10 < str.length() && str.charAt(i10) == c10;
    }

    public static String format(Date date) {
        return format(date, false, TIMEZONE_UTC);
    }

    public static String format(Date date, boolean z10) {
        return format(date, z10, TIMEZONE_UTC);
    }

    public static String format(Date date, boolean z10, TimeZone timeZone) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, Locale.US);
        gregorianCalendar.setTime(date);
        StringBuilder sb2 = new StringBuilder(19 + (z10 ? 4 : 0) + (timeZone.getRawOffset() == 0 ? 1 : 6));
        padInt(sb2, gregorianCalendar.get(1), 4);
        char c10 = l.f94698d;
        sb2.append(l.f94698d);
        padInt(sb2, gregorianCalendar.get(2) + 1, 2);
        sb2.append(l.f94698d);
        padInt(sb2, gregorianCalendar.get(5), 2);
        sb2.append('T');
        padInt(sb2, gregorianCalendar.get(11), 2);
        sb2.append(':');
        padInt(sb2, gregorianCalendar.get(12), 2);
        sb2.append(':');
        padInt(sb2, gregorianCalendar.get(13), 2);
        if (z10) {
            sb2.append('.');
            padInt(sb2, gregorianCalendar.get(14), 3);
        }
        int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
        if (offset != 0) {
            int i10 = offset / 60000;
            int abs = Math.abs(i10 / 60);
            int abs2 = Math.abs(i10 % 60);
            if (offset >= 0) {
                c10 = '+';
            }
            sb2.append(c10);
            padInt(sb2, abs, 2);
            sb2.append(':');
            padInt(sb2, abs2, 2);
        } else {
            sb2.append(w.f102266c);
        }
        return sb2.toString();
    }

    private static int indexOfNonDigit(String str, int i10) {
        while (i10 < str.length()) {
            char charAt = str.charAt(i10);
            if (charAt < '0' || charAt > '9') {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    public static void main(String[] strArr) {
        while (true) {
            long currentTimeMillis = System.currentTimeMillis();
            int test1 = test1(250000, 3);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            PrintStream printStream = System.out;
            printStream.println("Pow (" + test1 + ") -> " + currentTimeMillis2 + " ms");
            long currentTimeMillis3 = System.currentTimeMillis();
            int test2 = test2(250000, 3);
            long currentTimeMillis4 = System.currentTimeMillis() - currentTimeMillis3;
            PrintStream printStream2 = System.out;
            printStream2.println("Iter (" + test2 + ") -> " + currentTimeMillis4 + " ms");
        }
    }

    private static void padInt(StringBuilder sb2, int i10, int i11) {
        String num = Integer.toString(i10);
        for (int length = i11 - num.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(num);
    }

    /* JADX WARNING: Removed duplicated region for block: B:48:0x00cf A[Catch:{ IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01a3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x019b A[Catch:{ IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01a3 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.Date parse(java.lang.String r17, java.text.ParsePosition r18) throws java.text.ParseException {
        /*
            r1 = r17
            r2 = r18
            int r0 = r18.getIndex()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            int r3 = r0 + 4
            int r0 = parseInt(r1, r0, r3)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r4 = 45
            boolean r5 = checkOffset(r1, r3, r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r5 == 0) goto L_0x0018
            int r3 = r3 + 1
        L_0x0018:
            int r5 = r3 + 2
            int r3 = parseInt(r1, r3, r5)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            boolean r6 = checkOffset(r1, r5, r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r6 == 0) goto L_0x0026
            int r5 = r5 + 1
        L_0x0026:
            int r6 = r5 + 2
            int r5 = parseInt(r1, r5, r6)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r7 = 84
            boolean r7 = checkOffset(r1, r6, r7)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r8 = 1
            if (r7 != 0) goto L_0x0049
            int r9 = r17.length()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r9 > r6) goto L_0x0049
            java.util.GregorianCalendar r4 = new java.util.GregorianCalendar     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            int r3 = r3 - r8
            r4.<init>(r0, r3, r5)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r2.setIndex(r6)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.util.Date r0 = r4.getTime()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            return r0
        L_0x0049:
            r9 = 43
            r10 = 90
            r12 = 2
            if (r7 == 0) goto L_0x00c5
            int r6 = r6 + 1
            int r7 = r6 + 2
            int r6 = parseInt(r1, r6, r7)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r13 = 58
            boolean r14 = checkOffset(r1, r7, r13)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r14 == 0) goto L_0x0062
            int r7 = r7 + 1
        L_0x0062:
            int r14 = r7 + 2
            int r7 = parseInt(r1, r7, r14)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            boolean r13 = checkOffset(r1, r14, r13)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r13 == 0) goto L_0x0070
            int r14 = r14 + 1
        L_0x0070:
            int r13 = r17.length()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r13 <= r14) goto L_0x00c0
            char r13 = r1.charAt(r14)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r13 == r10) goto L_0x00c0
            if (r13 == r9) goto L_0x00c0
            if (r13 == r4) goto L_0x00c0
            int r13 = r14 + 2
            int r14 = parseInt(r1, r14, r13)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r15 = 59
            if (r14 <= r15) goto L_0x0090
            r15 = 63
            if (r14 >= r15) goto L_0x0090
            r14 = 59
        L_0x0090:
            r15 = 46
            boolean r15 = checkOffset(r1, r13, r15)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r15 == 0) goto L_0x00bb
            int r13 = r13 + 1
            int r15 = r13 + 1
            int r15 = indexOfNonDigit(r1, r15)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            int r11 = r13 + 3
            int r11 = java.lang.Math.min(r15, r11)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            int r16 = parseInt(r1, r13, r11)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            int r11 = r11 - r13
            if (r11 == r8) goto L_0x00b3
            if (r11 == r12) goto L_0x00b0
            goto L_0x00b5
        L_0x00b0:
            int r16 = r16 * 10
            goto L_0x00b5
        L_0x00b3:
            int r16 = r16 * 100
        L_0x00b5:
            r11 = r7
            r13 = r16
            r7 = r6
            r6 = r15
            goto L_0x00c9
        L_0x00bb:
            r11 = r7
            r7 = r6
            r6 = r13
            r13 = 0
            goto L_0x00c9
        L_0x00c0:
            r11 = r7
            r13 = 0
            r7 = r6
            r6 = r14
            goto L_0x00c8
        L_0x00c5:
            r7 = 0
            r11 = 0
            r13 = 0
        L_0x00c8:
            r14 = 0
        L_0x00c9:
            int r15 = r17.length()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r15 <= r6) goto L_0x019b
            char r15 = r1.charAt(r6)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r15 != r10) goto L_0x00da
            java.util.TimeZone r4 = TIMEZONE_Z     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            int r6 = r6 + r8
            goto L_0x016a
        L_0x00da:
            if (r15 == r9) goto L_0x00fb
            if (r15 != r4) goto L_0x00df
            goto L_0x00fb
        L_0x00df:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r3.<init>()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.String r4 = "Invalid time zone indicator '"
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r3.append(r15)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.String r4 = "'"
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.String r3 = r3.toString()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r0.<init>(r3)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
        L_0x00fb:
            java.lang.String r4 = r1.substring(r6)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            int r9 = r4.length()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            int r6 = r6 + r9
            java.lang.String r9 = "+0000"
            boolean r9 = r9.equals(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r9 != 0) goto L_0x0168
            java.lang.String r9 = "+00:00"
            boolean r9 = r9.equals(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r9 == 0) goto L_0x0115
            goto L_0x0168
        L_0x0115:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r9.<init>()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.String r10 = "GMT"
            r9.append(r10)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r9.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.String r4 = r9.toString()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.util.TimeZone r9 = java.util.TimeZone.getTimeZone(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.String r10 = r9.getID()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            boolean r15 = r10.equals(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r15 != 0) goto L_0x0166
            java.lang.String r15 = ":"
            java.lang.String r12 = ""
            java.lang.String r10 = r10.replace(r15, r12)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            boolean r10 = r10.equals(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            if (r10 == 0) goto L_0x0143
            goto L_0x0166
        L_0x0143:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r3.<init>()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.String r5 = "Mismatching time zone indicator: "
            r3.append(r5)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.String r4 = " given, resolves to "
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.String r4 = r9.getID()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r3.append(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.String r3 = r3.toString()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r0.<init>(r3)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
        L_0x0166:
            r4 = r9
            goto L_0x016a
        L_0x0168:
            java.util.TimeZone r4 = TIMEZONE_Z     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
        L_0x016a:
            java.util.GregorianCalendar r9 = new java.util.GregorianCalendar     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r9.<init>(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r4 = 0
            r9.setLenient(r4)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r9.set(r8, r0)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            int r3 = r3 - r8
            r0 = 2
            r9.set(r0, r3)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r0 = 5
            r9.set(r0, r5)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r0 = 11
            r9.set(r0, r7)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r0 = 12
            r9.set(r0, r11)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r0 = 13
            r9.set(r0, r14)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r0 = 14
            r9.set(r0, r13)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            r2.setIndex(r6)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.util.Date r0 = r9.getTime()     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            return r0
        L_0x019b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            java.lang.String r3 = "No time zone indicator"
            r0.<init>(r3)     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
            throw r0     // Catch:{ IndexOutOfBoundsException -> 0x01a7, NumberFormatException -> 0x01a5, IllegalArgumentException -> 0x01a3 }
        L_0x01a3:
            r0 = move-exception
            goto L_0x01a8
        L_0x01a5:
            r0 = move-exception
            goto L_0x01a8
        L_0x01a7:
            r0 = move-exception
        L_0x01a8:
            if (r1 != 0) goto L_0x01ac
            r1 = 0
            goto L_0x01c0
        L_0x01ac:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = 34
            r3.append(r4)
            r3.append(r1)
            r3.append(r4)
            java.lang.String r1 = r3.toString()
        L_0x01c0:
            java.lang.String r3 = r0.getMessage()
            if (r3 == 0) goto L_0x01cc
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x01ea
        L_0x01cc:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "("
            r3.append(r4)
            java.lang.Class r4 = r0.getClass()
            java.lang.String r4 = r4.getName()
            r3.append(r4)
            java.lang.String r4 = ")"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
        L_0x01ea:
            java.text.ParseException r4 = new java.text.ParseException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Failed to parse date "
            r5.append(r6)
            r5.append(r1)
            java.lang.String r1 = ": "
            r5.append(r1)
            r5.append(r3)
            java.lang.String r1 = r5.toString()
            int r2 = r18.getIndex()
            r4.<init>(r1, r2)
            r4.initCause(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.util.ISO8601Utils.parse(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    private static int parseInt(String str, int i10, int i11) throws NumberFormatException {
        int i12;
        int i13;
        if (i10 < 0 || i11 > str.length() || i10 > i11) {
            throw new NumberFormatException(str);
        }
        if (i10 < i11) {
            i13 = i10 + 1;
            int digit = Character.digit(str.charAt(i10), 10);
            if (digit >= 0) {
                i12 = -digit;
            } else {
                throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
            }
        } else {
            i12 = 0;
            i13 = i10;
        }
        while (i13 < i11) {
            int i14 = i13 + 1;
            int digit2 = Character.digit(str.charAt(i13), 10);
            if (digit2 >= 0) {
                i12 = (i12 * 10) - digit2;
                i13 = i14;
            } else {
                throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
            }
        }
        return -i12;
    }

    static int test1(int i10, int i11) {
        int i12 = 3;
        while (true) {
            i10--;
            if (i10 < 0) {
                return i12;
            }
            i12 = (int) Math.pow(10.0d, (double) i11);
        }
    }

    static int test2(int i10, int i11) {
        int i12 = 3;
        while (true) {
            i10--;
            if (i10 < 0) {
                return i12;
            }
            i12 = 10;
            int i13 = i11;
            while (true) {
                i13--;
                if (i13 > 0) {
                    i12 *= 10;
                }
            }
        }
    }

    @Deprecated
    public static TimeZone timeZoneGMT() {
        return TIMEZONE_GMT;
    }
}
