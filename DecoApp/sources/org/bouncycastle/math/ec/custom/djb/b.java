package org.bouncycastle.math.ec.custom.djb;

import java.math.BigInteger;
import java.security.SecureRandom;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import vo.c;
import vo.i;
import vo.o;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final long f99863a = 4294967295L;

    /* renamed from: b  reason: collision with root package name */
    static final int[] f99864b = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* renamed from: c  reason: collision with root package name */
    private static final int f99865c = Integer.MAX_VALUE;

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f99866d = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK};

    /* renamed from: e  reason: collision with root package name */
    private static final int f99867e = 19;

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        i.b(iArr, iArr2, iArr3);
        if (i.w(iArr3, f99864b)) {
            t(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        o.a(16, iArr, iArr2, iArr3);
        if (o.X(16, iArr3, f99866d)) {
            s(iArr3);
        }
    }

    public static void c(int[] iArr, int[] iArr2) {
        o.Z(8, iArr, iArr2);
        if (i.w(iArr2, f99864b)) {
            t(iArr2);
        }
    }

    private static int d(int[] iArr) {
        int[] iArr2 = f99866d;
        long j10 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            j11 = (long) o.a0(8, iArr, 1);
        }
        long j12 = j11 + ((((long) iArr[8]) & 4294967295L) - 19);
        iArr[8] = (int) j12;
        long j13 = j12 >> 32;
        if (j13 != 0) {
            j13 = (long) o.J(15, iArr, 9);
        }
        long j14 = j13 + (((long) iArr[15]) & 4294967295L) + (4294967295L & ((long) (iArr2[15] + 1)));
        iArr[15] = (int) j14;
        return (int) (j14 >> 32);
    }

    private static int e(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) - 19;
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            j11 = (long) o.J(7, iArr, 1);
        }
        long j12 = j11 + (4294967295L & ((long) iArr[7])) + 2147483648L;
        iArr[7] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static int[] f(BigInteger bigInteger) {
        int[] s10 = i.s(bigInteger);
        while (true) {
            int[] iArr = f99864b;
            if (!i.w(s10, iArr)) {
                return s10;
            }
            i.T(iArr, s10);
        }
    }

    public static void g(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            o.t0(8, iArr, 0, iArr2);
            return;
        }
        i.b(iArr, f99864b, iArr2);
        o.q0(8, iArr2, 0);
    }

    public static void h(int[] iArr, int[] iArr2) {
        c.b(f99864b, iArr, iArr2);
    }

    public static int i(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void j(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] n10 = i.n();
        i.C(iArr, iArr2, n10);
        o(n10, iArr3);
    }

    public static void k(int[] iArr, int[] iArr2, int[] iArr3) {
        i.H(iArr, iArr2, iArr3);
        if (o.X(16, iArr3, f99866d)) {
            s(iArr3);
        }
    }

    public static void l(int[] iArr, int[] iArr2) {
        if (i(iArr) != 0) {
            int[] iArr3 = f99864b;
            i.Q(iArr3, iArr3, iArr2);
            return;
        }
        i.Q(f99864b, iArr, iArr2);
    }

    public static void m(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[32];
        do {
            secureRandom.nextBytes(bArr);
            org.bouncycastle.util.o.t(bArr, 0, iArr, 0, 8);
            iArr[7] = iArr[7] & Integer.MAX_VALUE;
        } while (o.f0(8, iArr, f99864b) == 0);
    }

    public static void n(SecureRandom secureRandom, int[] iArr) {
        do {
            m(secureRandom, iArr);
        } while (i(iArr) != 0);
    }

    public static void o(int[] iArr, int[] iArr2) {
        int i10 = iArr[7];
        o.B0(8, iArr, 8, i10, iArr2, 0);
        int i11 = iArr2[7];
        iArr2[7] = (i11 & Integer.MAX_VALUE) + o.r(7, ((i.J(19, iArr, iArr2) << 1) + ((i11 >>> 31) - (i10 >>> 31))) * 19, iArr2);
        if (i.w(iArr2, f99864b)) {
            t(iArr2);
        }
    }

    public static void p(int i10, int[] iArr) {
        int i11 = iArr[7];
        iArr[7] = (i11 & Integer.MAX_VALUE) + o.r(7, ((i10 << 1) | (i11 >>> 31)) * 19, iArr);
        if (i.w(iArr, f99864b)) {
            t(iArr);
        }
    }

    public static void q(int[] iArr, int[] iArr2) {
        int[] n10 = i.n();
        i.O(iArr, n10);
        o(n10, iArr2);
    }

    public static void r(int[] iArr, int i10, int[] iArr2) {
        int[] n10 = i.n();
        i.O(iArr, n10);
        while (true) {
            o(n10, iArr2);
            i10--;
            if (i10 > 0) {
                i.O(iArr2, n10);
            } else {
                return;
            }
        }
    }

    private static int s(int[] iArr) {
        int[] iArr2 = f99866d;
        long j10 = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            j11 = (long) o.J(8, iArr, 1);
        }
        long j12 = j11 + (((long) iArr[8]) & 4294967295L) + 19;
        iArr[8] = (int) j12;
        long j13 = j12 >> 32;
        if (j13 != 0) {
            j13 = (long) o.a0(15, iArr, 9);
        }
        long j14 = j13 + ((((long) iArr[15]) & 4294967295L) - (4294967295L & ((long) (iArr2[15] + 1))));
        iArr[15] = (int) j14;
        return (int) (j14 >> 32);
    }

    private static int t(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) + 19;
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            j11 = (long) o.a0(7, iArr, 1);
        }
        long j12 = j11 + ((4294967295L & ((long) iArr[7])) - 2147483648L);
        iArr[7] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static void u(int[] iArr, int[] iArr2, int[] iArr3) {
        if (i.Q(iArr, iArr2, iArr3) != 0) {
            e(iArr3);
        }
    }

    public static void v(int[] iArr, int[] iArr2, int[] iArr3) {
        if (o.P0(16, iArr, iArr2, iArr3) != 0) {
            d(iArr3);
        }
    }

    public static void w(int[] iArr, int[] iArr2) {
        o.C0(8, iArr, 0, iArr2);
        if (i.w(iArr2, f99864b)) {
            t(iArr2);
        }
    }
}
