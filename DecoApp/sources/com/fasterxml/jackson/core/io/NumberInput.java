package com.fasterxml.jackson.core.io;

import java.math.BigDecimal;

public final class NumberInput {
    static final long L_BILLION = 1000000000;
    static final String MAX_LONG_STR = String.valueOf(Long.MAX_VALUE);
    static final String MIN_LONG_STR_NO_SIGN = String.valueOf(Long.MIN_VALUE).substring(1);
    public static final String NASTY_SMALL_DOUBLE = "2.2250738585072012e-308";

    private static NumberFormatException _badBD(String str) {
        return new NumberFormatException("Value \"" + str + "\" can not be represented as BigDecimal");
    }

    public static boolean inLongRange(String str, boolean z10) {
        String str2 = z10 ? MIN_LONG_STR_NO_SIGN : MAX_LONG_STR;
        int length = str2.length();
        int length2 = str.length();
        if (length2 < length) {
            return true;
        }
        if (length2 > length) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            int charAt = str.charAt(i10) - str2.charAt(i10);
            if (charAt != 0) {
                return charAt < 0;
            }
        }
        return true;
    }

    public static boolean inLongRange(char[] cArr, int i10, int i11, boolean z10) {
        String str = z10 ? MIN_LONG_STR_NO_SIGN : MAX_LONG_STR;
        int length = str.length();
        if (i11 < length) {
            return true;
        }
        if (i11 > length) {
            return false;
        }
        for (int i12 = 0; i12 < length; i12++) {
            int charAt = cArr[i10 + i12] - str.charAt(i12);
            if (charAt != 0) {
                return charAt < 0;
            }
        }
        return true;
    }

    public static double parseAsDouble(String str, double d10) {
        if (str == null) {
            return d10;
        }
        String trim = str.trim();
        if (trim.length() == 0) {
            return d10;
        }
        try {
            return parseDouble(trim);
        } catch (NumberFormatException unused) {
            return d10;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r5 = r5.trim();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int parseAsInt(java.lang.String r5, int r6) {
        /*
            if (r5 != 0) goto L_0x0003
            return r6
        L_0x0003:
            java.lang.String r5 = r5.trim()
            int r0 = r5.length()
            if (r0 != 0) goto L_0x000e
            return r6
        L_0x000e:
            r1 = 0
            if (r0 <= 0) goto L_0x0028
            char r2 = r5.charAt(r1)
            r3 = 43
            r4 = 1
            if (r2 != r3) goto L_0x0023
            java.lang.String r5 = r5.substring(r4)
            int r0 = r5.length()
            goto L_0x0028
        L_0x0023:
            r3 = 45
            if (r2 != r3) goto L_0x0028
            r1 = r4
        L_0x0028:
            if (r1 >= r0) goto L_0x0041
            char r2 = r5.charAt(r1)
            r3 = 57
            if (r2 > r3) goto L_0x003a
            r3 = 48
            if (r2 >= r3) goto L_0x0037
            goto L_0x003a
        L_0x0037:
            int r1 = r1 + 1
            goto L_0x0028
        L_0x003a:
            double r5 = parseDouble(r5)     // Catch:{ NumberFormatException -> 0x0040 }
            int r5 = (int) r5
            return r5
        L_0x0040:
            return r6
        L_0x0041:
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ NumberFormatException -> 0x0046 }
            return r5
        L_0x0046:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.NumberInput.parseAsInt(java.lang.String, int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r5 = r5.trim();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long parseAsLong(java.lang.String r5, long r6) {
        /*
            if (r5 != 0) goto L_0x0003
            return r6
        L_0x0003:
            java.lang.String r5 = r5.trim()
            int r0 = r5.length()
            if (r0 != 0) goto L_0x000e
            return r6
        L_0x000e:
            r1 = 0
            if (r0 <= 0) goto L_0x0028
            char r2 = r5.charAt(r1)
            r3 = 43
            r4 = 1
            if (r2 != r3) goto L_0x0023
            java.lang.String r5 = r5.substring(r4)
            int r0 = r5.length()
            goto L_0x0028
        L_0x0023:
            r3 = 45
            if (r2 != r3) goto L_0x0028
            r1 = r4
        L_0x0028:
            if (r1 >= r0) goto L_0x0041
            char r2 = r5.charAt(r1)
            r3 = 57
            if (r2 > r3) goto L_0x003a
            r3 = 48
            if (r2 >= r3) goto L_0x0037
            goto L_0x003a
        L_0x0037:
            int r1 = r1 + 1
            goto L_0x0028
        L_0x003a:
            double r5 = parseDouble(r5)     // Catch:{ NumberFormatException -> 0x0040 }
            long r5 = (long) r5
            return r5
        L_0x0040:
            return r6
        L_0x0041:
            long r5 = java.lang.Long.parseLong(r5)     // Catch:{ NumberFormatException -> 0x0046 }
            return r5
        L_0x0046:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.NumberInput.parseAsLong(java.lang.String, long):long");
    }

    public static BigDecimal parseBigDecimal(String str) throws NumberFormatException {
        try {
            return new BigDecimal(str);
        } catch (NumberFormatException unused) {
            throw _badBD(str);
        }
    }

    public static BigDecimal parseBigDecimal(char[] cArr) throws NumberFormatException {
        return parseBigDecimal(cArr, 0, cArr.length);
    }

    public static BigDecimal parseBigDecimal(char[] cArr, int i10, int i11) throws NumberFormatException {
        try {
            return new BigDecimal(cArr, i10, i11);
        } catch (NumberFormatException unused) {
            throw _badBD(new String(cArr, i10, i11));
        }
    }

    public static double parseDouble(String str) throws NumberFormatException {
        if (NASTY_SMALL_DOUBLE.equals(str)) {
            return Double.MIN_VALUE;
        }
        return Double.parseDouble(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0072, code lost:
        return java.lang.Integer.parseInt(r8);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int parseInt(java.lang.String r8) {
        /*
            r0 = 0
            char r1 = r8.charAt(r0)
            int r2 = r8.length()
            r3 = 45
            r4 = 1
            if (r1 != r3) goto L_0x000f
            r0 = r4
        L_0x000f:
            r3 = 10
            if (r0 == 0) goto L_0x0023
            if (r2 == r4) goto L_0x001e
            if (r2 <= r3) goto L_0x0018
            goto L_0x001e
        L_0x0018:
            char r1 = r8.charAt(r4)
            r4 = 2
            goto L_0x002c
        L_0x001e:
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        L_0x0023:
            r5 = 9
            if (r2 <= r5) goto L_0x002c
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        L_0x002c:
            r5 = 57
            if (r1 > r5) goto L_0x0081
            r6 = 48
            if (r1 >= r6) goto L_0x0035
            goto L_0x0081
        L_0x0035:
            int r1 = r1 - r6
            if (r4 >= r2) goto L_0x007d
            int r7 = r4 + 1
            char r4 = r8.charAt(r4)
            if (r4 > r5) goto L_0x0078
            if (r4 >= r6) goto L_0x0043
            goto L_0x0078
        L_0x0043:
            int r1 = r1 * 10
            int r4 = r4 - r6
            int r1 = r1 + r4
            if (r7 >= r2) goto L_0x007d
            int r4 = r7 + 1
            char r7 = r8.charAt(r7)
            if (r7 > r5) goto L_0x0073
            if (r7 >= r6) goto L_0x0054
            goto L_0x0073
        L_0x0054:
            int r1 = r1 * 10
            int r7 = r7 - r6
            int r1 = r1 + r7
            if (r4 >= r2) goto L_0x007d
        L_0x005a:
            int r7 = r4 + 1
            char r4 = r8.charAt(r4)
            if (r4 > r5) goto L_0x006e
            if (r4 >= r6) goto L_0x0065
            goto L_0x006e
        L_0x0065:
            int r1 = r1 * r3
            int r4 = r4 + -48
            int r1 = r1 + r4
            if (r7 < r2) goto L_0x006c
            goto L_0x007d
        L_0x006c:
            r4 = r7
            goto L_0x005a
        L_0x006e:
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        L_0x0073:
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        L_0x0078:
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        L_0x007d:
            if (r0 == 0) goto L_0x0080
            int r1 = -r1
        L_0x0080:
            return r1
        L_0x0081:
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.NumberInput.parseInt(java.lang.String):int");
    }

    public static int parseInt(char[] cArr, int i10, int i11) {
        int i12 = cArr[i10] - '0';
        if (i11 > 4) {
            int i13 = i10 + 1;
            int i14 = i13 + 1;
            int i15 = i14 + 1;
            i10 = i15 + 1;
            i12 = (((((((i12 * 10) + (cArr[i13] - '0')) * 10) + (cArr[i14] - '0')) * 10) + (cArr[i15] - '0')) * 10) + (cArr[i10] - '0');
            i11 -= 4;
            if (i11 > 4) {
                int i16 = i10 + 1;
                int i17 = i16 + 1;
                int i18 = i17 + 1;
                return (((((((i12 * 10) + (cArr[i16] - '0')) * 10) + (cArr[i17] - '0')) * 10) + (cArr[i18] - '0')) * 10) + (cArr[i18 + 1] - '0');
            }
        }
        if (i11 <= 1) {
            return i12;
        }
        int i19 = i10 + 1;
        int i20 = (i12 * 10) + (cArr[i19] - '0');
        if (i11 <= 2) {
            return i20;
        }
        int i21 = i19 + 1;
        int i22 = (i20 * 10) + (cArr[i21] - '0');
        return i11 > 3 ? (i22 * 10) + (cArr[i21 + 1] - '0') : i22;
    }

    public static long parseLong(String str) {
        return str.length() <= 9 ? (long) parseInt(str) : Long.parseLong(str);
    }

    public static long parseLong(char[] cArr, int i10, int i11) {
        int i12 = i11 - 9;
        return (((long) parseInt(cArr, i10, i12)) * L_BILLION) + ((long) parseInt(cArr, i10 + i12, 9));
    }
}
