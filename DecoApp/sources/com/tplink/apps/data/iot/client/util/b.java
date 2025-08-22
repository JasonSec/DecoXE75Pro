package com.tplink.apps.data.iot.client.util;

import java.math.BigInteger;

public class b {

    /* renamed from: a  reason: collision with root package name */
    static final char[] f28408a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    public static int a(long j10, long j11) {
        return Long.compare(j10 - Long.MIN_VALUE, j11 - Long.MIN_VALUE);
    }

    static int b(long j10, int i10, char[] cArr, int i11, int i12) {
        int i13 = (1 << i10) - 1;
        do {
            i12--;
            cArr[i11 + i12] = f28408a[((int) j10) & i13];
            j10 >>>= i10;
            if (j10 == 0) {
                break;
            }
        } while (i12 > 0);
        return i12;
    }

    public static long c(String str) throws NumberFormatException {
        return d(str, 10);
    }

    public static long d(String str, int i10) throws NumberFormatException {
        if (str != null) {
            int length = str.length();
            if (length <= 0) {
                throw new NumberFormatException("For input string: \"" + str + "\"");
            } else if (str.charAt(0) == '-') {
                throw new NumberFormatException(String.format("Illegal leading minus sign on unsigned string %s.", new Object[]{str}));
            } else if (length <= 12 || (i10 == 10 && length <= 18)) {
                return Long.parseLong(str, i10);
            } else {
                int i11 = length - 1;
                long parseLong = Long.parseLong(str.substring(0, i11), i10);
                int digit = Character.digit(str.charAt(i11), i10);
                if (digit >= 0) {
                    long j10 = (((long) i10) * parseLong) + ((long) digit);
                    if (a(j10, parseLong) >= 0) {
                        return j10;
                    }
                    throw new NumberFormatException(String.format("String value %s exceeds range of unsigned long.", new Object[]{str}));
                }
                throw new NumberFormatException("Bad digit at end of " + str);
            }
        } else {
            throw new NumberFormatException("null");
        }
    }

    private static BigInteger e(long j10) {
        return j10 >= 0 ? BigInteger.valueOf(j10) : BigInteger.valueOf(f((int) (j10 >>> 32))).shiftLeft(32).add(BigInteger.valueOf(f((int) j10)));
    }

    public static long f(int i10) {
        return ((long) i10) & 4294967295L;
    }

    public static String g(long j10) {
        return h(j10, 10);
    }

    public static String h(long j10, int i10) {
        if (j10 >= 0) {
            return Long.toString(j10, i10);
        }
        if (i10 == 2) {
            return Long.toBinaryString(j10);
        }
        if (i10 == 4) {
            return i(j10, 2);
        }
        if (i10 == 8) {
            return Long.toOctalString(j10);
        }
        if (i10 != 10) {
            return i10 != 16 ? i10 != 32 ? e(j10).toString(i10) : i(j10, 5) : Long.toHexString(j10);
        }
        long j11 = (j10 >>> 1) / 5;
        return Long.toString(j11) + (j10 - (10 * j11));
    }

    static String i(long j10, int i10) {
        int max = Math.max(((64 - Long.numberOfLeadingZeros(j10)) + (i10 - 1)) / i10, 1);
        char[] cArr = new char[max];
        b(j10, i10, cArr, 0, max);
        return new String(cArr);
    }
}
