package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.k;
import vo.o;

public class n0 {

    /* renamed from: a  reason: collision with root package name */
    private static final long f100061a = 4294967295L;

    /* renamed from: b  reason: collision with root package name */
    static final int[] f100062b = {-1, 0, 0, -1, -2, -1, -1, -1, -1, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f100063c = {1, -2, 0, 2, 0, -2, 0, 2, 1, 0, 0, 0, -2, 1, 0, -2, -3, -1, -1, -1, -1, -1, -1, -1};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f100064d = {-1, 1, -1, -3, -1, 1, -1, -3, -2, -1, -1, -1, 1, -2, -1, 1, 2};

    /* renamed from: e  reason: collision with root package name */
    private static final int f100065e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f100066f = -1;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.a(12, iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && o.X(12, iArr3, f100062b))) {
            d(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.a(24, iArr, iArr2, iArr3) != 0 || (iArr3[23] == -1 && o.X(24, iArr3, f100063c))) {
            int[] iArr4 = f100064d;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(24, iArr3, iArr4.length);
            }
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (o.Z(12, iArr, iArr2) != 0 || (iArr2[11] == -1 && o.X(12, iArr2, f100062b))) {
            d(iArr2);
        }
    }

    private static void d(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[1]) & 4294967295L) - 1);
        iArr[1] = (int) j11;
        long j12 = j11 >> 32;
        if (j12 != 0) {
            long j13 = j12 + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j13;
            j12 = j13 >> 32;
        }
        long j14 = j12 + (((long) iArr[3]) & 4294967295L) + 1;
        iArr[3] = (int) j14;
        long j15 = (j14 >> 32) + (4294967295L & ((long) iArr[4])) + 1;
        iArr[4] = (int) j15;
        if ((j15 >> 32) != 0) {
            o.a0(12, iArr, 5);
        }
    }

    public static int[] e(BigInteger bigInteger) {
        int[] T = o.T(384, bigInteger);
        if (T[11] == -1) {
            int[] iArr = f100062b;
            if (o.X(12, T, iArr)) {
                o.b1(12, iArr, T);
            }
        }
        return T;
    }

    public static void f(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            o.t0(12, iArr, 0, iArr2);
        } else {
            o.q0(12, iArr2, o.a(12, iArr, f100062b, iArr2));
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        c.b(f100062b, iArr, iArr2);
    }

    public static int h(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 12; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void i(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] D = o.D(24);
        k.a(iArr, iArr2, D);
        m(D, iArr3);
    }

    public static void j(int[] iArr, int[] iArr2) {
        if (h(iArr) != 0) {
            int[] iArr3 = f100062b;
            o.P0(12, iArr3, iArr3, iArr2);
            return;
        }
        o.P0(12, f100062b, iArr, iArr2);
    }

    public static void k(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[48];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 12);
        } while (o.f0(12, iArr, f100062b) == 0);
    }

    public static void l(SecureRandom secureRandom, int[] iArr) {
        do {
            k(secureRandom, iArr);
        } while (h(iArr) != 0);
    }

    public static void m(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j10 = ((long) iArr[17]) & 4294967295L;
        long j11 = ((long) iArr[20]) & 4294967295L;
        long j12 = ((long) iArr[21]) & 4294967295L;
        long j13 = ((long) iArr[19]) & 4294967295L;
        long j14 = ((long) iArr[22]) & 4294967295L;
        long j15 = ((long) iArr[18]) & 4294967295L;
        long j16 = ((long) iArr[23]) & 4294967295L;
        long j17 = ((long) iArr[16]) & 4294967295L;
        long j18 = ((((long) iArr[12]) & 4294967295L) + j11) - 1;
        long j19 = j11;
        long j20 = (((long) iArr[13]) & 4294967295L) + j14;
        long j21 = (((long) iArr[14]) & 4294967295L) + j14 + j16;
        long j22 = (((long) iArr[15]) & 4294967295L) + j16;
        long j23 = j10 + j12;
        long j24 = j12 - j16;
        long j25 = j18 + j24;
        long j26 = j14 - j16;
        long j27 = (((long) iArr[0]) & 4294967295L) + j25 + 0;
        iArr3[0] = (int) j27;
        long j28 = (j27 >> 32) + (((((long) iArr[1]) & 4294967295L) + j16) - j18) + j20;
        iArr3[1] = (int) j28;
        long j29 = (j28 >> 32) + (((((long) iArr[2]) & 4294967295L) - j12) - j20) + j21;
        iArr3[2] = (int) j29;
        long j30 = (j29 >> 32) + ((((long) iArr[3]) & 4294967295L) - j21) + j22 + j25;
        iArr3[3] = (int) j30;
        long j31 = (j30 >> 32) + (((((((long) iArr[4]) & 4294967295L) + j17) + j12) + j20) - j22) + j25;
        iArr3[4] = (int) j31;
        long j32 = (j31 >> 32) + ((((long) iArr[5]) & 4294967295L) - j17) + j20 + j21 + j23;
        iArr3[5] = (int) j32;
        long j33 = (j32 >> 32) + (((((long) iArr[6]) & 4294967295L) + j15) - j10) + j21 + j22;
        iArr3[6] = (int) j33;
        long j34 = (j33 >> 32) + ((((((long) iArr[7]) & 4294967295L) + j17) + j13) - j15) + j22;
        iArr3[7] = (int) j34;
        long j35 = (j34 >> 32) + (((((((long) iArr[8]) & 4294967295L) + j17) + j10) + j19) - j13);
        iArr3[8] = (int) j35;
        long j36 = (j35 >> 32) + (((((long) iArr[9]) & 4294967295L) + j15) - j19) + j23;
        iArr3[9] = (int) j36;
        long j37 = (j36 >> 32) + ((((((long) iArr[10]) & 4294967295L) + j15) + j13) - j24) + j26;
        iArr3[10] = (int) j37;
        long j38 = (j37 >> 32) + ((((((long) iArr[11]) & 4294967295L) + j13) + j19) - j26);
        iArr3[11] = (int) j38;
        n((int) ((j38 >> 32) + 1), iArr3);
    }

    public static void n(int i10, int[] iArr) {
        long j10;
        if (i10 != 0) {
            long j11 = ((long) i10) & 4294967295L;
            long j12 = (((long) iArr[0]) & 4294967295L) + j11 + 0;
            iArr[0] = (int) j12;
            long j13 = (j12 >> 32) + ((((long) iArr[1]) & 4294967295L) - j11);
            iArr[1] = (int) j13;
            long j14 = j13 >> 32;
            if (j14 != 0) {
                long j15 = j14 + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j15;
                j14 = j15 >> 32;
            }
            long j16 = j14 + (((long) iArr[3]) & 4294967295L) + j11;
            iArr[3] = (int) j16;
            long j17 = (j16 >> 32) + (4294967295L & ((long) iArr[4])) + j11;
            iArr[4] = (int) j17;
            j10 = j17 >> 32;
        } else {
            j10 = 0;
        }
        if ((j10 != 0 && o.a0(12, iArr, 5) != 0) || (iArr[11] == -1 && o.X(12, iArr, f100062b))) {
            d(iArr);
        }
    }

    public static void o(int[] iArr, int[] iArr2) {
        int[] D = o.D(24);
        k.b(iArr, D);
        m(D, iArr2);
    }

    public static void p(int[] iArr, int i10, int[] iArr2) {
        int[] D = o.D(24);
        k.b(iArr, D);
        while (true) {
            m(D, iArr2);
            i10--;
            if (i10 > 0) {
                k.b(iArr2, D);
            } else {
                return;
            }
        }
    }

    private static void q(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) - 1;
        iArr[0] = (int) j10;
        long j11 = (j10 >> 32) + (((long) iArr[1]) & 4294967295L) + 1;
        iArr[1] = (int) j11;
        long j12 = j11 >> 32;
        if (j12 != 0) {
            long j13 = j12 + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j13;
            j12 = j13 >> 32;
        }
        long j14 = j12 + ((((long) iArr[3]) & 4294967295L) - 1);
        iArr[3] = (int) j14;
        long j15 = (j14 >> 32) + ((4294967295L & ((long) iArr[4])) - 1);
        iArr[4] = (int) j15;
        if ((j15 >> 32) != 0) {
            o.J(12, iArr, 5);
        }
    }

    public static void r(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(12, iArr, iArr2, iArr3) != 0) {
            q(iArr3);
        }
    }

    public static void s(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(24, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f100064d;
            if (o.b1(iArr4.length, iArr4, iArr3) != 0) {
                o.J(24, iArr3, iArr4.length);
            }
        }
    }

    public static void t(int[] iArr, int[] iArr2) {
        if (o.C0(12, iArr, 0, iArr2) != 0 || (iArr2[11] == -1 && o.X(12, iArr2, f100062b))) {
            d(iArr2);
        }
    }
}
