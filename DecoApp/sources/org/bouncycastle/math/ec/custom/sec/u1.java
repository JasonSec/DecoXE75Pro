package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;
import jcifs.smb.e1;
import vo.b;
import vo.i;
import vo.o;

public class u1 {

    /* renamed from: a  reason: collision with root package name */
    private static final long f100142a = 2199023255551L;

    /* renamed from: b  reason: collision with root package name */
    private static final long f100143b = 576460752303423487L;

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
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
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
        return o.U(e1.Z2, bigInteger);
    }

    public static void f(long[] jArr, long[] jArr2) {
        long[] o10 = i.o();
        i.k(jArr, jArr2);
        for (int i10 = 1; i10 < 233; i10 += 2) {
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
        jArr[0] = j10 ^ (j11 << 59);
        jArr[1] = (j11 >>> 5) ^ (j12 << 54);
        jArr[2] = (j12 >>> 10) ^ (j13 << 49);
        jArr[3] = (j13 >>> 15) ^ (j14 << 44);
        jArr[4] = (j14 >>> 20) ^ (j15 << 39);
        jArr[5] = (j15 >>> 25) ^ (j16 << 34);
        jArr[6] = (j16 >>> 30) ^ (j17 << 29);
        jArr[7] = j17 >>> 35;
    }

    protected static void h(long[] jArr, long[] jArr2) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        jArr2[0] = j10 & f100143b;
        jArr2[1] = ((j10 >>> 59) ^ (j11 << 5)) & f100143b;
        jArr2[2] = ((j11 >>> 54) ^ (j12 << 10)) & f100143b;
        jArr2[3] = (j12 >>> 49) ^ (j13 << 15);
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
        int i12 = 54;
        do {
            int i13 = (int) (j12 >>> i12);
            long j19 = jArr[i13 & 7] ^ (jArr[(i13 >>> 3) & 7] << 3);
            j17 ^= j19 << i12;
            j18 ^= j19 >>> (-i12);
            i12 -= 6;
        } while (i12 > 0);
        jArr2[i10] = jArr2[i10] ^ (f100143b & j17);
        int i14 = i10 + 1;
        jArr2[i14] = jArr2[i14] ^ ((j17 >>> 59) ^ (j18 << 5));
    }

    protected static void k(long[] jArr, long[] jArr2) {
        b.d(jArr, 0, 4, jArr2, 0);
    }

    public static void l(long[] jArr, long[] jArr2) {
        if (!i.A(jArr)) {
            long[] m10 = i.m();
            long[] m11 = i.m();
            r(jArr, m10);
            m(m10, jArr, m10);
            r(m10, m10);
            m(m10, jArr, m10);
            t(m10, 3, m11);
            m(m11, m10, m11);
            r(m11, m11);
            m(m11, jArr, m11);
            t(m11, 7, m10);
            m(m10, m11, m10);
            t(m10, 14, m11);
            m(m11, m10, m11);
            r(m11, m11);
            m(m11, jArr, m11);
            t(m11, 29, m10);
            m(m10, m11, m10);
            t(m10, 58, m11);
            m(m11, m10, m11);
            t(m11, 116, m10);
            m(m10, m11, m10);
            r(m10, jArr2);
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
        long j17 = jArr[7];
        long j18 = j15 ^ (j17 >>> 31);
        long j19 = (j14 ^ ((j17 >>> 41) ^ (j17 << 33))) ^ (j16 >>> 31);
        long j20 = ((j13 ^ (j17 << 23)) ^ ((j16 >>> 41) ^ (j16 << 33))) ^ (j18 >>> 31);
        long j21 = j10 ^ (j19 << 23);
        long j22 = ((j12 ^ (j16 << 23)) ^ ((j18 >>> 41) ^ (j18 << 33))) ^ (j19 >>> 31);
        long j23 = j20 >>> 41;
        jArr2[0] = j21 ^ j23;
        long j24 = j23 << 10;
        jArr2[1] = j24 ^ ((j11 ^ (j18 << 23)) ^ ((j19 >>> 41) ^ (j19 << 33)));
        jArr2[2] = j22;
        jArr2[3] = f100142a & j20;
    }

    public static void p(long[] jArr, int i10) {
        int i11 = i10 + 3;
        long j10 = jArr[i11];
        long j11 = j10 >>> 41;
        jArr[i10] = jArr[i10] ^ j11;
        int i12 = i10 + 1;
        jArr[i12] = (j11 << 10) ^ jArr[i12];
        jArr[i11] = j10 & f100142a;
    }

    public static void q(long[] jArr, long[] jArr2) {
        long[] jArr3 = jArr2;
        long m10 = b.m(jArr[0]);
        long m11 = b.m(jArr[1]);
        long j10 = (m10 & 4294967295L) | (m11 << 32);
        long j11 = (m10 >>> 32) | (m11 & -4294967296L);
        long m12 = b.m(jArr[2]);
        long m13 = b.m(jArr[3]);
        long j12 = (4294967295L & m12) | (m13 << 32);
        long j13 = (m12 >>> 32) | (m13 & -4294967296L);
        long j14 = j13 >>> 27;
        long j15 = j13 ^ ((j11 >>> 27) | (j13 << 37));
        long j16 = j11 ^ (j11 << 37);
        long[] o10 = i.o();
        int[] iArr = {32, 117, 191};
        int i10 = 0;
        for (int i11 = 3; i10 < i11; i11 = 3) {
            int i12 = iArr[i10];
            int i13 = i12 >>> 6;
            int i14 = i12 & 63;
            o10[i13] = o10[i13] ^ (j16 << i14);
            int i15 = i13 + 1;
            int i16 = -i14;
            o10[i15] = o10[i15] ^ ((j15 << i14) | (j16 >>> i16));
            int i17 = i13 + 2;
            o10[i17] = o10[i17] ^ ((j14 << i14) | (j15 >>> i16));
            int i18 = i13 + 3;
            o10[i18] = o10[i18] ^ (j14 >>> i16);
            i10++;
        }
        o(o10, jArr3);
        jArr3[0] = jArr3[0] ^ j10;
        jArr3[1] = jArr3[1] ^ j12;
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
        return ((int) (jArr[0] ^ (jArr[2] >>> 31))) & 1;
    }
}
