package com.fasterxml.jackson.core.io;

import com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiMostUsedFragment;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import org.apache.commons.codec.language.l;
import org.xbill.DNS.TTL;
import zl.c;

public final class NumberOutput {
    private static int BILLION = 1000000000;
    private static final char[] FULL_3 = new char[4000];
    private static final byte[] FULL_TRIPLETS_B = new byte[4000];
    private static final char[] LEAD_3 = new char[4000];
    private static long MAX_INT_AS_LONG = 2147483647L;
    private static int MILLION = 1000000;
    private static long MIN_INT_AS_LONG = -2147483648L;
    private static final char NC = '\u0000';
    static final String SMALLEST_LONG = String.valueOf(Long.MIN_VALUE);
    private static long TEN_BILLION_L = 10000000000L;
    private static long THOUSAND_L = 1000;
    private static final String[] sSmallIntStrs = {"0", TerminalMeta.ANDROID, "2", "3", TerminalMeta.IPAD, c.f98594b, "6", "7", "8", "9", "10"};
    private static final String[] sSmallIntStrs2 = {DpiMostUsedFragment.M, "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};

    static {
        int i10 = 0;
        int i11 = 0;
        while (i10 < 10) {
            char c10 = (char) (i10 + 48);
            char c11 = i10 == 0 ? 0 : c10;
            int i12 = 0;
            while (i12 < 10) {
                char c12 = (char) (i12 + 48);
                char c13 = (i10 == 0 && i12 == 0) ? 0 : c12;
                for (int i13 = 0; i13 < 10; i13++) {
                    char c14 = (char) (i13 + 48);
                    char[] cArr = LEAD_3;
                    cArr[i11] = c11;
                    int i14 = i11 + 1;
                    cArr[i14] = c13;
                    int i15 = i11 + 2;
                    cArr[i15] = c14;
                    char[] cArr2 = FULL_3;
                    cArr2[i11] = c10;
                    cArr2[i14] = c12;
                    cArr2[i15] = c14;
                    i11 += 4;
                }
                i12++;
            }
            i10++;
        }
        for (int i16 = 0; i16 < 4000; i16++) {
            FULL_TRIPLETS_B[i16] = (byte) FULL_3[i16];
        }
    }

    private static int calcLongStrLength(long j10) {
        int i10 = 10;
        for (long j11 = TEN_BILLION_L; j10 >= j11 && i10 != 19; j11 = (j11 << 1) + (j11 << 3)) {
            i10++;
        }
        return i10;
    }

    private static int full3(int i10, byte[] bArr, int i11) {
        int i12 = i10 << 2;
        int i13 = i11 + 1;
        byte[] bArr2 = FULL_TRIPLETS_B;
        int i14 = i12 + 1;
        bArr[i11] = bArr2[i12];
        int i15 = i13 + 1;
        bArr[i13] = bArr2[i14];
        int i16 = i15 + 1;
        bArr[i15] = bArr2[i14 + 1];
        return i16;
    }

    private static int full3(int i10, char[] cArr, int i11) {
        int i12 = i10 << 2;
        int i13 = i11 + 1;
        char[] cArr2 = FULL_3;
        int i14 = i12 + 1;
        cArr[i11] = cArr2[i12];
        int i15 = i13 + 1;
        cArr[i13] = cArr2[i14];
        int i16 = i15 + 1;
        cArr[i15] = cArr2[i14 + 1];
        return i16;
    }

    private static int leading3(int i10, byte[] bArr, int i11) {
        int i12 = i10 << 2;
        char[] cArr = LEAD_3;
        int i13 = i12 + 1;
        char c10 = cArr[i12];
        if (c10 != 0) {
            bArr[i11] = (byte) c10;
            i11++;
        }
        int i14 = i13 + 1;
        char c11 = cArr[i13];
        if (c11 != 0) {
            bArr[i11] = (byte) c11;
            i11++;
        }
        int i15 = i11 + 1;
        bArr[i11] = (byte) cArr[i14];
        return i15;
    }

    private static int leading3(int i10, char[] cArr, int i11) {
        int i12 = i10 << 2;
        char[] cArr2 = LEAD_3;
        int i13 = i12 + 1;
        char c10 = cArr2[i12];
        if (c10 != 0) {
            cArr[i11] = c10;
            i11++;
        }
        int i14 = i13 + 1;
        char c11 = cArr2[i13];
        if (c11 != 0) {
            cArr[i11] = c11;
            i11++;
        }
        int i15 = i11 + 1;
        cArr[i11] = cArr2[i14];
        return i15;
    }

    public static int outputInt(int i10, byte[] bArr, int i11) {
        int i12;
        if (i10 < 0) {
            if (i10 == Integer.MIN_VALUE) {
                return outputLong((long) i10, bArr, i11);
            }
            bArr[i11] = jcifs.internal.smb1.c.f91087f1;
            i10 = -i10;
            i11++;
        }
        if (r4 >= MILLION) {
            int i13 = BILLION;
            boolean z10 = r4 >= i13;
            if (z10) {
                r4 -= i13;
                if (r4 >= i13) {
                    r4 -= i13;
                    i12 = i11 + 1;
                    bArr[i11] = jcifs.internal.smb1.c.f91090i1;
                } else {
                    i12 = i11 + 1;
                    bArr[i11] = 49;
                }
                i11 = i12;
            }
            int i14 = r4 / 1000;
            int i15 = i14 / 1000;
            return full3(r4 - (i14 * 1000), bArr, full3(i14 - (i15 * 1000), bArr, z10 ? full3(i15, bArr, i11) : leading3(i15, bArr, i11)));
        } else if (r4 >= 1000) {
            int i16 = r4 / 1000;
            return full3(r4 - (i16 * 1000), bArr, leading3(i16, bArr, i11));
        } else if (r4 >= 10) {
            return leading3(r4, bArr, i11);
        } else {
            int i17 = i11 + 1;
            bArr[i11] = (byte) (r4 + 48);
            return i17;
        }
    }

    public static int outputInt(int i10, char[] cArr, int i11) {
        int i12;
        if (i10 < 0) {
            if (i10 == Integer.MIN_VALUE) {
                return outputLong((long) i10, cArr, i11);
            }
            cArr[i11] = l.f94698d;
            i10 = -i10;
            i11++;
        }
        if (r4 >= MILLION) {
            int i13 = BILLION;
            boolean z10 = r4 >= i13;
            if (z10) {
                r4 -= i13;
                if (r4 >= i13) {
                    r4 -= i13;
                    i12 = i11 + 1;
                    cArr[i11] = '2';
                } else {
                    i12 = i11 + 1;
                    cArr[i11] = '1';
                }
                i11 = i12;
            }
            int i14 = r4 / 1000;
            int i15 = i14 / 1000;
            return full3(r4 - (i14 * 1000), cArr, full3(i14 - (i15 * 1000), cArr, z10 ? full3(i15, cArr, i11) : leading3(i15, cArr, i11)));
        } else if (r4 >= 1000) {
            int i16 = r4 / 1000;
            return full3(r4 - (i16 * 1000), cArr, leading3(i16, cArr, i11));
        } else if (r4 >= 10) {
            return leading3(r4, cArr, i11);
        } else {
            int i17 = i11 + 1;
            cArr[i11] = (char) (r4 + 48);
            return i17;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003e, code lost:
        if (r6 <= MAX_INT_AS_LONG) goto L_0x000c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int outputLong(long r6, byte[] r8, int r9) {
        /*
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x003a
            long r0 = MIN_INT_AS_LONG
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0012
        L_0x000c:
            int r6 = (int) r6
            int r6 = outputInt((int) r6, (byte[]) r8, (int) r9)
            return r6
        L_0x0012:
            r0 = -9223372036854775808
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0031
            java.lang.String r6 = SMALLEST_LONG
            int r6 = r6.length()
            r7 = 0
        L_0x001f:
            if (r7 >= r6) goto L_0x0030
            int r0 = r9 + 1
            java.lang.String r1 = SMALLEST_LONG
            char r1 = r1.charAt(r7)
            byte r1 = (byte) r1
            r8[r9] = r1
            int r7 = r7 + 1
            r9 = r0
            goto L_0x001f
        L_0x0030:
            return r9
        L_0x0031:
            int r0 = r9 + 1
            r1 = 45
            r8[r9] = r1
            long r6 = -r6
            r9 = r0
            goto L_0x0041
        L_0x003a:
            long r0 = MAX_INT_AS_LONG
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 > 0) goto L_0x0041
            goto L_0x000c
        L_0x0041:
            int r0 = calcLongStrLength(r6)
            int r0 = r0 + r9
            r1 = r0
        L_0x0047:
            long r2 = MAX_INT_AS_LONG
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x005b
            int r1 = r1 + -3
            long r2 = THOUSAND_L
            long r4 = r6 / r2
            long r2 = r2 * r4
            long r6 = r6 - r2
            int r6 = (int) r6
            full3((int) r6, (byte[]) r8, (int) r1)
            r6 = r4
            goto L_0x0047
        L_0x005b:
            int r6 = (int) r6
        L_0x005c:
            r7 = 1000(0x3e8, float:1.401E-42)
            if (r6 < r7) goto L_0x006c
            int r1 = r1 + -3
            int r7 = r6 / 1000
            int r2 = r7 * 1000
            int r6 = r6 - r2
            full3((int) r6, (byte[]) r8, (int) r1)
            r6 = r7
            goto L_0x005c
        L_0x006c:
            leading3((int) r6, (byte[]) r8, (int) r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.NumberOutput.outputLong(long, byte[], int):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0031, code lost:
        if (r6 <= MAX_INT_AS_LONG) goto L_0x000c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int outputLong(long r6, char[] r8, int r9) {
        /*
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x002d
            long r0 = MIN_INT_AS_LONG
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0012
        L_0x000c:
            int r6 = (int) r6
            int r6 = outputInt((int) r6, (char[]) r8, (int) r9)
            return r6
        L_0x0012:
            r0 = -9223372036854775808
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0024
            java.lang.String r6 = SMALLEST_LONG
            int r7 = r6.length()
            r0 = 0
            r6.getChars(r0, r7, r8, r9)
            int r9 = r9 + r7
            return r9
        L_0x0024:
            int r0 = r9 + 1
            r1 = 45
            r8[r9] = r1
            long r6 = -r6
            r9 = r0
            goto L_0x0034
        L_0x002d:
            long r0 = MAX_INT_AS_LONG
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 > 0) goto L_0x0034
            goto L_0x000c
        L_0x0034:
            int r0 = calcLongStrLength(r6)
            int r0 = r0 + r9
            r1 = r0
        L_0x003a:
            long r2 = MAX_INT_AS_LONG
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x004e
            int r1 = r1 + -3
            long r2 = THOUSAND_L
            long r4 = r6 / r2
            long r2 = r2 * r4
            long r6 = r6 - r2
            int r6 = (int) r6
            full3((int) r6, (char[]) r8, (int) r1)
            r6 = r4
            goto L_0x003a
        L_0x004e:
            int r6 = (int) r6
        L_0x004f:
            r7 = 1000(0x3e8, float:1.401E-42)
            if (r6 < r7) goto L_0x005f
            int r1 = r1 + -3
            int r7 = r6 / 1000
            int r2 = r7 * 1000
            int r6 = r6 - r2
            full3((int) r6, (char[]) r8, (int) r1)
            r6 = r7
            goto L_0x004f
        L_0x005f:
            leading3((int) r6, (char[]) r8, (int) r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.NumberOutput.outputLong(long, char[], int):int");
    }

    public static String toString(double d10) {
        return Double.toString(d10);
    }

    public static String toString(float f10) {
        return Float.toString(f10);
    }

    public static String toString(int i10) {
        String[] strArr = sSmallIntStrs;
        if (i10 < strArr.length) {
            if (i10 >= 0) {
                return strArr[i10];
            }
            int i11 = (-i10) - 1;
            String[] strArr2 = sSmallIntStrs2;
            if (i11 < strArr2.length) {
                return strArr2[i11];
            }
        }
        return Integer.toString(i10);
    }

    public static String toString(long j10) {
        return (j10 > TTL.MAX_VALUE || j10 < -2147483648L) ? Long.toString(j10) : toString((int) j10);
    }
}
