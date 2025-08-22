package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.i;
import vo.o;

public class f0 {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f99957a = {-977, -2, -1, -1, -1, -1, -1, -1};

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f99958b = {954529, 1954, 1, 0, 0, 0, 0, 0, -1954, -3, -1, -1, -1, -1, -1, -1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f99959c = {-954529, -1955, -2, -1, -1, -1, -1, -1, 1953, 2};

    /* renamed from: d  reason: collision with root package name */
    private static final int f99960d = -1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f99961e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f99962f = 977;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (i.b(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && i.w(iArr3, f99957a))) {
            o.d(8, f99962f, iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.a(16, iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && o.X(16, iArr3, f99958b))) {
            int[] iArr4 = f99959c;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(16, iArr3, iArr4.length);
            }
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        if (o.Z(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && i.w(iArr2, f99957a))) {
            o.d(8, f99962f, iArr2);
        }
    }

    public static int[] d(BigInteger bigInteger) {
        int[] s10 = i.s(bigInteger);
        if (s10[7] == -1) {
            int[] iArr = f99957a;
            if (i.w(s10, iArr)) {
                i.T(iArr, s10);
            }
        }
        return s10;
    }

    public static void e(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            o.t0(8, iArr, 0, iArr2);
        } else {
            o.q0(8, iArr2, i.b(iArr, f99957a, iArr2));
        }
    }

    public static void f(int[] iArr, int[] iArr2) {
        c.b(f99957a, iArr, iArr2);
    }

    public static int g(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void h(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] n10 = i.n();
        i.C(iArr, iArr2, n10);
        m(n10, iArr3);
    }

    public static void i(int[] iArr, int[] iArr2, int[] iArr3) {
        if (i.H(iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && o.X(16, iArr3, f99958b))) {
            int[] iArr4 = f99959c;
            if (o.n(iArr4.length, iArr4, iArr3) != 0) {
                o.a0(16, iArr3, iArr4.length);
            }
        }
    }

    public static void j(int[] iArr, int[] iArr2) {
        if (g(iArr) != 0) {
            int[] iArr3 = f99957a;
            i.Q(iArr3, iArr3, iArr2);
            return;
        }
        i.Q(f99957a, iArr, iArr2);
    }

    public static void k(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[32];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 8);
        } while (o.f0(8, iArr, f99957a) == 0);
    }

    public static void l(SecureRandom secureRandom, int[] iArr) {
        do {
            k(secureRandom, iArr);
        } while (g(iArr) != 0);
    }

    public static void m(int[] iArr, int[] iArr2) {
        if (i.E(f99962f, i.D(f99962f, iArr, 8, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[7] == -1 && i.w(iArr2, f99957a))) {
            o.d(8, f99962f, iArr2);
        }
    }

    public static void n(int i10, int[] iArr) {
        if ((i10 != 0 && i.F(f99962f, i10, iArr, 0) != 0) || (iArr[7] == -1 && i.w(iArr, f99957a))) {
            o.d(8, f99962f, iArr);
        }
    }

    public static void o(int[] iArr, int[] iArr2) {
        int[] n10 = i.n();
        i.O(iArr, n10);
        m(n10, iArr2);
    }

    public static void p(int[] iArr, int i10, int[] iArr2) {
        int[] n10 = i.n();
        i.O(iArr, n10);
        while (true) {
            m(n10, iArr2);
            i10--;
            if (i10 > 0) {
                i.O(iArr2, n10);
            } else {
                return;
            }
        }
    }

    public static void q(int[] iArr, int[] iArr2, int[] iArr3) {
        if (i.Q(iArr, iArr2, iArr3) != 0) {
            o.S0(8, f99962f, iArr3);
        }
    }

    public static void r(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(16, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = f99959c;
            if (o.b1(iArr4.length, iArr4, iArr3) != 0) {
                o.J(16, iArr3, iArr4.length);
            }
        }
    }

    public static void s(int[] iArr, int[] iArr2) {
        if (o.C0(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && i.w(iArr2, f99957a))) {
            o.d(8, f99962f, iArr2);
        }
    }
}
