package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import java.security.SecureRandom;
import vo.c;
import vo.m;
import vo.o;

public class r0 {

    /* renamed from: a  reason: collision with root package name */
    static final int[] f100108a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 511};

    /* renamed from: b  reason: collision with root package name */
    private static final int f100109b = 511;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        int a10 = o.a(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (a10 > 511 || (a10 == 511 && o.M(16, iArr3, f100108a))) {
            a10 = (a10 + o.Y(16, iArr3)) & 511;
        }
        iArr3[16] = a10;
    }

    public static void b(int[] iArr, int[] iArr2) {
        int Z = o.Z(16, iArr, iArr2) + iArr[16];
        if (Z > 511 || (Z == 511 && o.M(16, iArr2, f100108a))) {
            Z = (Z + o.Y(16, iArr2)) & 511;
        }
        iArr2[16] = Z;
    }

    public static int[] c(BigInteger bigInteger) {
        int[] T = o.T(521, bigInteger);
        if (o.M(17, T, f100108a)) {
            o.h1(17, T);
        }
        return T;
    }

    public static void d(int[] iArr, int[] iArr2) {
        int i10 = iArr[16];
        iArr2[16] = (o.t0(16, iArr, i10, iArr2) >>> 23) | (i10 >>> 1);
    }

    protected static void e(int[] iArr, int[] iArr2, int[] iArr3) {
        m.a(iArr, iArr2, iArr3);
        int i10 = iArr[16];
        int i11 = iArr2[16];
        iArr3[32] = o.j0(16, i10, iArr2, i11, iArr, iArr3, 16) + (i10 * i11);
    }

    protected static void f(int[] iArr, int[] iArr2) {
        m.b(iArr, iArr2);
        int i10 = iArr[16];
        iArr2[32] = o.o0(16, i10 << 1, iArr, 0, iArr2, 16) + (i10 * i10);
    }

    public static void g(int[] iArr, int[] iArr2) {
        c.b(f100108a, iArr, iArr2);
    }

    public static int h(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 17; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void i(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] D = o.D(33);
        e(iArr, iArr2, D);
        m(D, iArr3);
    }

    public static void j(int[] iArr, int[] iArr2) {
        if (h(iArr) != 0) {
            int[] iArr3 = f100108a;
            o.P0(17, iArr3, iArr3, iArr2);
            return;
        }
        o.P0(17, f100108a, iArr, iArr2);
    }

    public static void k(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[68];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 17);
            iArr[16] = iArr[16] & 511;
        } while (o.f0(17, iArr, f100108a) == 0);
    }

    public static void l(SecureRandom secureRandom, int[] iArr) {
        do {
            k(secureRandom, iArr);
        } while (h(iArr) != 0);
    }

    public static void m(int[] iArr, int[] iArr2) {
        int i10 = iArr[32];
        int w02 = (o.w0(16, iArr, 16, 9, i10, iArr2, 0) >>> 23) + (i10 >>> 9) + o.n(16, iArr, iArr2);
        if (w02 > 511 || (w02 == 511 && o.M(16, iArr2, f100108a))) {
            w02 = (w02 + o.Y(16, iArr2)) & 511;
        }
        iArr2[16] = w02;
    }

    public static void n(int[] iArr) {
        int i10 = iArr[16];
        int r10 = o.r(16, i10 >>> 9, iArr) + (i10 & 511);
        if (r10 > 511 || (r10 == 511 && o.M(16, iArr, f100108a))) {
            r10 = (r10 + o.Y(16, iArr)) & 511;
        }
        iArr[16] = r10;
    }

    public static void o(int[] iArr, int[] iArr2) {
        int[] D = o.D(33);
        f(iArr, D);
        m(D, iArr2);
    }

    public static void p(int[] iArr, int i10, int[] iArr2) {
        int[] D = o.D(33);
        f(iArr, D);
        while (true) {
            m(D, iArr2);
            i10--;
            if (i10 > 0) {
                f(iArr2, D);
            } else {
                return;
            }
        }
    }

    public static void q(int[] iArr, int[] iArr2, int[] iArr3) {
        int P0 = (o.P0(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (P0 < 0) {
            P0 = (P0 + o.H(16, iArr3)) & 511;
        }
        iArr3[16] = P0;
    }

    public static void r(int[] iArr, int[] iArr2) {
        int i10 = iArr[16];
        iArr2[16] = (o.C0(16, iArr, i10 << 23, iArr2) | (i10 << 1)) & 511;
    }
}
