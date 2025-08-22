package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.h;
import vo.o;

public class x {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f100173a = {-6803, -2, -1, -1, -1, -1, -1};

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f100174b = {46280809, 13606, 1, 0, 0, 0, 0, -13606, -3, -1, -1, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f100175c = {-46280809, -13607, -2, -1, -1, -1, -1, 13605, 2};

    /* renamed from: d  reason: collision with root package name */
    private static final int f100176d = -1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f100177e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f100178f = 6803;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (h.b(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && h.q(iArr3, f100173a))) {
            o.d(7, f100178f, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.a(14, iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && o.X(14, iArr3, f100174b))) {
            int[] iArr4 = f100175c;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(14, iArr3, iArr4.length);
            }
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (o.Z(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && h.q(iArr2, f100173a))) {
            o.d(7, f100178f, iArr2);
        }
    }

    public static int[] d(BigInteger bigInteger) {
        int[] n10 = h.n(bigInteger);
        if (n10[6] == -1 && h.q(n10, f100173a)) {
            o.d(7, f100178f, n10);
        }
        return n10;
    }

    public static void e(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            o.t0(7, iArr, 0, iArr2);
        } else {
            o.q0(7, iArr2, h.b(iArr, f100173a, iArr2));
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        c.b(f100173a, iArr, iArr2);
    }

    public static int g(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 7; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void h(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] k10 = h.k();
        h.u(iArr, iArr2, k10);
        m(k10, iArr3);
    }

    public static void i(int[] iArr, int[] iArr2, int[] iArr3) {
        if (h.z(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && o.X(14, iArr3, f100174b))) {
            int[] iArr4 = f100175c;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(14, iArr3, iArr4.length);
            }
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        if (g(iArr) != 0) {
            int[] iArr3 = f100173a;
            h.I(iArr3, iArr3, iArr2);
            return;
        }
        h.I(f100173a, iArr, iArr2);
    }

    public static void k(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[28];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 7);
        } while (o.f0(7, iArr, f100173a) == 0);
    }

    public static void l(SecureRandom secureRandom, int[] iArr) {
        do {
            k(secureRandom, iArr);
        } while (g(iArr) != 0);
    }

    public static void m(int[] iArr, int[] iArr2) {
        if (h.w(f100178f, h.v(f100178f, iArr, 7, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[6] == -1 && h.q(iArr2, f100173a))) {
            o.d(7, f100178f, iArr2);
        }
    }

    public static void n(int i10, int[] iArr) {
        if ((i10 != 0 && h.x(f100178f, i10, iArr, 0) != 0) || (iArr[6] == -1 && h.q(iArr, f100173a))) {
            o.d(7, f100178f, iArr);
        }
    }

    public static void o(int[] iArr, int[] iArr2) {
        int[] k10 = h.k();
        h.G(iArr, k10);
        m(k10, iArr2);
    }

    public static void p(int[] iArr, int i10, int[] iArr2) {
        int[] k10 = h.k();
        h.G(iArr, k10);
        while (true) {
            m(k10, iArr2);
            i10--;
            if (i10 > 0) {
                h.G(iArr2, k10);
            } else {
                return;
            }
        }
    }

    public static void q(int[] iArr, int[] iArr2, int[] iArr3) {
        if (h.I(iArr, iArr2, iArr3) != 0) {
            o.S0(7, f100178f, iArr3);
        }
    }

    public static void r(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(14, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f100175c;
            if (o.b1(iArr4.length, iArr4, iArr3) != 0) {
                o.J(14, iArr3, iArr4.length);
            }
        }
    }

    public static void s(int[] iArr, int[] iArr2) {
        if (o.C0(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && h.q(iArr2, f100173a))) {
            o.d(7, f100178f, iArr2);
        }
    }
}
