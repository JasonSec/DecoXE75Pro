package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.i;
import vo.o;

public class j0 {

    /* renamed from: a  reason: collision with root package name */
    private static final long f100011a = 4294967295L;

    /* renamed from: b  reason: collision with root package name */
    static final int[] f100012b = {-1, -1, -1, 0, 0, 0, 1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f100013c = {1, 0, 0, -2, -1, -1, -2, 1, -2, 1, -2, 1, 1, -2, 2, -2};

    /* renamed from: d  reason: collision with root package name */
    private static final int f100014d = -1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f100015e = Integer.MAX_VALUE;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (i.b(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && i.w(iArr3, f100012b))) {
            d(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.a(16, iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && o.X(16, iArr3, f100013c))) {
            o.b1(16, f100013c, iArr3);
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (o.Z(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && i.w(iArr2, f100012b))) {
            d(iArr2);
        }
    }

    private static void d(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j12;
            long j13 = (j12 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j13;
            j11 = j13 >> 32;
        }
        long j14 = j11 + ((((long) iArr[3]) & 4294967295L) - 1);
        iArr[3] = (int) j14;
        long j15 = j14 >> 32;
        if (j15 != 0) {
            long j16 = j15 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j16;
            long j17 = (j16 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j17;
            j15 = j17 >> 32;
        }
        long j18 = j15 + ((((long) iArr[6]) & 4294967295L) - 1);
        iArr[6] = (int) j18;
        iArr[7] = (int) ((j18 >> 32) + (4294967295L & ((long) iArr[7])) + 1);
    }

    public static int[] e(BigInteger bigInteger) {
        int[] s10 = i.s(bigInteger);
        if (s10[7] == -1) {
            int[] iArr = f100012b;
            if (i.w(s10, iArr)) {
                i.T(iArr, s10);
            }
        }
        return s10;
    }

    public static void f(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            o.t0(8, iArr, 0, iArr2);
        } else {
            o.q0(8, iArr2, i.b(iArr, f100012b, iArr2));
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        c.b(f100012b, iArr, iArr2);
    }

    public static int h(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void i(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] n10 = i.n();
        i.C(iArr, iArr2, n10);
        n(n10, iArr3);
    }

    public static void j(int[] iArr, int[] iArr2, int[] iArr3) {
        if (i.H(iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && o.X(16, iArr3, f100013c))) {
            o.b1(16, f100013c, iArr3);
        }
    }

    public static void k(int[] iArr, int[] iArr2) {
        if (h(iArr) != 0) {
            int[] iArr3 = f100012b;
            i.Q(iArr3, iArr3, iArr2);
            return;
        }
        i.Q(f100012b, iArr, iArr2);
    }

    public static void l(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[32];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 8);
        } while (o.f0(8, iArr, f100012b) == 0);
    }

    public static void m(SecureRandom secureRandom, int[] iArr) {
        do {
            l(secureRandom, iArr);
        } while (h(iArr) != 0);
    }

    public static void n(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j10 = ((long) iArr[9]) & 4294967295L;
        long j11 = ((long) iArr[10]) & 4294967295L;
        long j12 = ((long) iArr[11]) & 4294967295L;
        long j13 = ((long) iArr[12]) & 4294967295L;
        long j14 = ((long) iArr[13]) & 4294967295L;
        long j15 = ((long) iArr[14]) & 4294967295L;
        long j16 = ((long) iArr[15]) & 4294967295L;
        long j17 = (((long) iArr[8]) & 4294967295L) - 6;
        long j18 = j17 + j10;
        long j19 = j10 + j11;
        long j20 = (j11 + j12) - j16;
        long j21 = j12 + j13;
        long j22 = j13 + j14;
        long j23 = j14 + j15;
        long j24 = j15 + j16;
        long j25 = j23 - j18;
        long j26 = j17;
        long j27 = (((((long) iArr[0]) & 4294967295L) - j21) - j25) + 0;
        iArr3[0] = (int) j27;
        long j28 = (j27 >> 32) + ((((((long) iArr[1]) & 4294967295L) + j19) - j22) - j24);
        iArr3[1] = (int) j28;
        long j29 = (j28 >> 32) + (((((long) iArr[2]) & 4294967295L) + j20) - j23);
        iArr3[2] = (int) j29;
        long j30 = (j29 >> 32) + ((((((long) iArr[3]) & 4294967295L) + (j21 << 1)) + j25) - j24);
        iArr3[3] = (int) j30;
        long j31 = (j30 >> 32) + ((((((long) iArr[4]) & 4294967295L) + (j22 << 1)) + j15) - j19);
        iArr3[4] = (int) j31;
        long j32 = (j31 >> 32) + (((((long) iArr[5]) & 4294967295L) + (j23 << 1)) - j20);
        iArr3[5] = (int) j32;
        long j33 = (j32 >> 32) + (((long) iArr[6]) & 4294967295L) + (j24 << 1) + j25;
        iArr3[6] = (int) j33;
        long j34 = (j33 >> 32) + (((((((long) iArr[7]) & 4294967295L) + (j16 << 1)) + j26) - j20) - j22);
        iArr3[7] = (int) j34;
        o((int) ((j34 >> 32) + 6), iArr3);
    }

    public static void o(int i10, int[] iArr) {
        long j10;
        if (i10 != 0) {
            long j11 = ((long) i10) & 4294967295L;
            long j12 = (((long) iArr[0]) & 4294967295L) + j11 + 0;
            iArr[0] = (int) j12;
            long j13 = j12 >> 32;
            if (j13 != 0) {
                long j14 = j13 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j14;
                long j15 = (j14 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j15;
                j13 = j15 >> 32;
            }
            long j16 = j13 + ((((long) iArr[3]) & 4294967295L) - j11);
            iArr[3] = (int) j16;
            long j17 = j16 >> 32;
            if (j17 != 0) {
                long j18 = j17 + (((long) iArr[4]) & 4294967295L);
                iArr[4] = (int) j18;
                long j19 = (j18 >> 32) + (((long) iArr[5]) & 4294967295L);
                iArr[5] = (int) j19;
                j17 = j19 >> 32;
            }
            long j20 = j17 + ((((long) iArr[6]) & 4294967295L) - j11);
            iArr[6] = (int) j20;
            long j21 = (j20 >> 32) + (4294967295L & ((long) iArr[7])) + j11;
            iArr[7] = (int) j21;
            j10 = j21 >> 32;
        } else {
            j10 = 0;
        }
        if (j10 != 0 || (iArr[7] == -1 && i.w(iArr, f100012b))) {
            d(iArr);
        }
    }

    public static void p(int[] iArr, int[] iArr2) {
        int[] n10 = i.n();
        i.O(iArr, n10);
        n(n10, iArr2);
    }

    public static void q(int[] iArr, int i10, int[] iArr2) {
        int[] n10 = i.n();
        i.O(iArr, n10);
        while (true) {
            n(n10, iArr2);
            i10--;
            if (i10 > 0) {
                i.O(iArr2, n10);
            } else {
                return;
            }
        }
    }

    private static void r(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) - 1;
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j12;
            long j13 = (j12 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j13;
            j11 = j13 >> 32;
        }
        long j14 = j11 + (((long) iArr[3]) & 4294967295L) + 1;
        iArr[3] = (int) j14;
        long j15 = j14 >> 32;
        if (j15 != 0) {
            long j16 = j15 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j16;
            long j17 = (j16 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j17;
            j15 = j17 >> 32;
        }
        long j18 = j15 + (((long) iArr[6]) & 4294967295L) + 1;
        iArr[6] = (int) j18;
        iArr[7] = (int) ((j18 >> 32) + ((4294967295L & ((long) iArr[7])) - 1));
    }

    public static void s(int[] iArr, int[] iArr2, int[] iArr3) {
        if (i.Q(iArr, iArr2, iArr3) != 0) {
            r(iArr3);
        }
    }

    public static void t(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(16, iArr, iArr2, iArr3) != 0) {
            o.n(16, f100013c, iArr3);
        }
    }

    public static void u(int[] iArr, int[] iArr2) {
        if (o.C0(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && i.w(iArr2, f100012b))) {
            d(iArr2);
        }
    }
}
