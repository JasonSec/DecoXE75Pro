package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.f;
import vo.o;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final long f99982a = 4294967295L;

    /* renamed from: b  reason: collision with root package name */
    static final int[] f99983b = {Integer.MAX_VALUE, -1, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f99984c = {1, 1073741825, 0, 0, 0, -2, -2, -1, -1, -1};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f99985d = {-1, -1073741826, -1, -1, -1, 1, 1};

    /* renamed from: e  reason: collision with root package name */
    private static final int f99986e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f99987f = -1;

    /* renamed from: g  reason: collision with root package name */
    private static final int f99988g = -2147483647;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (f.a(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && f.o(iArr3, f99983b))) {
            o.r(5, f99988g, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.a(10, iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && o.X(10, iArr3, f99984c))) {
            int[] iArr4 = f99985d;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(10, iArr3, iArr4.length);
            }
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (o.Z(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && f.o(iArr2, f99983b))) {
            o.r(5, f99988g, iArr2);
        }
    }

    public static int[] d(BigInteger bigInteger) {
        int[] l10 = f.l(bigInteger);
        if (l10[4] == -1) {
            int[] iArr = f99983b;
            if (f.o(l10, iArr)) {
                f.I(iArr, l10);
            }
        }
        return l10;
    }

    public static void e(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            o.t0(5, iArr, 0, iArr2);
        } else {
            o.q0(5, iArr2, f.a(iArr, f99983b, iArr2));
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        c.b(f99983b, iArr, iArr2);
    }

    public static int g(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void h(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] i10 = f.i();
        f.s(iArr, iArr2, i10);
        m(i10, iArr3);
    }

    public static void i(int[] iArr, int[] iArr2, int[] iArr3) {
        if (f.x(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && o.X(10, iArr3, f99984c))) {
            int[] iArr4 = f99985d;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(10, iArr3, iArr4.length);
            }
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        if (g(iArr) != 0) {
            int[] iArr3 = f99983b;
            f.F(iArr3, iArr3, iArr2);
            return;
        }
        f.F(f99983b, iArr, iArr2);
    }

    public static void k(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[20];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 5);
        } while (o.f0(5, iArr, f99983b) == 0);
    }

    public static void l(SecureRandom secureRandom, int[] iArr) {
        do {
            k(secureRandom, iArr);
        } while (g(iArr) != 0);
    }

    public static void m(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j10 = ((long) iArr[5]) & 4294967295L;
        long j11 = ((long) iArr[6]) & 4294967295L;
        long j12 = ((long) iArr[7]) & 4294967295L;
        long j13 = ((long) iArr[8]) & 4294967295L;
        long j14 = ((long) iArr[9]) & 4294967295L;
        long j15 = (((long) iArr[0]) & 4294967295L) + j10 + (j10 << 31) + 0;
        iArr3[0] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[1]) & 4294967295L) + j11 + (j11 << 31);
        iArr3[1] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[2]) & 4294967295L) + j12 + (j12 << 31);
        iArr3[2] = (int) j17;
        long j18 = (j17 >>> 32) + (((long) iArr[3]) & 4294967295L) + j13 + (j13 << 31);
        iArr3[3] = (int) j18;
        long j19 = (j18 >>> 32) + (4294967295L & ((long) iArr[4])) + j14 + (j14 << 31);
        iArr3[4] = (int) j19;
        n((int) (j19 >>> 32), iArr3);
    }

    public static void n(int i10, int[] iArr) {
        if ((i10 != 0 && f.B(f99988g, i10, iArr, 0) != 0) || (iArr[4] == -1 && f.o(iArr, f99983b))) {
            o.r(5, f99988g, iArr);
        }
    }

    public static void o(int[] iArr, int[] iArr2) {
        int[] i10 = f.i();
        f.D(iArr, i10);
        m(i10, iArr2);
    }

    public static void p(int[] iArr, int i10, int[] iArr2) {
        int[] i11 = f.i();
        f.D(iArr, i11);
        while (true) {
            m(i11, iArr2);
            i10--;
            if (i10 > 0) {
                f.D(iArr2, i11);
            } else {
                return;
            }
        }
    }

    public static void q(int[] iArr, int[] iArr2, int[] iArr3) {
        if (f.F(iArr, iArr2, iArr3) != 0) {
            o.e1(5, f99988g, iArr3);
        }
    }

    public static void r(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(10, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f99985d;
            if (o.b1(iArr4.length, iArr4, iArr3) != 0) {
                o.J(10, iArr3, iArr4.length);
            }
        }
    }

    public static void s(int[] iArr, int[] iArr2) {
        if (o.C0(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && f.o(iArr2, f99983b))) {
            o.r(5, f99988g, iArr2);
        }
    }
}
