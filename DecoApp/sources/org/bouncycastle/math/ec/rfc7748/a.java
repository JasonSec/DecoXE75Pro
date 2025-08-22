package org.bouncycastle.math.ec.rfc7748;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.security.SecureRandom;
import kotlin.jvm.internal.n;
import pe.h;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int f100301a = 32;

    /* renamed from: b  reason: collision with root package name */
    public static final int f100302b = 32;

    /* renamed from: c  reason: collision with root package name */
    private static final int f100303c = 486662;

    /* renamed from: d  reason: collision with root package name */
    private static final int f100304d = 121666;

    /* renamed from: org.bouncycastle.math.ec.rfc7748.a$a  reason: collision with other inner class name */
    private static class C0668a extends b {
        private C0668a() {
        }
    }

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final b f100305a = new b();

        private b() {
        }
    }

    public static boolean a(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        h(bArr, i10, bArr2, i11, bArr3, i12);
        return !org.bouncycastle.util.a.e(bArr3, i12, 32);
    }

    private static int b(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        return (bArr[i12 + 1] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i11] & 255) << 8) | ((bArr[i12] & 255) << 16);
    }

    private static void c(byte[] bArr, int i10, int[] iArr) {
        for (int i11 = 0; i11 < 8; i11++) {
            iArr[i11] = b(bArr, (i11 * 4) + i10);
        }
        iArr[0] = iArr[0] & -8;
        int i12 = iArr[7] & Integer.MAX_VALUE;
        iArr[7] = i12;
        iArr[7] = i12 | 1073741824;
    }

    public static void d(SecureRandom secureRandom, byte[] bArr) {
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & 248);
        byte b10 = (byte) (bArr[31] & n.f92537c);
        bArr[31] = b10;
        bArr[31] = (byte) (b10 | h.J);
    }

    public static void e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        i(bArr, i10, bArr2, i11);
    }

    private static void f(int[] iArr, int[] iArr2) {
        int[] k10 = b.k();
        int[] k11 = b.k();
        b.d(iArr, iArr2, k10, k11);
        b.L(k10, k10);
        b.L(k11, k11);
        b.E(k10, k11, iArr);
        b.N(k10, k11, k10);
        b.D(k10, f100304d, iArr2);
        b.a(iArr2, k11, iArr2);
        b.E(iArr2, k10, iArr2);
    }

    public static void g() {
        org.bouncycastle.math.ec.rfc8032.a.X();
    }

    public static void h(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        int[] iArr = new int[8];
        c(bArr, i10, iArr);
        int[] k10 = b.k();
        b.n(bArr2, i11, k10);
        int[] k11 = b.k();
        b.j(k10, 0, k11, 0);
        int[] k12 = b.k();
        k12[0] = 1;
        int[] k13 = b.k();
        k13[0] = 1;
        int[] k14 = b.k();
        int[] k15 = b.k();
        int[] k16 = b.k();
        int i13 = 254;
        int i14 = 1;
        while (true) {
            b.d(k13, k14, k15, k13);
            b.d(k11, k12, k14, k11);
            b.E(k15, k11, k15);
            b.E(k13, k14, k13);
            b.L(k14, k14);
            b.L(k11, k11);
            b.N(k14, k11, k16);
            b.D(k16, f100304d, k12);
            b.a(k12, k11, k12);
            b.E(k12, k16, k12);
            b.E(k11, k14, k11);
            b.d(k15, k13, k13, k14);
            b.L(k13, k13);
            b.L(k14, k14);
            b.E(k14, k10, k14);
            i13--;
            int i15 = (iArr[i13 >>> 5] >>> (i13 & 31)) & 1;
            int i16 = i14 ^ i15;
            b.m(i16, k11, k13);
            b.m(i16, k12, k14);
            if (i13 < 3) {
                break;
            }
            i14 = i15;
        }
        for (int i17 = 0; i17 < 3; i17++) {
            f(k11, k12);
        }
        b.x(k12, k12);
        b.E(k11, k12, k11);
        b.G(k11);
        b.s(k11, bArr3, i12);
    }

    public static void i(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] k10 = b.k();
        int[] k11 = b.k();
        org.bouncycastle.math.ec.rfc8032.a.d0(b.f100305a, bArr, i10, k10, k11);
        b.d(k11, k10, k10, k11);
        b.x(k11, k11);
        b.E(k10, k11, k10);
        b.G(k10);
        b.s(k10, bArr2, i11);
    }
}
