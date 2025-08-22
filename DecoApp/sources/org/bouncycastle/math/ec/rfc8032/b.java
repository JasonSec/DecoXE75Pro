package org.bouncycastle.math.ec.rfc8032;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.security.SecureRandom;
import kotlin.jvm.internal.n;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.math.ec.rfc7748.c;
import vo.o;

public abstract class b {
    private static final int A = 96434764;
    private static final int B = 227822194;
    private static final int C = 149865618;
    private static final int D = 550336261;
    private static final int[] E = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};
    private static final int[] F = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};
    private static final int G = -39081;
    private static final int H = 7;
    private static final int I = 5;
    private static final int J = 5;
    private static final int K = 18;
    private static final int L = 16;
    private static final int M = 15;
    private static final Object N = new Object();
    private static d[] O = null;
    private static int[] P = null;

    /* renamed from: a  reason: collision with root package name */
    private static final long f100364a = 67108863;

    /* renamed from: b  reason: collision with root package name */
    private static final long f100365b = 268435455;

    /* renamed from: c  reason: collision with root package name */
    private static final long f100366c = 4294967295L;

    /* renamed from: d  reason: collision with root package name */
    private static final int f100367d = 14;

    /* renamed from: e  reason: collision with root package name */
    private static final int f100368e = 57;

    /* renamed from: f  reason: collision with root package name */
    private static final int f100369f = 14;

    /* renamed from: g  reason: collision with root package name */
    private static final int f100370g = 57;

    /* renamed from: h  reason: collision with root package name */
    public static final int f100371h = 64;

    /* renamed from: i  reason: collision with root package name */
    public static final int f100372i = 57;

    /* renamed from: j  reason: collision with root package name */
    public static final int f100373j = 57;

    /* renamed from: k  reason: collision with root package name */
    public static final int f100374k = 114;

    /* renamed from: l  reason: collision with root package name */
    private static final byte[] f100375l = {jcifs.internal.smb1.trans.a.f91201k2, 105, 103, 69, 100, jcifs.internal.smb1.c.f91091j1, jcifs.internal.smb1.c.f91091j1, 56};

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f100376m = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    /* renamed from: n  reason: collision with root package name */
    private static final int[] f100377n = {-1420278541, 595116690, -1916432555, 560775794, -1361693040, -1001465015, 2093622249, -1, -1, -1, -1, -1, -1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK};

    /* renamed from: o  reason: collision with root package name */
    private static final int f100378o = 78101261;

    /* renamed from: p  reason: collision with root package name */
    private static final int f100379p = 141809365;

    /* renamed from: q  reason: collision with root package name */
    private static final int f100380q = 175155932;

    /* renamed from: r  reason: collision with root package name */
    private static final int f100381r = 64542499;

    /* renamed from: s  reason: collision with root package name */
    private static final int f100382s = 158326419;

    /* renamed from: t  reason: collision with root package name */
    private static final int f100383t = 191173276;

    /* renamed from: u  reason: collision with root package name */
    private static final int f100384u = 104575268;

    /* renamed from: v  reason: collision with root package name */
    private static final int f100385v = 137584065;

    /* renamed from: w  reason: collision with root package name */
    private static final int f100386w = 43969588;

    /* renamed from: x  reason: collision with root package name */
    private static final int f100387x = 30366549;

    /* renamed from: y  reason: collision with root package name */
    private static final int f100388y = 163752818;

    /* renamed from: z  reason: collision with root package name */
    private static final int f100389z = 258169998;

    /* renamed from: org.bouncycastle.math.ec.rfc8032.b$b  reason: collision with other inner class name */
    public static final class C0670b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f100390a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f100391b = 1;
    }

    private static class c extends org.bouncycastle.math.ec.rfc7748.d {
        private c() {
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        int[] f100392a;

        /* renamed from: b  reason: collision with root package name */
        int[] f100393b;

        /* renamed from: c  reason: collision with root package name */
        int[] f100394c;

        private d() {
            this.f100392a = org.bouncycastle.math.ec.rfc7748.d.j();
            this.f100393b = org.bouncycastle.math.ec.rfc7748.d.j();
            this.f100394c = org.bouncycastle.math.ec.rfc7748.d.j();
        }
    }

    private static class e {

        /* renamed from: a  reason: collision with root package name */
        int[] f100395a;

        /* renamed from: b  reason: collision with root package name */
        int[] f100396b;

        private e() {
            this.f100395a = org.bouncycastle.math.ec.rfc7748.d.j();
            this.f100396b = org.bouncycastle.math.ec.rfc7748.d.j();
        }
    }

    private static void A(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        if (b(bArr3)) {
            m0 i15 = i();
            byte[] bArr6 = new byte[114];
            byte[] bArr7 = bArr;
            int i16 = i10;
            i15.update(bArr, i10, 57);
            i15.g(bArr6, 0, 114);
            byte[] bArr8 = new byte[57];
            Q(bArr6, 0, bArr8);
            y(i15, bArr6, bArr8, bArr2, i11, bArr3, b10, bArr4, i12, i13, bArr5, i14);
            return;
        }
        throw new IllegalArgumentException("ctx");
    }

    private static boolean B(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13) {
        byte[] bArr5 = bArr;
        int i14 = i10;
        byte[] bArr6 = bArr2;
        int i15 = i11;
        if (b(bArr3)) {
            byte[] g10 = g(bArr, i14, 57);
            byte[] g11 = g(bArr, i14 + 57, 57);
            if (!e(g10)) {
                return false;
            }
            int[] iArr = new int[14];
            if (!f(g11, iArr)) {
                return false;
            }
            d dVar = new d();
            if (!n(bArr6, i15, true, dVar)) {
                return false;
            }
            m0 i16 = i();
            byte[] bArr7 = new byte[114];
            p(i16, b10, bArr3);
            i16.update(g10, 0, 57);
            i16.update(bArr6, i15, 57);
            i16.update(bArr4, i12, i13);
            i16.g(bArr7, 0, 114);
            int[] iArr2 = new int[14];
            o(R(bArr7), 0, iArr2);
            d dVar2 = new d();
            X(iArr, iArr2, dVar, dVar2);
            byte[] bArr8 = new byte[57];
            return t(dVar2, bArr8, 0) != 0 && org.bouncycastle.util.a.g(bArr8, g10);
        }
        throw new IllegalArgumentException("ctx");
    }

    private static boolean C(int[] iArr, int[] iArr2, int[] iArr3) {
        return org.bouncycastle.math.ec.rfc7748.d.D(iArr) && org.bouncycastle.math.ec.rfc7748.d.e(iArr2, iArr3);
    }

    private static void D(d dVar, d dVar2) {
        int[] j10 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j11 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j12 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j13 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j14 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j15 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j16 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j17 = org.bouncycastle.math.ec.rfc7748.d.j();
        org.bouncycastle.math.ec.rfc7748.d.F(dVar.f100394c, dVar2.f100394c, j10);
        org.bouncycastle.math.ec.rfc7748.d.M(j10, j11);
        org.bouncycastle.math.ec.rfc7748.d.F(dVar.f100392a, dVar2.f100392a, j12);
        org.bouncycastle.math.ec.rfc7748.d.F(dVar.f100393b, dVar2.f100393b, j13);
        org.bouncycastle.math.ec.rfc7748.d.F(j12, j13, j14);
        org.bouncycastle.math.ec.rfc7748.d.E(j14, 39081, j14);
        org.bouncycastle.math.ec.rfc7748.d.a(j11, j14, j15);
        org.bouncycastle.math.ec.rfc7748.d.O(j11, j14, j16);
        org.bouncycastle.math.ec.rfc7748.d.a(dVar.f100392a, dVar.f100393b, j11);
        org.bouncycastle.math.ec.rfc7748.d.a(dVar2.f100392a, dVar2.f100393b, j14);
        org.bouncycastle.math.ec.rfc7748.d.F(j11, j14, j17);
        org.bouncycastle.math.ec.rfc7748.d.a(j13, j12, j11);
        org.bouncycastle.math.ec.rfc7748.d.O(j13, j12, j14);
        org.bouncycastle.math.ec.rfc7748.d.f(j11);
        org.bouncycastle.math.ec.rfc7748.d.O(j17, j11, j17);
        org.bouncycastle.math.ec.rfc7748.d.F(j17, j10, j17);
        org.bouncycastle.math.ec.rfc7748.d.F(j14, j10, j14);
        org.bouncycastle.math.ec.rfc7748.d.F(j15, j17, dVar2.f100392a);
        org.bouncycastle.math.ec.rfc7748.d.F(j14, j16, dVar2.f100393b);
        org.bouncycastle.math.ec.rfc7748.d.F(j15, j16, dVar2.f100394c);
    }

    private static void E(e eVar, d dVar) {
        int[] j10 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j11 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j12 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j13 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j14 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j15 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j16 = org.bouncycastle.math.ec.rfc7748.d.j();
        org.bouncycastle.math.ec.rfc7748.d.M(dVar.f100394c, j10);
        org.bouncycastle.math.ec.rfc7748.d.F(eVar.f100395a, dVar.f100392a, j11);
        org.bouncycastle.math.ec.rfc7748.d.F(eVar.f100396b, dVar.f100393b, j12);
        org.bouncycastle.math.ec.rfc7748.d.F(j11, j12, j13);
        org.bouncycastle.math.ec.rfc7748.d.E(j13, 39081, j13);
        org.bouncycastle.math.ec.rfc7748.d.a(j10, j13, j14);
        org.bouncycastle.math.ec.rfc7748.d.O(j10, j13, j15);
        org.bouncycastle.math.ec.rfc7748.d.a(eVar.f100395a, eVar.f100396b, j10);
        org.bouncycastle.math.ec.rfc7748.d.a(dVar.f100392a, dVar.f100393b, j13);
        org.bouncycastle.math.ec.rfc7748.d.F(j10, j13, j16);
        org.bouncycastle.math.ec.rfc7748.d.a(j12, j11, j10);
        org.bouncycastle.math.ec.rfc7748.d.O(j12, j11, j13);
        org.bouncycastle.math.ec.rfc7748.d.f(j10);
        org.bouncycastle.math.ec.rfc7748.d.O(j16, j10, j16);
        org.bouncycastle.math.ec.rfc7748.d.F(j16, dVar.f100394c, j16);
        org.bouncycastle.math.ec.rfc7748.d.F(j13, dVar.f100394c, j13);
        org.bouncycastle.math.ec.rfc7748.d.F(j14, j16, dVar.f100392a);
        org.bouncycastle.math.ec.rfc7748.d.F(j13, j15, dVar.f100393b);
        org.bouncycastle.math.ec.rfc7748.d.F(j14, j15, dVar.f100394c);
    }

    private static void F(boolean z10, d dVar, d dVar2) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] j10 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j11 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j12 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j13 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j14 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j15 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j16 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j17 = org.bouncycastle.math.ec.rfc7748.d.j();
        if (z10) {
            org.bouncycastle.math.ec.rfc7748.d.O(dVar.f100393b, dVar.f100392a, j17);
            iArr2 = j11;
            iArr3 = j14;
            iArr4 = j15;
            iArr = j16;
        } else {
            org.bouncycastle.math.ec.rfc7748.d.a(dVar.f100393b, dVar.f100392a, j17);
            iArr3 = j11;
            iArr2 = j14;
            iArr = j15;
            iArr4 = j16;
        }
        org.bouncycastle.math.ec.rfc7748.d.F(dVar.f100394c, dVar2.f100394c, j10);
        org.bouncycastle.math.ec.rfc7748.d.M(j10, j11);
        org.bouncycastle.math.ec.rfc7748.d.F(dVar.f100392a, dVar2.f100392a, j12);
        org.bouncycastle.math.ec.rfc7748.d.F(dVar.f100393b, dVar2.f100393b, j13);
        org.bouncycastle.math.ec.rfc7748.d.F(j12, j13, j14);
        org.bouncycastle.math.ec.rfc7748.d.E(j14, 39081, j14);
        org.bouncycastle.math.ec.rfc7748.d.a(j11, j14, iArr);
        org.bouncycastle.math.ec.rfc7748.d.O(j11, j14, iArr4);
        org.bouncycastle.math.ec.rfc7748.d.a(dVar2.f100392a, dVar2.f100393b, j14);
        org.bouncycastle.math.ec.rfc7748.d.F(j17, j14, j17);
        org.bouncycastle.math.ec.rfc7748.d.a(j13, j12, iArr3);
        org.bouncycastle.math.ec.rfc7748.d.O(j13, j12, iArr2);
        org.bouncycastle.math.ec.rfc7748.d.f(iArr3);
        org.bouncycastle.math.ec.rfc7748.d.O(j17, j11, j17);
        org.bouncycastle.math.ec.rfc7748.d.F(j17, j10, j17);
        org.bouncycastle.math.ec.rfc7748.d.F(j14, j10, j14);
        org.bouncycastle.math.ec.rfc7748.d.F(j15, j17, dVar2.f100392a);
        org.bouncycastle.math.ec.rfc7748.d.F(j14, j16, dVar2.f100393b);
        org.bouncycastle.math.ec.rfc7748.d.F(j15, j16, dVar2.f100394c);
    }

    private static d G(d dVar) {
        d dVar2 = new d();
        H(dVar, dVar2);
        return dVar2;
    }

    private static void H(d dVar, d dVar2) {
        org.bouncycastle.math.ec.rfc7748.d.i(dVar.f100392a, 0, dVar2.f100392a, 0);
        org.bouncycastle.math.ec.rfc7748.d.i(dVar.f100393b, 0, dVar2.f100393b, 0);
        org.bouncycastle.math.ec.rfc7748.d.i(dVar.f100394c, 0, dVar2.f100394c, 0);
    }

    private static void I(d dVar) {
        int[] j10 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j11 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j12 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j13 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j14 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j15 = org.bouncycastle.math.ec.rfc7748.d.j();
        org.bouncycastle.math.ec.rfc7748.d.a(dVar.f100392a, dVar.f100393b, j10);
        org.bouncycastle.math.ec.rfc7748.d.M(j10, j10);
        org.bouncycastle.math.ec.rfc7748.d.M(dVar.f100392a, j11);
        org.bouncycastle.math.ec.rfc7748.d.M(dVar.f100393b, j12);
        org.bouncycastle.math.ec.rfc7748.d.a(j11, j12, j13);
        org.bouncycastle.math.ec.rfc7748.d.f(j13);
        org.bouncycastle.math.ec.rfc7748.d.M(dVar.f100394c, j14);
        org.bouncycastle.math.ec.rfc7748.d.a(j14, j14, j14);
        org.bouncycastle.math.ec.rfc7748.d.f(j14);
        org.bouncycastle.math.ec.rfc7748.d.O(j13, j14, j15);
        org.bouncycastle.math.ec.rfc7748.d.O(j10, j13, j10);
        org.bouncycastle.math.ec.rfc7748.d.O(j11, j12, j11);
        org.bouncycastle.math.ec.rfc7748.d.F(j10, j15, dVar.f100392a);
        org.bouncycastle.math.ec.rfc7748.d.F(j13, j11, dVar.f100393b);
        org.bouncycastle.math.ec.rfc7748.d.F(j13, j15, dVar.f100394c);
    }

    private static void J(d dVar) {
        org.bouncycastle.math.ec.rfc7748.d.I(dVar.f100394c);
    }

    private static void K(int i10, int i11, e eVar) {
        int i12 = i10 * 16 * 2 * 16;
        for (int i13 = 0; i13 < 16; i13++) {
            int i14 = ((i13 ^ i11) - 1) >> 31;
            org.bouncycastle.math.ec.rfc7748.d.g(i14, P, i12, eVar.f100395a, 0);
            int i15 = i12 + 16;
            org.bouncycastle.math.ec.rfc7748.d.g(i14, P, i15, eVar.f100396b, 0);
            i12 = i15 + 16;
        }
    }

    private static void L(int[] iArr, int i10, int[] iArr2, d dVar) {
        int w10 = w(iArr, i10);
        int i11 = (w10 >>> 3) ^ 1;
        int i12 = (w10 ^ (-i11)) & 7;
        int i13 = 0;
        for (int i14 = 0; i14 < 8; i14++) {
            int i15 = ((i14 ^ i12) - 1) >> 31;
            org.bouncycastle.math.ec.rfc7748.d.g(i15, iArr2, i13, dVar.f100392a, 0);
            int i16 = i13 + 16;
            org.bouncycastle.math.ec.rfc7748.d.g(i15, iArr2, i16, dVar.f100393b, 0);
            int i17 = i16 + 16;
            org.bouncycastle.math.ec.rfc7748.d.g(i15, iArr2, i17, dVar.f100394c, 0);
            i13 = i17 + 16;
        }
        org.bouncycastle.math.ec.rfc7748.d.h(i11, dVar.f100392a);
    }

    private static int[] M(d dVar, int i10) {
        d G2 = G(dVar);
        d G3 = G(G2);
        I(G3);
        int[] k10 = org.bouncycastle.math.ec.rfc7748.d.k(i10 * 3);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            org.bouncycastle.math.ec.rfc7748.d.i(G2.f100392a, 0, k10, i11);
            int i13 = i11 + 16;
            org.bouncycastle.math.ec.rfc7748.d.i(G2.f100393b, 0, k10, i13);
            int i14 = i13 + 16;
            org.bouncycastle.math.ec.rfc7748.d.i(G2.f100394c, 0, k10, i14);
            i11 = i14 + 16;
            i12++;
            if (i12 == i10) {
                return k10;
            }
            D(G3, G2);
        }
    }

    private static d[] N(d dVar, int i10) {
        d G2 = G(dVar);
        I(G2);
        d[] dVarArr = new d[i10];
        dVarArr[0] = G(dVar);
        for (int i11 = 1; i11 < i10; i11++) {
            d G3 = G(dVarArr[i11 - 1]);
            dVarArr[i11] = G3;
            F(false, G2, G3);
        }
        return dVarArr;
    }

    private static void O(d dVar) {
        org.bouncycastle.math.ec.rfc7748.d.Q(dVar.f100392a);
        org.bouncycastle.math.ec.rfc7748.d.I(dVar.f100393b);
        org.bouncycastle.math.ec.rfc7748.d.I(dVar.f100394c);
    }

    public static void P() {
        synchronized (N) {
            if (P == null) {
                d dVar = new d();
                org.bouncycastle.math.ec.rfc7748.d.i(E, 0, dVar.f100392a, 0);
                org.bouncycastle.math.ec.rfc7748.d.i(F, 0, dVar.f100393b, 0);
                J(dVar);
                O = N(dVar, 32);
                P = org.bouncycastle.math.ec.rfc7748.d.k(160);
                int i10 = 0;
                for (int i11 = 0; i11 < 5; i11++) {
                    d[] dVarArr = new d[5];
                    d dVar2 = new d();
                    O(dVar2);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= 5) {
                            break;
                        }
                        F(true, dVar, dVar2);
                        I(dVar);
                        dVarArr[i12] = G(dVar);
                        if (i11 + i12 != 8) {
                            for (int i13 = 1; i13 < 18; i13++) {
                                I(dVar);
                            }
                        }
                        i12++;
                    }
                    d[] dVarArr2 = new d[16];
                    dVarArr2[0] = dVar2;
                    int i14 = 1;
                    for (int i15 = 0; i15 < 4; i15++) {
                        int i16 = 1 << i15;
                        int i17 = 0;
                        while (i17 < i16) {
                            d G2 = G(dVarArr2[i14 - i16]);
                            dVarArr2[i14] = G2;
                            F(false, dVarArr[i15], G2);
                            i17++;
                            i14++;
                        }
                    }
                    int[] k10 = org.bouncycastle.math.ec.rfc7748.d.k(16);
                    int[] j10 = org.bouncycastle.math.ec.rfc7748.d.j();
                    org.bouncycastle.math.ec.rfc7748.d.i(dVarArr2[0].f100394c, 0, j10, 0);
                    org.bouncycastle.math.ec.rfc7748.d.i(j10, 0, k10, 0);
                    int i18 = 0;
                    while (true) {
                        i18++;
                        if (i18 >= 16) {
                            break;
                        }
                        org.bouncycastle.math.ec.rfc7748.d.F(j10, dVarArr2[i18].f100394c, j10);
                        org.bouncycastle.math.ec.rfc7748.d.i(j10, 0, k10, i18 * 16);
                    }
                    org.bouncycastle.math.ec.rfc7748.d.z(j10, j10);
                    int i19 = i18 - 1;
                    int[] j11 = org.bouncycastle.math.ec.rfc7748.d.j();
                    while (i19 > 0) {
                        int i20 = i19 - 1;
                        org.bouncycastle.math.ec.rfc7748.d.i(k10, i20 * 16, j11, 0);
                        org.bouncycastle.math.ec.rfc7748.d.F(j11, j10, j11);
                        org.bouncycastle.math.ec.rfc7748.d.i(j11, 0, k10, i19 * 16);
                        org.bouncycastle.math.ec.rfc7748.d.F(j10, dVarArr2[i19].f100394c, j10);
                        i19 = i20;
                    }
                    org.bouncycastle.math.ec.rfc7748.d.i(j10, 0, k10, 0);
                    for (int i21 = 0; i21 < 16; i21++) {
                        d dVar3 = dVarArr2[i21];
                        org.bouncycastle.math.ec.rfc7748.d.i(k10, i21 * 16, dVar3.f100394c, 0);
                        int[] iArr = dVar3.f100392a;
                        org.bouncycastle.math.ec.rfc7748.d.F(iArr, dVar3.f100394c, iArr);
                        int[] iArr2 = dVar3.f100393b;
                        org.bouncycastle.math.ec.rfc7748.d.F(iArr2, dVar3.f100394c, iArr2);
                        org.bouncycastle.math.ec.rfc7748.d.i(dVar3.f100392a, 0, P, i10);
                        int i22 = i10 + 16;
                        org.bouncycastle.math.ec.rfc7748.d.i(dVar3.f100393b, 0, P, i22);
                        i10 = i22 + 16;
                    }
                }
            }
        }
    }

    private static void Q(byte[] bArr, int i10, byte[] bArr2) {
        System.arraycopy(bArr, i10, bArr2, 0, 56);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | 128);
        bArr2[56] = 0;
    }

    private static byte[] R(byte[] bArr) {
        byte[] bArr2 = bArr;
        long k10 = ((long) (k(bArr2, 4) << 4)) & 4294967295L;
        long l10 = ((long) l(bArr2, 7)) & 4294967295L;
        long k11 = ((long) (k(bArr2, 11) << 4)) & 4294967295L;
        long l11 = ((long) l(bArr2, 14)) & 4294967295L;
        long k12 = ((long) (k(bArr2, 18) << 4)) & 4294967295L;
        long l12 = ((long) l(bArr2, 21)) & 4294967295L;
        long k13 = ((long) (k(bArr2, 25) << 4)) & 4294967295L;
        long l13 = ((long) l(bArr2, 28)) & 4294967295L;
        long k14 = ((long) (k(bArr2, 32) << 4)) & 4294967295L;
        long l14 = ((long) l(bArr2, 35)) & 4294967295L;
        long k15 = ((long) (k(bArr2, 39) << 4)) & 4294967295L;
        long l15 = ((long) l(bArr2, 42)) & 4294967295L;
        long k16 = ((long) (k(bArr2, 46) << 4)) & 4294967295L;
        long l16 = ((long) l(bArr2, 49)) & 4294967295L;
        long k17 = ((long) (k(bArr2, 53) << 4)) & 4294967295L;
        long k18 = ((long) (k(bArr2, 74) << 4)) & 4294967295L;
        long l17 = ((long) l(bArr2, 77)) & 4294967295L;
        long k19 = ((long) (k(bArr2, 81) << 4)) & 4294967295L;
        long l18 = ((long) l(bArr2, 84)) & 4294967295L;
        long k20 = ((long) (k(bArr2, 88) << 4)) & 4294967295L;
        long l19 = ((long) l(bArr2, 91)) & 4294967295L;
        long k21 = ((long) (k(bArr2, 95) << 4)) & 4294967295L;
        long l20 = ((long) l(bArr2, 98)) & 4294967295L;
        long k22 = ((long) (k(bArr2, 102) << 4)) & 4294967295L;
        long l21 = ((long) l(bArr2, 105)) & 4294967295L;
        long k23 = ((long) (k(bArr2, 109) << 4)) & 4294967295L;
        long j10 = ((long) j(bArr2, 112)) & 4294967295L;
        long j11 = k19 + (j10 * 550336261);
        long j12 = k23 + (l21 >>> 28);
        long j13 = l21 & f100365b;
        long l22 = (((long) l(bArr2, 56)) & 4294967295L) + (j10 * 43969588) + (j12 * 30366549);
        long k24 = (((long) (k(bArr2, 60) << 4)) & 4294967295L) + (j10 * 30366549) + (j12 * 163752818);
        long l23 = (((long) l(bArr2, 63)) & 4294967295L) + (j10 * 163752818) + (j12 * 258169998);
        long k25 = (((long) (k(bArr2, 67) << 4)) & 4294967295L) + (j10 * 258169998) + (j12 * 96434764);
        long j14 = l17 + (j10 * 149865618) + (j12 * 550336261);
        long j15 = k22 + (l20 >>> 28);
        long j16 = l20 & f100365b;
        long l24 = (((long) l(bArr2, 70)) & 4294967295L) + (j10 * 96434764) + (j12 * 227822194) + (j13 * 149865618) + (j15 * 550336261);
        long j17 = k21 + (l19 >>> 28);
        long j18 = l19 & f100365b;
        long j19 = l23 + (j13 * 96434764) + (j15 * 227822194) + (j16 * 149865618) + (j17 * 550336261);
        long j20 = k24 + (j13 * 258169998) + (j15 * 96434764) + (j16 * 227822194) + (j17 * 149865618) + (j18 * 550336261);
        long j21 = k20 + (l18 >>> 28);
        long j22 = l18 & f100365b;
        long j23 = k18 + (j10 * 227822194) + (j12 * 149865618) + (j13 * 550336261) + (l24 >>> 28);
        long j24 = l24 & f100365b;
        long j25 = j14 + (j23 >>> 28);
        long j26 = j23 & f100365b;
        long j27 = j11 + (j25 >>> 28);
        long j28 = j25 & f100365b;
        long j29 = j22 + (j27 >>> 28);
        long j30 = j27 & f100365b;
        long j31 = k13 + (j30 * 43969588);
        long j32 = l13 + (j29 * 43969588) + (j30 * 30366549);
        long j33 = k14 + (j21 * 43969588) + (j29 * 30366549) + (j30 * 163752818);
        long j34 = l14 + (j18 * 43969588) + (j21 * 30366549) + (j29 * 163752818) + (j30 * 258169998);
        long j35 = k15 + (j17 * 43969588) + (j18 * 30366549) + (j21 * 163752818) + (j29 * 258169998) + (j30 * 96434764);
        long j36 = l15 + (j16 * 43969588) + (j17 * 30366549) + (j18 * 163752818) + (j21 * 258169998) + (j29 * 96434764) + (j30 * 227822194);
        long j37 = l16 + (j13 * 43969588) + (j15 * 30366549) + (j16 * 163752818) + (j17 * 258169998) + (j18 * 96434764) + (j21 * 227822194) + (j29 * 149865618) + (j30 * 550336261);
        long j38 = j19 + (j20 >>> 28);
        long j39 = j20 & f100365b;
        long j40 = k25 + (j13 * 227822194) + (j15 * 149865618) + (j16 * 550336261) + (j38 >>> 28);
        long j41 = j38 & f100365b;
        long j42 = j24 + (j40 >>> 28);
        long j43 = j40 & f100365b;
        long j44 = j26 + (j42 >>> 28);
        long j45 = j42 & f100365b;
        long j46 = l11 + (j45 * 43969588);
        long j47 = k12 + (j44 * 43969588) + (j45 * 30366549);
        long j48 = l12 + (j28 * 43969588) + (j44 * 30366549) + (j45 * 163752818);
        long j49 = j31 + (j28 * 30366549) + (j44 * 163752818) + (j45 * 258169998);
        long j50 = j32 + (j28 * 163752818) + (j44 * 258169998) + (j45 * 96434764);
        long j51 = j33 + (j28 * 258169998) + (j44 * 96434764) + (j45 * 227822194);
        long j52 = j35 + (j28 * 227822194) + (j44 * 149865618) + (j45 * 550336261);
        long j53 = k11 + (j43 * 43969588);
        long j54 = j46 + (j43 * 30366549);
        long j55 = j47 + (j43 * 163752818);
        long j56 = j48 + (j43 * 258169998);
        long j57 = j49 + (j43 * 96434764);
        long j58 = j50 + (j43 * 227822194);
        long j59 = j51 + (j43 * 149865618);
        long j60 = j34 + (j28 * 96434764) + (j44 * 227822194) + (j45 * 149865618) + (j43 * 550336261);
        long j61 = k17 + (j12 * 43969588) + (j13 * 30366549) + (j15 * 163752818) + (j16 * 258169998) + (j17 * 96434764) + (j18 * 227822194) + (j21 * 149865618) + (j29 * 550336261) + (j37 >>> 28);
        long j62 = j37 & f100365b;
        long j63 = l22 + (j13 * 163752818) + (j15 * 258169998) + (j16 * 96434764) + (j17 * 227822194) + (j18 * 149865618) + (j21 * 550336261) + (j61 >>> 28);
        long j64 = j61 & f100365b;
        long j65 = j39 + (j63 >>> 28);
        long j66 = j63 & f100365b;
        long j67 = j41 + (j65 >>> 28);
        long j68 = j65 & f100365b;
        long j69 = l10 + (j67 * 43969588);
        long j70 = j53 + (j67 * 30366549);
        long j71 = j54 + (j67 * 163752818);
        long j72 = j55 + (j67 * 258169998);
        long j73 = j56 + (j67 * 96434764);
        long j74 = j57 + (j67 * 227822194);
        long j75 = j59 + (j67 * 550336261);
        long j76 = j64 & f100364a;
        long j77 = (j66 * 4) + (j64 >>> 26) + 1;
        long l25 = (((long) l(bArr2, 0)) & 4294967295L) + (78101261 * j77);
        long j78 = j69 + (30366549 * j68) + (175155932 * j77);
        long j79 = j70 + (163752818 * j68) + (64542499 * j77);
        long j80 = j71 + (258169998 * j68) + (158326419 * j77);
        long j81 = j72 + (96434764 * j68) + (191173276 * j77);
        long j82 = j74 + (149865618 * j68) + (j77 * 137584065);
        long j83 = k10 + (43969588 * j68) + (141809365 * j77) + (l25 >>> 28);
        long j84 = l25 & f100365b;
        long j85 = j78 + (j83 >>> 28);
        long j86 = j83 & f100365b;
        long j87 = j79 + (j85 >>> 28);
        long j88 = j85 & f100365b;
        long j89 = j80 + (j87 >>> 28);
        long j90 = j87 & f100365b;
        long j91 = j81 + (j89 >>> 28);
        long j92 = j89 & f100365b;
        long j93 = j73 + (227822194 * j68) + (104575268 * j77) + (j91 >>> 28);
        long j94 = j91 & f100365b;
        long j95 = j82 + (j93 >>> 28);
        long j96 = j93 & f100365b;
        long j97 = j58 + (j67 * 149865618) + (j68 * 550336261) + (j95 >>> 28);
        long j98 = j95 & f100365b;
        long j99 = j75 + (j97 >>> 28);
        long j100 = j97 & f100365b;
        long j101 = j60 + (j99 >>> 28);
        long j102 = j99 & f100365b;
        long j103 = j52 + (j101 >>> 28);
        long j104 = j101 & f100365b;
        long j105 = j36 + (j28 * 149865618) + (j44 * 550336261) + (j103 >>> 28);
        long j106 = j103 & f100365b;
        long j107 = k16 + (j15 * 43969588) + (j16 * 30366549) + (j17 * 163752818) + (j18 * 258169998) + (j21 * 96434764) + (j29 * 227822194) + (j30 * 149865618) + (j28 * 550336261) + (j105 >>> 28);
        long j108 = j105 & f100365b;
        long j109 = j62 + (j107 >>> 28);
        long j110 = j107 & f100365b;
        long j111 = j76 + (j109 >>> 28);
        long j112 = j109 & f100365b;
        long j113 = j111 & f100364a;
        long j114 = (j111 >>> 26) - 1;
        long j115 = j84 - (j114 & 78101261);
        long j116 = (j86 - (j114 & 141809365)) + (j115 >> 28);
        long j117 = j115 & f100365b;
        long j118 = (j88 - (j114 & 175155932)) + (j116 >> 28);
        long j119 = j116 & f100365b;
        long j120 = (j90 - (j114 & 64542499)) + (j118 >> 28);
        long j121 = j118 & f100365b;
        long j122 = (j92 - (j114 & 158326419)) + (j120 >> 28);
        long j123 = j120 & f100365b;
        long j124 = (j94 - (j114 & 191173276)) + (j122 >> 28);
        long j125 = j122 & f100365b;
        long j126 = (j96 - (j114 & 104575268)) + (j124 >> 28);
        long j127 = j124 & f100365b;
        long j128 = (j98 - (j114 & 137584065)) + (j126 >> 28);
        long j129 = j126 & f100365b;
        long j130 = j100 + (j128 >> 28);
        long j131 = j128 & f100365b;
        long j132 = j102 + (j130 >> 28);
        long j133 = j130 & f100365b;
        long j134 = j104 + (j132 >> 28);
        long j135 = j132 & f100365b;
        long j136 = j106 + (j134 >> 28);
        long j137 = j134 & f100365b;
        long j138 = j108 + (j136 >> 28);
        long j139 = j136 & f100365b;
        long j140 = j110 + (j138 >> 28);
        long j141 = j138 & f100365b;
        long j142 = j112 + (j140 >> 28);
        long j143 = j140 & f100365b;
        long j144 = j142 & f100365b;
        byte[] bArr3 = new byte[57];
        s((j119 << 28) | j117, bArr3, 0);
        s((j123 << 28) | j121, bArr3, 7);
        s(j125 | (j127 << 28), bArr3, 14);
        s(j129 | (j131 << 28), bArr3, 21);
        s(j133 | (j135 << 28), bArr3, 28);
        s(j137 | (j139 << 28), bArr3, 35);
        s(j141 | (j143 << 28), bArr3, 42);
        s(((j113 + (j142 >> 28)) << 28) | j144, bArr3, 49);
        return bArr3;
    }

    private static void S(byte[] bArr, d dVar, d dVar2) {
        int[] iArr = new int[14];
        o(bArr, 0, iArr);
        o.u0(14, iArr, 2, 0);
        o.t(14, (~iArr[0]) & 1, iArr, f100377n, iArr);
        o.q0(14, iArr, 1);
        int[] M2 = M(dVar, 8);
        d dVar3 = new d();
        L(iArr, 111, M2, dVar2);
        for (int i10 = 110; i10 >= 0; i10--) {
            for (int i11 = 0; i11 < 4; i11++) {
                I(dVar2);
            }
            L(iArr, i10, M2, dVar3);
            D(dVar3, dVar2);
        }
        for (int i12 = 0; i12 < 2; i12++) {
            I(dVar2);
        }
    }

    private static void T(byte[] bArr, d dVar) {
        P();
        int[] iArr = new int[15];
        o(bArr, 0, iArr);
        iArr[14] = o.t(14, (~iArr[0]) & 1, iArr, f100377n, iArr) + 4;
        o.q0(15, iArr, 0);
        e eVar = new e();
        O(dVar);
        int i10 = 17;
        while (true) {
            int i11 = i10;
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = 0;
                for (int i14 = 0; i14 < 5; i14++) {
                    i13 = (i13 & (~(1 << i14))) ^ ((iArr[i11 >>> 5] >>> (i11 & 31)) << i14);
                    i11 += 18;
                }
                int i15 = (i13 >>> 4) & 1;
                K(i12, ((-i15) ^ i13) & 15, eVar);
                org.bouncycastle.math.ec.rfc7748.d.h(i15, eVar.f100395a);
                E(eVar, dVar);
            }
            i10--;
            if (i10 >= 0) {
                I(dVar);
            } else {
                return;
            }
        }
    }

    private static void U(byte[] bArr, byte[] bArr2, int i10) {
        d dVar = new d();
        T(bArr, dVar);
        if (t(dVar, bArr2, i10) == 0) {
            throw new IllegalStateException();
        }
    }

    public static void V(c.b bVar, byte[] bArr, int i10, int[] iArr, int[] iArr2) {
        if (bVar != null) {
            byte[] bArr2 = new byte[57];
            Q(bArr, i10, bArr2);
            d dVar = new d();
            T(bArr2, dVar);
            if (d(dVar.f100392a, dVar.f100393b, dVar.f100394c) != 0) {
                org.bouncycastle.math.ec.rfc7748.d.i(dVar.f100392a, 0, iArr, 0);
                org.bouncycastle.math.ec.rfc7748.d.i(dVar.f100393b, 0, iArr2, 0);
                return;
            }
            throw new IllegalStateException();
        }
        throw new NullPointerException("This method is only for use by X448");
    }

    private static void W(d dVar, d dVar2) {
        byte[] x10 = x(f100377n, 5);
        d[] N2 = N(dVar, 8);
        O(dVar2);
        int i10 = 446;
        while (true) {
            byte b10 = x10[i10];
            if (b10 != 0) {
                int i11 = b10 >> 31;
                boolean z10 = true;
                int i12 = (b10 ^ i11) >>> 1;
                if (i11 == 0) {
                    z10 = false;
                }
                F(z10, N2[i12], dVar2);
            }
            i10--;
            if (i10 >= 0) {
                I(dVar2);
            } else {
                return;
            }
        }
    }

    private static void X(int[] iArr, int[] iArr2, d dVar, d dVar2) {
        P();
        byte[] x10 = x(iArr, 7);
        byte[] x11 = x(iArr2, 5);
        d[] N2 = N(dVar, 8);
        O(dVar2);
        int i10 = 446;
        while (true) {
            byte b10 = x10[i10];
            boolean z10 = false;
            if (b10 != 0) {
                int i11 = b10 >> 31;
                F(i11 != 0, O[(b10 ^ i11) >>> 1], dVar2);
            }
            byte b11 = x11[i10];
            if (b11 != 0) {
                int i12 = b11 >> 31;
                int i13 = (b11 ^ i12) >>> 1;
                if (i12 != 0) {
                    z10 = true;
                }
                F(z10, N2[i13], dVar2);
            }
            i10--;
            if (i10 >= 0) {
                I(dVar2);
            } else {
                return;
            }
        }
    }

    public static void Y(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        A(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13, bArr5, i14);
    }

    public static void Z(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, int i12, byte[] bArr4, int i13) {
        z(bArr, i10, bArr2, (byte) 0, bArr3, i11, i12, bArr4, i13);
    }

    private static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[28];
        o(bArr, 0, iArr);
        int[] iArr2 = new int[14];
        o(bArr2, 0, iArr2);
        int[] iArr3 = new int[14];
        o(bArr3, 0, iArr3);
        o.l0(14, iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[114];
        for (int i10 = 0; i10 < 28; i10++) {
            r(iArr[i10], bArr4, i10 * 4);
        }
        return R(bArr4);
    }

    public static void a0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, m0 m0Var, byte[] bArr4, int i12) {
        byte[] bArr5 = new byte[64];
        if (64 == m0Var.g(bArr5, 0, 64)) {
            A(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr5, 0, 64, bArr4, i12);
            return;
        }
        throw new IllegalArgumentException("ph");
    }

    private static boolean b(byte[] bArr) {
        return bArr != null && bArr.length < 256;
    }

    public static void b0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, byte[] bArr5, int i13) {
        A(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, i12, 64, bArr5, i13);
    }

    private static int c(int[] iArr, int[] iArr2) {
        int[] j10 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j11 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j12 = org.bouncycastle.math.ec.rfc7748.d.j();
        org.bouncycastle.math.ec.rfc7748.d.M(iArr, j11);
        org.bouncycastle.math.ec.rfc7748.d.M(iArr2, j12);
        org.bouncycastle.math.ec.rfc7748.d.F(j11, j12, j10);
        org.bouncycastle.math.ec.rfc7748.d.a(j11, j12, j11);
        org.bouncycastle.math.ec.rfc7748.d.E(j10, 39081, j10);
        org.bouncycastle.math.ec.rfc7748.d.P(j10);
        org.bouncycastle.math.ec.rfc7748.d.a(j10, j11, j10);
        org.bouncycastle.math.ec.rfc7748.d.H(j10);
        return org.bouncycastle.math.ec.rfc7748.d.C(j10);
    }

    public static void c0(byte[] bArr, int i10, byte[] bArr2, m0 m0Var, byte[] bArr3, int i11) {
        byte[] bArr4 = new byte[64];
        if (64 == m0Var.g(bArr4, 0, 64)) {
            z(bArr, i10, bArr2, (byte) 1, bArr4, 0, 64, bArr3, i11);
            return;
        }
        throw new IllegalArgumentException("ph");
    }

    private static int d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] j10 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j11 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j12 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j13 = org.bouncycastle.math.ec.rfc7748.d.j();
        org.bouncycastle.math.ec.rfc7748.d.M(iArr, j11);
        org.bouncycastle.math.ec.rfc7748.d.M(iArr2, j12);
        org.bouncycastle.math.ec.rfc7748.d.M(iArr3, j13);
        org.bouncycastle.math.ec.rfc7748.d.F(j11, j12, j10);
        org.bouncycastle.math.ec.rfc7748.d.a(j11, j12, j11);
        org.bouncycastle.math.ec.rfc7748.d.F(j11, j13, j11);
        org.bouncycastle.math.ec.rfc7748.d.M(j13, j13);
        org.bouncycastle.math.ec.rfc7748.d.E(j10, 39081, j10);
        org.bouncycastle.math.ec.rfc7748.d.O(j10, j13, j10);
        org.bouncycastle.math.ec.rfc7748.d.a(j10, j11, j10);
        org.bouncycastle.math.ec.rfc7748.d.H(j10);
        return org.bouncycastle.math.ec.rfc7748.d.C(j10);
    }

    public static void d0(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, byte[] bArr4, int i12) {
        z(bArr, i10, bArr2, (byte) 1, bArr3, i11, 64, bArr4, i12);
    }

    private static boolean e(byte[] bArr) {
        if ((bArr[56] & n.f92537c) != 0) {
            return false;
        }
        int[] iArr = new int[14];
        m(bArr, 0, iArr, 0, 14);
        return !o.X(14, iArr, f100376m);
    }

    public static boolean e0(byte[] bArr, int i10) {
        d dVar = new d();
        if (!n(bArr, i10, false, dVar)) {
            return false;
        }
        org.bouncycastle.math.ec.rfc7748.d.H(dVar.f100392a);
        org.bouncycastle.math.ec.rfc7748.d.H(dVar.f100393b);
        org.bouncycastle.math.ec.rfc7748.d.H(dVar.f100394c);
        if (C(dVar.f100392a, dVar.f100393b, dVar.f100394c)) {
            return false;
        }
        d dVar2 = new d();
        W(dVar, dVar2);
        org.bouncycastle.math.ec.rfc7748.d.H(dVar2.f100392a);
        org.bouncycastle.math.ec.rfc7748.d.H(dVar2.f100393b);
        org.bouncycastle.math.ec.rfc7748.d.H(dVar2.f100394c);
        return C(dVar2.f100392a, dVar2.f100393b, dVar2.f100394c);
    }

    private static boolean f(byte[] bArr, int[] iArr) {
        if (bArr[56] != 0) {
            return false;
        }
        o(bArr, 0, iArr);
        return !o.X(14, iArr, f100377n);
    }

    public static boolean f0(byte[] bArr, int i10) {
        return n(bArr, i10, false, new d());
    }

    private static byte[] g(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    public static boolean g0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13) {
        return B(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13);
    }

    public static m0 h() {
        return i();
    }

    public static boolean h0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, m0 m0Var) {
        byte[] bArr4 = new byte[64];
        if (64 == m0Var.g(bArr4, 0, 64)) {
            return B(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, 0, 64);
        }
        throw new IllegalArgumentException("ph");
    }

    private static m0 i() {
        return new j0(256);
    }

    public static boolean i0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12) {
        return B(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, i12, 64);
    }

    private static int j(byte[] bArr, int i10) {
        return ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
    }

    private static int k(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        return ((bArr[i11 + 1] & 255) << 16) | (bArr[i10] & 255) | ((bArr[i11] & 255) << 8);
    }

    private static int l(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        return (bArr[i12 + 1] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i11] & 255) << 8) | ((bArr[i12] & 255) << 16);
    }

    private static void m(byte[] bArr, int i10, int[] iArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            iArr[i11 + i13] = l(bArr, (i13 * 4) + i10);
        }
    }

    private static boolean n(byte[] bArr, int i10, boolean z10, d dVar) {
        byte[] g10 = g(bArr, i10, 57);
        boolean z11 = false;
        if (!e(g10)) {
            return false;
        }
        byte b10 = g10[56];
        int i11 = (b10 & 128) >>> 7;
        g10[56] = (byte) (b10 & n.f92537c);
        org.bouncycastle.math.ec.rfc7748.d.m(g10, 0, dVar.f100393b);
        int[] j10 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j11 = org.bouncycastle.math.ec.rfc7748.d.j();
        org.bouncycastle.math.ec.rfc7748.d.M(dVar.f100393b, j10);
        org.bouncycastle.math.ec.rfc7748.d.E(j10, 39081, j11);
        org.bouncycastle.math.ec.rfc7748.d.G(j10, j10);
        org.bouncycastle.math.ec.rfc7748.d.b(j10);
        org.bouncycastle.math.ec.rfc7748.d.b(j11);
        if (!org.bouncycastle.math.ec.rfc7748.d.N(j10, j11, dVar.f100392a)) {
            return false;
        }
        org.bouncycastle.math.ec.rfc7748.d.H(dVar.f100392a);
        if (i11 == 1 && org.bouncycastle.math.ec.rfc7748.d.D(dVar.f100392a)) {
            return false;
        }
        int[] iArr = dVar.f100392a;
        if (i11 != (iArr[0] & 1)) {
            z11 = true;
        }
        if (z10 ^ z11) {
            org.bouncycastle.math.ec.rfc7748.d.G(iArr, iArr);
        }
        J(dVar);
        return true;
    }

    private static void o(byte[] bArr, int i10, int[] iArr) {
        m(bArr, i10, iArr, 0, 14);
    }

    private static void p(m0 m0Var, byte b10, byte[] bArr) {
        byte[] bArr2 = f100375l;
        int length = bArr2.length;
        int i10 = length + 2;
        int length2 = bArr.length + i10;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, length);
        bArr3[length] = b10;
        bArr3[length + 1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr3, i10, bArr.length);
        m0Var.update(bArr3, 0, length2);
    }

    private static void q(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        int i12 = i11 + 1;
        bArr[i12] = (byte) (i10 >>> 8);
        bArr[i12 + 1] = (byte) (i10 >>> 16);
    }

    private static void r(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        int i12 = i11 + 1;
        bArr[i12] = (byte) (i10 >>> 8);
        int i13 = i12 + 1;
        bArr[i13] = (byte) (i10 >>> 16);
        bArr[i13 + 1] = (byte) (i10 >>> 24);
    }

    private static void s(long j10, byte[] bArr, int i10) {
        r((int) j10, bArr, i10);
        q((int) (j10 >>> 32), bArr, i10 + 4);
    }

    private static int t(d dVar, byte[] bArr, int i10) {
        int[] j10 = org.bouncycastle.math.ec.rfc7748.d.j();
        int[] j11 = org.bouncycastle.math.ec.rfc7748.d.j();
        org.bouncycastle.math.ec.rfc7748.d.y(dVar.f100394c, j11);
        org.bouncycastle.math.ec.rfc7748.d.F(dVar.f100392a, j11, j10);
        org.bouncycastle.math.ec.rfc7748.d.F(dVar.f100393b, j11, j11);
        org.bouncycastle.math.ec.rfc7748.d.H(j10);
        org.bouncycastle.math.ec.rfc7748.d.H(j11);
        int c10 = c(j10, j11);
        org.bouncycastle.math.ec.rfc7748.d.s(j11, bArr, i10);
        bArr[(i10 + 57) - 1] = (byte) ((j10[0] & 1) << 7);
        return c10;
    }

    public static void u(SecureRandom secureRandom, byte[] bArr) {
        secureRandom.nextBytes(bArr);
    }

    public static void v(byte[] bArr, int i10, byte[] bArr2, int i11) {
        m0 i12 = i();
        byte[] bArr3 = new byte[114];
        i12.update(bArr, i10, 57);
        i12.g(bArr3, 0, 114);
        byte[] bArr4 = new byte[57];
        Q(bArr3, 0, bArr4);
        U(bArr4, bArr2, i11);
    }

    private static int w(int[] iArr, int i10) {
        return (iArr[i10 >>> 3] >>> ((i10 & 7) << 2)) & 15;
    }

    private static byte[] x(int[] iArr, int i10) {
        int i11;
        int[] iArr2 = new int[28];
        int i12 = 0;
        int i13 = 14;
        int i14 = 28;
        int i15 = 0;
        while (true) {
            i13--;
            if (i13 < 0) {
                break;
            }
            int i16 = iArr[i13];
            int i17 = i14 - 1;
            iArr2[i17] = (i15 << 16) | (i16 >>> 16);
            i14 = i17 - 1;
            iArr2[i14] = i16;
            i15 = i16;
        }
        byte[] bArr = new byte[447];
        int i18 = 32 - i10;
        int i19 = 0;
        int i20 = 0;
        while (i12 < 28) {
            int i21 = iArr2[i12];
            while (i11 < 16) {
                int i22 = i21 >>> i11;
                if ((i22 & 1) == i20) {
                    i11++;
                } else {
                    int i23 = (i22 | 1) << i18;
                    bArr[(i12 << 4) + i11] = (byte) (i23 >> i18);
                    i11 += i10;
                    i20 = i23 >>> 31;
                }
            }
            i12++;
            i19 = i11 - 16;
        }
        return bArr;
    }

    private static void y(m0 m0Var, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, byte[] bArr4, byte b10, byte[] bArr5, int i11, int i12, byte[] bArr6, int i13) {
        p(m0Var, b10, bArr4);
        m0Var.update(bArr, 57, 57);
        m0Var.update(bArr5, i11, i12);
        m0Var.g(bArr, 0, bArr.length);
        byte[] R = R(bArr);
        byte[] bArr7 = new byte[57];
        U(R, bArr7, 0);
        p(m0Var, b10, bArr4);
        m0Var.update(bArr7, 0, 57);
        m0Var.update(bArr3, i10, 57);
        m0Var.update(bArr5, i11, i12);
        m0Var.g(bArr, 0, bArr.length);
        byte[] a10 = a(R, R(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i13, 57);
        System.arraycopy(a10, 0, bArr6, i13 + 57, 57);
    }

    private static void z(byte[] bArr, int i10, byte[] bArr2, byte b10, byte[] bArr3, int i11, int i12, byte[] bArr4, int i13) {
        if (b(bArr2)) {
            m0 i14 = i();
            byte[] bArr5 = new byte[114];
            byte[] bArr6 = bArr;
            int i15 = i10;
            i14.update(bArr, i10, 57);
            i14.g(bArr5, 0, 114);
            byte[] bArr7 = new byte[57];
            Q(bArr5, 0, bArr7);
            byte[] bArr8 = new byte[57];
            U(bArr7, bArr8, 0);
            y(i14, bArr5, bArr7, bArr8, 0, bArr2, b10, bArr3, i11, i12, bArr4, i13);
            return;
        }
        throw new IllegalArgumentException("ctx");
    }
}
