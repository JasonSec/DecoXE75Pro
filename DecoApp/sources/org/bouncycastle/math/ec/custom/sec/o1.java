package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import vo.b;
import vo.i;
import vo.o;

public class o1 {

    /* renamed from: a  reason: collision with root package name */
    private static final long f100076a = 1;

    /* renamed from: b  reason: collision with root package name */
    private static final long f100077b = 562949953421311L;

    public static void a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void b(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr2[6] ^ jArr[6];
    }

    public static void c(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    private static void d(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr2[0] ^ jArr[0];
        jArr2[1] = jArr2[1] ^ jArr[1];
        jArr2[2] = jArr2[2] ^ jArr[2];
        jArr2[3] = jArr2[3] ^ jArr[3];
    }

    public static long[] e(BigInteger bigInteger) {
        return o.U(193, bigInteger);
    }

    public static void f(long[] jArr, long[] jArr2) {
        long[] o10 = i.o();
        i.k(jArr, jArr2);
        for (int i10 = 1; i10 < 193; i10 += 2) {
            k(jArr2, o10);
            o(o10, jArr2);
            k(jArr2, o10);
            o(o10, jArr2);
            d(jArr, jArr2);
        }
    }

    protected static void g(long[] jArr) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = jArr[4];
        long j15 = jArr[5];
        long j16 = jArr[6];
        long j17 = jArr[7];
        jArr[0] = j10 ^ (j11 << 49);
        jArr[1] = (j11 >>> 15) ^ (j12 << 34);
        jArr[2] = (j12 >>> 30) ^ (j13 << 19);
        jArr[3] = ((j13 >>> 45) ^ (j14 << 4)) ^ (j15 << 53);
        jArr[4] = ((j14 >>> 60) ^ (j16 << 38)) ^ (j15 >>> 11);
        jArr[5] = (j16 >>> 26) ^ (j17 << 23);
        jArr[6] = j17 >>> 41;
        jArr[7] = 0;
    }

