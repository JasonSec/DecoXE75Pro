package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.g;
import vo.o;

public class p {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f100084a = {-4553, -2, -1, -1, -1, -1};

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f100085b = {20729809, 9106, 1, 0, 0, 0, -9106, -3, -1, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f100086c = {-20729809, -9107, -2, -1, -1, -1, 9105, 2};

    /* renamed from: d  reason: collision with root package name */
    private static final int f100087d = -1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f100088e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f100089f = 4553;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.a(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && g.u(iArr3, f100084a))) {
            o.d(6, f100089f, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.a(12, iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && o.X(12, iArr3, f100085b))) {
            int[] iArr4 = f100086c;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(12, iArr3, iArr4.length);
            }
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (o.Z(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && g.u(iArr2, f100084a))) {
            o.d(6, f100089f, iArr2);
        }
    }

    public static int[] d(BigInteger bigInteger) {
        int[] q10 = g.q(bigInteger);
        if (q10[5] == -1) {
            int[] iArr = f100084a;
            if (g.u(q10, iArr)) {
                g.P(iArr, q10);
            }
        }
        return q10;
    }

    public static void e(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            o.t0(6, iArr, 0, iArr2);
        } else {
            o.q0(6, iArr2, g.a(iArr, f100084a, iArr2));
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        c.b(f100084a, iArr, iArr2);
    }

    public static int g(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void h(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] l10 = g.l();
        g.A(iArr, iArr2, l10);
        m(l10, iArr3);
    }

    public static void i(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.F(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && o.X(12, iArr3, f100085b))) {
            int[] iArr4 = f100086c;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(12, iArr3, iArr4.length);
            }
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        if (g(iArr) != 0) {
            int[] iArr3 = f100084a;
            g.M(iArr3, iArr3, iArr2);
            return;
        }
        g.M(f100084a, iArr, iArr2);
    }

    public static void k(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[24];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 6);
        } while (o.f0(6, iArr, f100084a) == 0);
    }

    public static void l(SecureRandom secureRandom, int[] iArr) {
        do {
            k(secureRandom, iArr);
        } while (g(iArr) != 0);
    }

    public static void m(int[] iArr, int[] iArr2) {
        if (g.C(f100089f, g.B(f100089f, iArr, 6, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[5] == -1 && g.u(iArr2, f100084a))) {
            o.d(6, f100089f, iArr2);
        }
    }

    public static void n(int i10, int[] iArr) {
        if ((i10 != 0 && g.D(f100089f, i10, iArr, 0) != 0) || (iArr[5] == -1 && g.u(iArr, f100084a))) {
            o.d(6, f100089f, iArr);
        }
    }

    public static void o(int[] iArr, int[] iArr2) {
        int[] l10 = g.l();
        g.K(iArr, l10);
        m(l10, iArr2);
    }

    public static void p(int[] iArr, int i10, int[] iArr2) {
        int[] l10 = g.l();
        g.K(iArr, l10);
        while (true) {
            m(l10, iArr2);
            i10--;
            if (i10 > 0) {
                g.K(iArr2, l10);
            } else {
                return;
            }
        }
    }

    public static void q(int[] iArr, int[] iArr2, int[] iArr3) {
        if (g.M(iArr, iArr2, iArr3) != 0) {
            o.S0(6, f100089f, iArr3);
        }
    }

    public static void r(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(12, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f100086c;
            if (o.b1(iArr4.length, iArr4, iArr3) != 0) {
                o.J(12, iArr3, iArr4.length);
            }
        }
    }

    public static void s(int[] iArr, int[] iArr2) {
        if (o.C0(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && g.u(iArr2, f100084a))) {
            o.d(6, f100089f, iArr2);
        }
    }
}
