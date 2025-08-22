package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.f;
import vo.o;

public class l {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f100033a = {-21389, -2, -1, -1, -1};

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f100034b = {457489321, 42778, 1, 0, 0, -42778, -3, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f100035c = {-457489321, -42779, -2, -1, -1, 42777, 2};

    /* renamed from: d  reason: collision with root package name */
    private static final int f100036d = -1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f100037e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f100038f = 21389;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (f.a(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && f.o(iArr3, f100033a))) {
            o.d(5, f100038f, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.a(10, iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && o.X(10, iArr3, f100034b))) {
            int[] iArr4 = f100035c;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(10, iArr3, iArr4.length);
            }
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (o.Z(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && f.o(iArr2, f100033a))) {
            o.d(5, f100038f, iArr2);
        }
    }

    public static int[] d(BigInteger bigInteger) {
        int[] l10 = f.l(bigInteger);
        if (l10[4] == -1) {
            int[] iArr = f100033a;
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
            o.q0(5, iArr2, f.a(iArr, f100033a, iArr2));
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        c.b(f100033a, iArr, iArr2);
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
        if (f.x(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && o.X(10, iArr3, f100034b))) {
            int[] iArr4 = f100035c;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(10, iArr3, iArr4.length);
            }
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        if (g(iArr) != 0) {
            int[] iArr3 = f100033a;
            f.F(iArr3, iArr3, iArr2);
            return;
        }
        f.F(f100033a, iArr, iArr2);
    }

    public static void k(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[20];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 5);
        } while (o.f0(5, iArr, f100033a) == 0);
    }

    public static void l(SecureRandom secureRandom, int[] iArr) {
        do {
            k(secureRandom, iArr);
        } while (g(iArr) != 0);
    }

    public static void m(int[] iArr, int[] iArr2) {
        if (f.u(f100038f, f.t(f100038f, iArr, 5, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[4] == -1 && f.o(iArr2, f100033a))) {
            o.d(5, f100038f, iArr2);
        }
    }

    public static void n(int i10, int[] iArr) {
        if ((i10 != 0 && f.v(f100038f, i10, iArr, 0) != 0) || (iArr[4] == -1 && f.o(iArr, f100033a))) {
            o.d(5, f100038f, iArr);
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
            o.S0(5, f100038f, iArr3);
        }
    }

    public static void r(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(10, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f100035c;
            if (o.b1(iArr4.length, iArr4, iArr3) != 0) {
                o.J(10, iArr3, iArr4.length);
            }
        }
    }

    public static void s(int[] iArr, int[] iArr2) {
        if (o.C0(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && f.o(iArr2, f100033a))) {
            o.d(5, f100038f, iArr2);
        }
    }
}
