package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.e;
import vo.i;
import vo.o;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final long f99904a = 4294967295L;

    /* renamed from: b  reason: collision with root package name */
    static final int[] f99905b = {-1, -1, -1, -3};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f99906c = {1, 0, 0, 4, -2, -1, 3, -4};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f99907d = {-1, -1, -1, -5, 1, 0, -4, 3};

    /* renamed from: e  reason: collision with root package name */
    private static final int f99908e = 2147483646;

    /* renamed from: f  reason: collision with root package name */
    private static final int f99909f = 2147483646;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (e.a(iArr, iArr2, iArr3) != 0 || ((iArr3[3] >>> 1) >= 2147483646 && e.u(iArr3, f99905b))) {
            d(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (i.b(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= 2147483646 && i.w(iArr3, f99906c))) {
            int[] iArr4 = f99907d;
            o.n(iArr4.length, iArr4, iArr3);
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (o.Z(4, iArr, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && e.u(iArr2, f99905b))) {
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
        iArr[3] = (int) (j11 + (4294967295L & ((long) iArr[3])) + 2);
    }

    public static int[] e(BigInteger bigInteger) {
        int[] q10 = e.q(bigInteger);
        if ((q10[3] >>> 1) >= 2147483646) {
            int[] iArr = f99905b;
            if (e.u(q10, iArr)) {
                e.Q(iArr, q10);
            }
        }
        return q10;
    }

    public static void f(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            o.t0(4, iArr, 0, iArr2);
        } else {
            o.q0(4, iArr2, e.a(iArr, f99905b, iArr2));
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        c.b(f99905b, iArr, iArr2);
    }

    public static int h(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void i(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] l10 = e.l();
        e.A(iArr, iArr2, l10);
        n(l10, iArr3);
    }

    public static void j(int[] iArr, int[] iArr2, int[] iArr3) {
        if (e.F(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= 2147483646 && i.w(iArr3, f99906c))) {
            int[] iArr4 = f99907d;
            o.n(iArr4.length, iArr4, iArr3);
        }
    }

    public static void k(int[] iArr, int[] iArr2) {
        if (h(iArr) != 0) {
            int[] iArr3 = f99905b;
            e.N(iArr3, iArr3, iArr2);
            return;
        }
        e.N(f99905b, iArr, iArr2);
    }

    public static void l(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[16];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 4);
        } while (o.f0(4, iArr, f99905b) == 0);
    }

    public static void m(SecureRandom secureRandom, int[] iArr) {
        do {
            l(secureRandom, iArr);
        } while (h(iArr) != 0);
    }

    public static void n(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j10 = ((long) iArr[7]) & 4294967295L;
        long j11 = (((long) iArr[3]) & 4294967295L) + j10;
        long j12 = (((long) iArr[6]) & 4294967295L) + (j10 << 1);
        long j13 = (((long) iArr[2]) & 4294967295L) + j12;
        long j14 = (((long) iArr[5]) & 4294967295L) + (j12 << 1);
        long j15 = (((long) iArr[1]) & 4294967295L) + j14;
        long j16 = (((long) iArr[4]) & 4294967295L) + (j14 << 1);
        long j17 = (((long) iArr[0]) & 4294967295L) + j16;
        iArr3[0] = (int) j17;
        long j18 = j15 + (j17 >>> 32);
        iArr3[1] = (int) j18;
        long j19 = j13 + (j18 >>> 32);
        iArr3[2] = (int) j19;
        long j20 = j11 + (j16 << 1) + (j19 >>> 32);
        iArr3[3] = (int) j20;
        o((int) (j20 >>> 32), iArr3);
    }

    public static void o(int i10, int[] iArr) {
        while (i10 != 0) {
            long j10 = ((long) i10) & 4294967295L;
            long j11 = (((long) iArr[0]) & 4294967295L) + j10;
            iArr[0] = (int) j11;
            long j12 = j11 >> 32;
            if (j12 != 0) {
                long j13 = j12 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j13;
                long j14 = (j13 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j14;
                j12 = j14 >> 32;
            }
            long j15 = j12 + (4294967295L & ((long) iArr[3])) + (j10 << 1);
            iArr[3] = (int) j15;
            i10 = (int) (j15 >> 32);
        }
        if ((iArr[3] >>> 1) >= 2147483646 && e.u(iArr, f99905b)) {
            d(iArr);
        }
    }

    public static void p(int[] iArr, int[] iArr2) {
        int[] l10 = e.l();
        e.L(iArr, l10);
        n(l10, iArr2);
    }

    public static void q(int[] iArr, int i10, int[] iArr2) {
        int[] l10 = e.l();
        e.L(iArr, l10);
        while (true) {
            n(l10, iArr2);
            i10--;
            if (i10 > 0) {
                e.L(iArr2, l10);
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
        iArr[3] = (int) (j11 + ((4294967295L & ((long) iArr[3])) - 2));
    }

    public static void s(int[] iArr, int[] iArr2, int[] iArr3) {
        if (e.N(iArr, iArr2, iArr3) != 0) {
            r(iArr3);
        }
    }

    public static void t(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(10, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f99907d;
            o.b1(iArr4.length, iArr4, iArr3);
        }
    }

    public static void u(int[] iArr, int[] iArr2) {
        if (o.C0(4, iArr, 0, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && e.u(iArr2, f99905b))) {
            d(iArr2);
        }
    }
}
