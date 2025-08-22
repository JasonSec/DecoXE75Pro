package org.bouncycastle.math.ec.rfc7748;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.security.SecureRandom;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final int f100312a = 56;

    /* renamed from: b  reason: collision with root package name */
    public static final int f100313b = 56;

    /* renamed from: c  reason: collision with root package name */
    private static final int f100314c = 156326;

    /* renamed from: d  reason: collision with root package name */
    private static final int f100315d = 39082;

    private static class a extends d {
        private a() {
        }
    }

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final b f100316a = new b();

        private b() {
        }
    }

    public static boolean a(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        h(bArr, i10, bArr2, i11, bArr3, i12);
        return !org.bouncycastle.util.a.e(bArr3, i12, 56);
    }

    private static int b(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        return (bArr[i12 + 1] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i11] & 255) << 8) | ((bArr[i12] & 255) << 16);
    }

    private static void c(byte[] bArr, int i10, int[] iArr) {
        for (int i11 = 0; i11 < 14; i11++) {
            iArr[i11] = b(bArr, (i11 * 4) + i10);
        }
        iArr[0] = iArr[0] & -4;
        iArr[13] = iArr[13] | Integer.MIN_VALUE;
    }

    public static void d(SecureRandom secureRandom, byte[] bArr) {
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & 252);
        bArr[55] = (byte) (bArr[55] | 128);
    }

    public static void e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        i(bArr, i10, bArr2, i11);
    }

    private static void f(int[] iArr, int[] iArr2) {
        int[] j10 = d.j();
        int[] j11 = d.j();
        d.a(iArr, iArr2, j10);
        d.O(iArr, iArr2, j11);
        d.M(j10, j10);
        d.M(j11, j11);
        d.F(j10, j11, iArr);
        d.O(j10, j11, j10);
        d.E(j10, f100315d, iArr2);
        d.a(iArr2, j11, iArr2);
        d.F(iArr2, j10, iArr2);
    }

    public static void g() {
        org.bouncycastle.math.ec.rfc8032.b.P();
    }

    public static void h(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        int[] iArr = new int[14];
        c(bArr, i10, iArr);
        int[] j10 = d.j();
        d.m(bArr2, i11, j10);
        int[] j11 = d.j();
        d.i(j10, 0, j11, 0);
        int[] j12 = d.j();
        j12[0] = 1;
        int[] j13 = d.j();
        j13[0] = 1;
        int[] j14 = d.j();
        int[] j15 = d.j();
        int[] j16 = d.j();
        int i13 = 447;
        int i14 = 1;
        while (true) {
            d.a(j13, j14, j15);
            d.O(j13, j14, j13);
            d.a(j11, j12, j14);
            d.O(j11, j12, j11);
            d.F(j15, j11, j15);
            d.F(j13, j14, j13);
            d.M(j14, j14);
            d.M(j11, j11);
            d.O(j14, j11, j16);
            d.E(j16, f100315d, j12);
            d.a(j12, j11, j12);
            d.F(j12, j16, j12);
            d.F(j11, j14, j11);
            d.O(j15, j13, j14);
            d.a(j15, j13, j13);
            d.M(j13, j13);
            d.M(j14, j14);
            d.F(j14, j10, j14);
            i13--;
            int i15 = (iArr[i13 >>> 5] >>> (i13 & 31)) & 1;
            int i16 = i14 ^ i15;
            d.l(i16, j11, j13);
            d.l(i16, j12, j14);
            if (i13 < 2) {
                break;
            }
            i14 = i15;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            f(j11, j12);
        }
        d.y(j12, j12);
        d.F(j11, j12, j11);
        d.H(j11);
        d.s(j11, bArr3, i12);
    }

    public static void i(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] j10 = d.j();
        int[] j11 = d.j();
        org.bouncycastle.math.ec.rfc8032.b.V(b.f100316a, bArr, i10, j10, j11);
        d.y(j10, j10);
        d.F(j10, j11, j10);
        d.M(j10, j10);
        d.H(j10);
        d.s(j10, bArr2, i11);
    }
}
