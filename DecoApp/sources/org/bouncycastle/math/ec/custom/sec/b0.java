package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.h;
import vo.o;

public class b0 {

    /* renamed from: a  reason: collision with root package name */
    private static final long f99910a = 4294967295L;

    /* renamed from: b  reason: collision with root package name */
    static final int[] f99911b = {1, 0, 0, -1, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f99912c = {1, 0, 0, -2, -1, -1, 0, 2, 0, 0, -2, -1, -1, -1};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f99913d = {-1, -1, -1, 1, 0, 0, -1, -3, -1, -1, 1};

    /* renamed from: e  reason: collision with root package name */
    private static final int f99914e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f99915f = -1;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (h.b(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && h.q(iArr3, f99911b))) {
            d(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.a(14, iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && o.X(14, iArr3, f99912c))) {
            int[] iArr4 = f99913d;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(14, iArr3, iArr4.length);
            }
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (o.Z(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && h.q(iArr2, f99911b))) {
            d(iArr2);
        }
    }

    private static void d(int[] iArr) {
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
        long j14 = j11 + (4294967295L & ((long) iArr[3])) + 1;
        iArr[3] = (int) j14;
        if ((j14 >> 32) != 0) {
            o.a0(7, iArr, 4);
        }
    }

    public static int[] e(BigInteger bigInteger) {
        int[] n10 = h.n(bigInteger);
        if (n10[6] == -1) {
            int[] iArr = f99911b;
            if (h.q(n10, iArr)) {
                h.L(iArr, n10);
            }
        }
        return n10;
    }

    public static void f(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            o.t0(7, iArr, 0, iArr2);
        } else {
            o.q0(7, iArr2, h.b(iArr, f99911b, iArr2));
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        c.b(f99911b, iArr, iArr2);
    }

    public static int h(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 7; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void i(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] k10 = h.k();
        h.u(iArr, iArr2, k10);
        n(k10, iArr3);
    }

    public static void j(int[] iArr, int[] iArr2, int[] iArr3) {
        if (h.z(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && o.X(14, iArr3, f99912c))) {
            int[] iArr4 = f99913d;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(14, iArr3, iArr4.length);
            }
        }
    }

    public static void k(int[] iArr, int[] iArr2) {
        if (h(iArr) != 0) {
            int[] iArr3 = f99911b;
            h.I(iArr3, iArr3, iArr2);
            return;
        }
        h.I(f99911b, iArr, iArr2);
    }

    public static void l(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[28];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 7);
        } while (o.f0(7, iArr, f99911b) == 0);
    }

    public static void m(SecureRandom secureRandom, int[] iArr) {
        do {
            l(secureRandom, iArr);
        } while (h(iArr) != 0);
    }

    public static void n(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j10 = ((long) iArr[10]) & 4294967295L;
        long j11 = ((long) iArr[11]) & 4294967295L;
        long j12 = ((long) iArr[12]) & 4294967295L;
        long j13 = ((long) iArr[13]) & 4294967295L;
        long j14 = ((((long) iArr[7]) & 4294967295L) + j11) - 1;
        long j15 = (((long) iArr[8]) & 4294967295L) + j12;
        long j16 = j12;
        long j17 = (((long) iArr[9]) & 4294967295L) + j13;
        long j18 = j13;
        long j19 = ((((long) iArr[0]) & 4294967295L) - j14) + 0;
        long j20 = j19 & 4294967295L;
        long j21 = j11;
        long j22 = (j19 >> 32) + ((((long) iArr[1]) & 4294967295L) - j15);
        int i10 = (int) j22;
        iArr3[1] = i10;
        long j23 = (j22 >> 32) + ((((long) iArr[2]) & 4294967295L) - j17);
        int i11 = (int) j23;
        iArr3[2] = i11;
        long j24 = (j23 >> 32) + (((((long) iArr[3]) & 4294967295L) + j14) - j10);
        long j25 = j24 & 4294967295L;
        long j26 = (j24 >> 32) + (((((long) iArr[4]) & 4294967295L) + j15) - j21);
        iArr3[4] = (int) j26;
        long j27 = (j26 >> 32) + (((((long) iArr[5]) & 4294967295L) + j17) - j16);
        iArr3[5] = (int) j27;
        long j28 = (j27 >> 32) + (((((long) iArr[6]) & 4294967295L) + j10) - j18);
        iArr3[6] = (int) j28;
        long j29 = (j28 >> 32) + 1;
        long j30 = j25 + j29;
        long j31 = j20 - j29;
        iArr3[0] = (int) j31;
        long j32 = j31 >> 32;
        if (j32 != 0) {
            long j33 = j32 + (((long) i10) & 4294967295L);
            iArr3[1] = (int) j33;
            long j34 = (j33 >> 32) + (4294967295L & ((long) i11));
            iArr3[2] = (int) j34;
            j30 += j34 >> 32;
        }
        iArr3[3] = (int) j30;
        if (((j30 >> 32) != 0 && o.a0(7, iArr3, 4) != 0) || (iArr3[6] == -1 && h.q(iArr3, f99911b))) {
            d(iArr2);
        }
    }

    public static void o(int i10, int[] iArr) {
        long j10;
        if (i10 != 0) {
            long j11 = ((long) i10) & 4294967295L;
            long j12 = ((((long) iArr[0]) & 4294967295L) - j11) + 0;
            iArr[0] = (int) j12;
            long j13 = j12 >> 32;
            if (j13 != 0) {
                long j14 = j13 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j14;
                long j15 = (j14 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j15;
                j13 = j15 >> 32;
            }
            long j16 = j13 + (4294967295L & ((long) iArr[3])) + j11;
            iArr[3] = (int) j16;
            j10 = j16 >> 32;
        } else {
            j10 = 0;
        }
        if ((j10 != 0 && o.a0(7, iArr, 4) != 0) || (iArr[6] == -1 && h.q(iArr, f99911b))) {
            d(iArr);
        }
    }

    public static void p(int[] iArr, int[] iArr2) {
        int[] k10 = h.k();
        h.G(iArr, k10);
        n(k10, iArr2);
    }

    public static void q(int[] iArr, int i10, int[] iArr2) {
        int[] k10 = h.k();
        h.G(iArr, k10);
        while (true) {
            n(k10, iArr2);
            i10--;
            if (i10 > 0) {
                h.G(iArr2, k10);
            } else {
                return;
            }
        }
    }

    private static void r(int[] iArr) {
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
        long j14 = j11 + ((4294967295L & ((long) iArr[3])) - 1);
        iArr[3] = (int) j14;
        if ((j14 >> 32) != 0) {
            o.J(7, iArr, 4);
        }
    }

    public static void s(int[] iArr, int[] iArr2, int[] iArr3) {
        if (h.I(iArr, iArr2, iArr3) != 0) {
            r(iArr3);
        }
    }

    public static void t(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(14, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f99913d;
            if (o.b1(iArr4.length, iArr4, iArr3) != 0) {
                o.J(14, iArr3, iArr4.length);
            }
        }
    }

    public static void u(int[] iArr, int[] iArr2) {
        if (o.C0(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && h.q(iArr2, f99911b))) {
            d(iArr2);
        }
    }
}