    protected static void h(long[] jArr, long[] jArr2) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        jArr2[0] = j10 & f100077b;
        jArr2[1] = ((j10 >>> 49) ^ (j11 << 15)) & f100077b;
        jArr2[2] = ((j11 >>> 34) ^ (j12 << 30)) & f100077b;
        jArr2[3] = (j12 >>> 19) ^ (j13 << 45);
    }

    protected static void i(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        h(jArr, jArr4);
        h(jArr2, jArr5);
        long[] jArr6 = new long[8];
        long[] jArr7 = jArr6;
        long[] jArr8 = jArr3;
        j(jArr7, jArr4[0], jArr5[0], jArr8, 0);
        j(jArr7, jArr4[1], jArr5[1], jArr8, 1);
        j(jArr7, jArr4[2], jArr5[2], jArr8, 2);
        j(jArr7, jArr4[3], jArr5[3], jArr8, 3);
        for (int i10 = 5; i10 > 0; i10--) {
            jArr3[i10] = jArr3[i10] ^ jArr3[i10 - 1];
        }
        j(jArr6, jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        j(jArr6, jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 3);
        for (int i11 = 7; i11 > 1; i11--) {
            jArr3[i11] = jArr3[i11] ^ jArr3[i11 - 2];
        }
        long j10 = jArr4[0] ^ jArr4[2];
        long j11 = jArr4[1] ^ jArr4[3];
        long j12 = jArr5[0] ^ jArr5[2];
        long j13 = jArr5[1] ^ jArr5[3];
        j(jArr6, j10 ^ j11, j12 ^ j13, jArr3, 3);
        long[] jArr9 = new long[3];
        long[] jArr10 = jArr6;
        long[] jArr11 = jArr9;
        j(jArr6, j10, j12, jArr11, 0);
        j(jArr10, j11, j13, jArr11, 1);
        long j14 = jArr9[0];
        long j15 = jArr9[1];
        long j16 = jArr9[2];
        jArr3[2] = jArr3[2] ^ j14;
        jArr3[3] = jArr3[3] ^ (j14 ^ j15);
        jArr3[4] = jArr3[4] ^ (j16 ^ j15);
        jArr3[5] = jArr3[5] ^ j16;
        g(jArr3);
    }

    protected static void j(long[] jArr, long j10, long j11, long[] jArr2, int i10) {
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
        int i11 = (int) j12;
        long j17 = (jArr[(i11 >>> 3) & 7] << 3) ^ jArr[i11 & 7];
        long j18 = 0;
        int i12 = 36;
        do {
            int i13 = (int) (j12 >>> i12);
            long j19 = (((jArr[i13 & 7] ^ (jArr[(i13 >>> 3) & 7] << 3)) ^ (jArr[(i13 >>> 6) & 7] << 6)) ^ (jArr[(i13 >>> 9) & 7] << 9)) ^ (jArr[(i13 >>> 12) & 7] << 12);
            j17 ^= j19 << i12;
            j18 ^= j19 >>> (-i12);
            i12 -= 15;
        } while (i12 > 0);
        jArr2[i10] = jArr2[i10] ^ (f100077b & j17);
        int i14 = i10 + 1;
        jArr2[i14] = jArr2[i14] ^ ((j17 >>> 49) ^ (j18 << 15));
    }

    protected static void k(long[] jArr, long[] jArr2) {
        b.d(jArr, 0, 3, jArr2, 0);
        jArr2[6] = jArr[3] & 1;
    }

    public static void l(long[] jArr, long[] jArr2) {
        if (!i.A(jArr)) {
            long[] m10 = i.m();
            long[] m11 = i.m();
            r(jArr, m10);
            t(m10, 1, m11);
            m(m10, m11, m10);
            t(m11, 1, m11);
            m(m10, m11, m10);
            t(m10, 3, m11);
            m(m10, m11, m10);
            t(m10, 6, m11);
            m(m10, m11, m10);
            t(m10, 12, m11);
            m(m10, m11, m10);
            t(m10, 24, m11);
            m(m10, m11, m10);
            t(m10, 48, m11);
            m(m10, m11, m10);
            t(m10, 96, m11);
            m(m10, m11, jArr2);
            return;
        }
        throw new IllegalStateException();
    }

    public static void m(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] o10 = i.o();
        i(jArr, jArr2, o10);
        o(o10, jArr3);
    }

    public static void n(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] o10 = i.o();
        i(jArr, jArr2, o10);
        b(jArr3, o10, jArr3);
    }

    public static void o(long[] jArr, long[] jArr2) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = jArr[4];
        long j15 = jArr[5];
        long j16 = jArr[6];
        long j17 = j14 ^ (j16 >>> 50);
        long j18 = (j13 ^ ((j16 >>> 1) ^ (j16 << 14))) ^ (j15 >>> 50);
        long j19 = j10 ^ (j17 << 63);
        long j20 = (j11 ^ (j15 << 63)) ^ ((j17 >>> 1) ^ (j17 << 14));
        long j21 = ((j12 ^ (j16 << 63)) ^ ((j15 >>> 1) ^ (j15 << 14))) ^ (j17 >>> 50);
        long j22 = j18 >>> 1;
        jArr2[0] = (j19 ^ j22) ^ (j22 << 15);
        jArr2[1] = (j22 >>> 49) ^ j20;
        jArr2[2] = j21;
        jArr2[3] = 1 & j18;
    }

    public static void p(long[] jArr, int i10) {
        int i11 = i10 + 3;
        long j10 = jArr[i11];
        long j11 = j10 >>> 1;
        jArr[i10] = jArr[i10] ^ ((j11 << 15) ^ j11);
        int i12 = i10 + 1;
        jArr[i12] = (j11 >>> 49) ^ jArr[i12];
        jArr[i11] = j10 & 1;
    }

    public static void q(long[] jArr, long[] jArr2) {
        long m10 = b.m(jArr[0]);
        long m11 = b.m(jArr[1]);
        long j10 = (m10 & 4294967295L) | (m11 << 32);
        long j11 = (m10 >>> 32) | (m11 & -4294967296L);
        long m12 = b.m(jArr[2]);
        long j12 = (m12 & 4294967295L) ^ (jArr[3] << 32);
        long j13 = m12 >>> 32;
        jArr2[0] = j10 ^ (j11 << 8);
        jArr2[1] = ((j12 ^ (j13 << 8)) ^ (j11 >>> 56)) ^ (j11 << 33);
        jArr2[2] = (j11 >>> 31) ^ ((j13 >>> 56) ^ (j13 << 33));
        jArr2[3] = j13 >>> 31;
    }

    public static void r(long[] jArr, long[] jArr2) {
        long[] o10 = i.o();
        k(jArr, o10);
        o(o10, jArr2);
    }

    public static void s(long[] jArr, long[] jArr2) {
        long[] o10 = i.o();
        k(jArr, o10);
        b(jArr2, o10, jArr2);
    }

    public static void t(long[] jArr, int i10, long[] jArr2) {
        long[] o10 = i.o();
        k(jArr, o10);
        while (true) {
            o(o10, jArr2);
            i10--;
            if (i10 > 0) {
                k(jArr2, o10);
            } else {
                return;
            }
        }
    }

    public static int u(long[] jArr) {
        return ((int) jArr[0]) & 1;
    }
}
