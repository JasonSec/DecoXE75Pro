package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import vo.b;
import vo.e;
import vo.o;

public class u0 {

    /* renamed from: a  reason: collision with root package name */
    private static final long f100140a = 562949953421311L;

    /* renamed from: b  reason: collision with root package name */
    private static final long f100141b = 144115188075855871L;

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr2[1] ^ jArr[1];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
    }

    private static void d(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr2[0] ^ jArr[0];
        jArr2[1] = jArr2[1] ^ jArr[1];
    }

    public static long[] e(BigInteger bigInteger) {
        return o.U(113, bigInteger);
    }

    public static void f(long[] jArr, long[] jArr2) {
        long[] m10 = e.m();
        e.i(jArr, jArr2);
        for (int i10 = 1; i10 < 113; i10 += 2) {
            i(jArr2, m10);
            m(m10, jArr2);
            i(jArr2, m10);
            m(m10, jArr2);
            d(jArr, jArr2);
        }
    }

    protected static void g(long[] jArr, long[] jArr2, long[] jArr3) {
        long j10 = jArr[0];
        long j11 = ((jArr[1] << 7) ^ (j10 >>> 57)) & f100141b;
        long j12 = j10 & f100141b;
        long j13 = jArr2[0];
        long j14 = ((jArr2[1] << 7) ^ (j13 >>> 57)) & f100141b;
        long j15 = j13 & f100141b;
        long[] jArr4 = new long[6];
        long[] jArr5 = jArr3;
        long[] jArr6 = jArr4;
        h(jArr5, j12, j15, jArr4, 0);
        long[] jArr7 = jArr6;
        h(jArr5, j11, j14, jArr7, 2);
        h(jArr5, j12 ^ j11, j15 ^ j14, jArr7, 4);
        long j16 = jArr6[1] ^ jArr6[2];
        long j17 = jArr6[0];
        long j18 = jArr6[3];
        long j19 = (jArr6[4] ^ j17) ^ j16;
        long j20 = j16 ^ (jArr6[5] ^ j18);
        jArr3[0] = j17 ^ (j19 << 57);
        jArr3[1] = (j19 >>> 7) ^ (j20 << 50);
        jArr3[2] = (j20 >>> 14) ^ (j18 << 43);
        jArr3[3] = j18 >>> 21;
    }

    protected static void h(long[] jArr, long j10, long j11, long[] jArr2, int i10) {
        long j12 = j10;
        jArr[1] = j11;
        long j13 = j11 << 1;
        jArr[2] = j13;
        long j14 = j13 ^ j11;
        jArr[3] = j14;
        long j15 = j13 << 1;
        jArr[4] = j15;
        jArr[5] = j15 ^ j11;
        long j16 = j14 << 1;
        jArr[6] = j16;
        jArr[7] = j16 ^ j11;
        long j17 = jArr[((int) j12) & 7];
        long j18 = 0;
        int i11 = 48;
        do {
            int i12 = (int) (j12 >>> i11);
            long j19 = (jArr[i12 & 7] ^ (jArr[(i12 >>> 3) & 7] << 3)) ^ (jArr[(i12 >>> 6) & 7] << 6);
            j17 ^= j19 << i11;
            j18 ^= j19 >>> (-i11);
            i11 -= 9;
        } while (i11 > 0);
        jArr2[i10] = f100141b & j17;
        jArr2[i10 + 1] = (((((j12 & 72198606942111744L) & ((j11 << 7) >> 63)) >>> 8) ^ j18) << 7) ^ (j17 >>> 57);
    }

    protected static void i(long[] jArr, long[] jArr2) {
        b.d(jArr, 0, 2, jArr2, 0);
    }

    public static void j(long[] jArr, long[] jArr2) {
        if (!e.y(jArr)) {
            long[] k10 = e.k();
            long[] k11 = e.k();
            p(jArr, k10);
            k(k10, jArr, k10);
            p(k10, k10);
            k(k10, jArr, k10);
            r(k10, 3, k11);
            k(k11, k10, k11);
            p(k11, k11);
            k(k11, jArr, k11);
            r(k11, 7, k10);
            k(k10, k11, k10);
            r(k10, 14, k11);
            k(k11, k10, k11);
            r(k11, 28, k10);
            k(k10, k11, k10);
            r(k10, 56, k11);
            k(k11, k10, k11);
            p(k11, jArr2);
            return;
        }
        throw new IllegalStateException();
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        g(jArr, jArr2, jArr4);
        m(jArr4, jArr3);
    }

    public static void l(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        g(jArr, jArr2, jArr4);
        b(jArr3, jArr4, jArr3);
    }

    public static void m(long[] jArr, long[] jArr2) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = j12 ^ ((j13 >>> 40) ^ (j13 >>> 49));
        long j15 = j10 ^ ((j14 << 15) ^ (j14 << 24));
        long j16 = (j11 ^ ((j13 << 15) ^ (j13 << 24))) ^ ((j14 >>> 40) ^ (j14 >>> 49));
        long j17 = j16 >>> 49;
        jArr2[0] = (j15 ^ j17) ^ (j17 << 9);
        jArr2[1] = f100140a & j16;
    }

    public static void n(long[] jArr, int i10) {
        int i11 = i10 + 1;
        long j10 = jArr[i11];
        long j11 = j10 >>> 49;
        jArr[i10] = (j11 ^ (j11 << 9)) ^ jArr[i10];
        jArr[i11] = j10 & f100140a;
    }

    public static void o(long[] jArr, long[] jArr2) {
        long m10 = b.m(jArr[0]);
        long m11 = b.m(jArr[1]);
        long j10 = (m10 >>> 32) | (m11 & -4294967296L);
        jArr2[0] = ((j10 << 57) ^ ((4294967295L & m10) | (m11 << 32))) ^ (j10 << 5);
        jArr2[1] = (j10 >>> 59) ^ (j10 >>> 7);
    }

    public static void p(long[] jArr, long[] jArr2) {
        long[] m10 = e.m();
        i(jArr, m10);
        m(m10, jArr2);
    }

    public static void q(long[] jArr, long[] jArr2) {
        long[] m10 = e.m();
        i(jArr, m10);
        b(jArr2, m10, jArr2);
    }

    public static void r(long[] jArr, int i10, long[] jArr2) {
        long[] m10 = e.m();
        i(jArr, m10);
        while (true) {
            m(m10, jArr2);
            i10--;
            if (i10 > 0) {
                i(jArr2, m10);
            } else {
                return;
            }
        }
    }

    public static int s(long[] jArr) {
        return ((int) jArr[0]) & 1;
    }
}
