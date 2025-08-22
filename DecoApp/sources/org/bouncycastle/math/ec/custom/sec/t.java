package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.g;
import vo.o;

public class t {

    /* renamed from: a  reason: collision with root package name */
    private static final long f100132a = 4294967295L;

    /* renamed from: b  reason: collision with root package name */
    static final int[] f100133b = {-1, -1, -2, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f100134c = {1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f100135d = {-1, -1, -3, -1, -2, -1, 1, 0, 2};

    /* renamed from: e  reason: collision with root package name */
    private static final int f100136e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f100137f = -1;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.a(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && g.u(iArr3, f100133b))) {
            d(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.a(12, iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && o.X(12, iArr3, f100134c))) {
            int[] iArr4 = f100135d;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(12, iArr3, iArr4.length);
            }
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (o.Z(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && g.u(iArr2, f100133b))) {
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
            j11 = j12 >> 32;
        }
        long j13 = j11 + (4294967295L & ((long) iArr[2])) + 1;
        iArr[2] = (int) j13;
        if ((j13 >> 32) != 0) {
            o.a0(6, iArr, 3);
        }
    }

    public static int[] e(BigInteger bigInteger) {
        int[] q10 = g.q(bigInteger);
        if (q10[5] == -1) {
            int[] iArr = f100133b;
            if (g.u(q10, iArr)) {
                g.P(iArr, q10);
            }
        }
        return q10;
    }

    public static void f(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            o.t0(6, iArr, 0, iArr2);
        } else {
            o.q0(6, iArr2, g.a(iArr, f100133b, iArr2));
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        c.b(f100133b, iArr, iArr2);
    }

    public static int h(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void i(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] l10 = g.l();
        g.A(iArr, iArr2, l10);
        n(l10, iArr3);
    }

    public static void j(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.F(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && o.X(12, iArr3, f100134c))) {
            int[] iArr4 = f100135d;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(12, iArr3, iArr4.length);
            }
        }
    }

    public static void k(int[] iArr, int[] iArr2) {
        if (h(iArr) != 0) {
            int[] iArr3 = f100133b;
            g.M(iArr3, iArr3, iArr2);
            return;
        }
        g.M(f100133b, iArr, iArr2);
    }

    public static void l(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[24];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 6);
        } while (o.f0(6, iArr, f100133b) == 0);
    }

    public static void m(SecureRandom secureRandom, int[] iArr) {
        do {
            l(secureRandom, iArr);
        } while (h(iArr) != 0);
    }

    public static void n(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j10 = ((long) iArr[6]) & 4294967295L;
        long j11 = ((long) iArr[7]) & 4294967295L;
        long j12 = (((long) iArr[10]) & 4294967295L) + j10;
        long j13 = (((long) iArr[11]) & 4294967295L) + j11;
        long j14 = j11;
        long j15 = (((long) iArr[0]) & 4294967295L) + j12 + 0;
        int i10 = (int) j15;
        long j16 = j10;
        long j17 = (j15 >> 32) + (((long) iArr[1]) & 4294967295L) + j13;
        int i11 = (int) j17;
        iArr3[1] = i11;
        long j18 = j12 + (((long) iArr[8]) & 4294967295L);
        long j19 = j13 + (((long) iArr[9]) & 4294967295L);
        long j20 = (j17 >> 32) + (((long) iArr[2]) & 4294967295L) + j18;
        long j21 = j20 & 4294967295L;
        long j22 = (j20 >> 32) + (((long) iArr[3]) & 4294967295L) + j19;
        iArr3[3] = (int) j22;
        long j23 = j18 - j16;
        long j24 = j21;
        long j25 = (j22 >> 32) + (((long) iArr[4]) & 4294967295L) + j23;
        iArr3[4] = (int) j25;
        long j26 = (j25 >> 32) + (((long) iArr[5]) & 4294967295L) + (j19 - j14);
        iArr3[5] = (int) j26;
        long j27 = j26 >> 32;
        long j28 = j24 + j27;
        long j29 = j27 + (((long) i10) & 4294967295L);
        iArr3[0] = (int) j29;
        long j30 = j29 >> 32;
        if (j30 != 0) {
            long j31 = j30 + (4294967295L & ((long) i11));
            iArr3[1] = (int) j31;
            j28 += j31 >> 32;
        }
        iArr3[2] = (int) j28;
        if (((j28 >> 32) != 0 && o.a0(6, iArr3, 3) != 0) || (iArr3[5] == -1 && g.u(iArr3, f100133b))) {
            d(iArr2);
        }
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
                j13 = j14 >> 32;
            }
            long j15 = j13 + (4294967295L & ((long) iArr[2])) + j11;
            iArr[2] = (int) j15;
            j10 = j15 >> 32;
        } else {
            j10 = 0;
        }
        if ((j10 != 0 && o.a0(6, iArr, 3) != 0) || (iArr[5] == -1 && g.u(iArr, f100133b))) {
            d(iArr);
        }
    }

    public static void p(int[] iArr, int[] iArr2) {
        int[] l10 = g.l();
        g.K(iArr, l10);
        n(l10, iArr2);
    }

    public static void q(int[] iArr, int i10, int[] iArr2) {
        int[] l10 = g.l();
        g.K(iArr, l10);
        while (true) {
            n(l10, iArr2);
            i10--;
            if (i10 > 0) {
                g.K(iArr2, l10);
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
            j11 = j12 >> 32;
        }
        long j13 = j11 + ((4294967295L & ((long) iArr[2])) - 1);
        iArr[2] = (int) j13;
        if ((j13 >> 32) != 0) {
            o.J(6, iArr, 3);
        }
    }

    public static void s(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.M(iArr, iArr2, iArr3) != 0) {
            r(iArr3);
        }
    }

    public static void t(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(12, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f100135d;
            if (o.b1(iArr4.length, iArr4, iArr3) != 0) {
                o.J(12, iArr3, iArr4.length);
            }
        }
    }

    public static void u(int[] iArr, int[] iArr2) {
        if (o.C0(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && g.u(iArr2, f100133b))) {
            d(iArr2);
        }
    }
}
