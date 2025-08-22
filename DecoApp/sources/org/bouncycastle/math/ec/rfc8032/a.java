package org.bouncycastle.math.ec.rfc8032;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.security.SecureRandom;
import kotlin.jvm.internal.n;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.s;
import org.bouncycastle.math.ec.rfc7748.a;
import pe.h;
import vo.i;
import vo.o;

public abstract class a {
    private static final int A = 4;
    private static final int B = 8;
    private static final int C = 8;
    private static final int D = 7;
    private static final Object E = new Object();
    private static f[] F = null;
    private static int[] G = null;

    /* renamed from: a  reason: collision with root package name */
    private static final long f100321a = 255;

    /* renamed from: b  reason: collision with root package name */
    private static final long f100322b = 268435455;

    /* renamed from: c  reason: collision with root package name */
    private static final long f100323c = 4294967295L;

    /* renamed from: d  reason: collision with root package name */
    private static final int f100324d = 8;

    /* renamed from: e  reason: collision with root package name */
    private static final int f100325e = 32;

    /* renamed from: f  reason: collision with root package name */
    private static final int f100326f = 8;

    /* renamed from: g  reason: collision with root package name */
    private static final int f100327g = 32;

    /* renamed from: h  reason: collision with root package name */
    public static final int f100328h = 64;

    /* renamed from: i  reason: collision with root package name */
    public static final int f100329i = 32;

    /* renamed from: j  reason: collision with root package name */
    public static final int f100330j = 32;

    /* renamed from: k  reason: collision with root package name */
    public static final int f100331k = 64;

    /* renamed from: l  reason: collision with root package name */
    private static final byte[] f100332l = {jcifs.internal.smb1.trans.a.f91201k2, 105, 103, 69, 100, jcifs.internal.smb1.c.f91090i1, 53, 53, 49, 57, 32, 110, 111, 32, 69, 100, jcifs.internal.smb1.c.f91090i1, 53, 53, 49, 57, 32, 99, 111, 108, 108, 105, jcifs.internal.smb1.c.f91094m1, 105, 111, 110, jcifs.internal.smb1.c.f91094m1};

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f100333m = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};

    /* renamed from: n  reason: collision with root package name */
    private static final int[] f100334n = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, 268435456};

    /* renamed from: o  reason: collision with root package name */
    private static final int f100335o = -50998291;

    /* renamed from: p  reason: collision with root package name */
    private static final int f100336p = 19280294;

    /* renamed from: q  reason: collision with root package name */
    private static final int f100337q = 127719000;

    /* renamed from: r  reason: collision with root package name */
    private static final int f100338r = -6428113;

    /* renamed from: s  reason: collision with root package name */
    private static final int f100339s = 5343;

    /* renamed from: t  reason: collision with root package name */
    private static final int[] f100340t = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};

    /* renamed from: u  reason: collision with root package name */
    private static final int[] f100341u = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};

    /* renamed from: v  reason: collision with root package name */
    private static final int[] f100342v = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};

    /* renamed from: w  reason: collision with root package name */
    private static final int[] f100343w = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};

    /* renamed from: x  reason: collision with root package name */
    private static final int[] f100344x = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};

    /* renamed from: y  reason: collision with root package name */
    private static final int f100345y = 7;

    /* renamed from: z  reason: collision with root package name */
    private static final int f100346z = 8;

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final int f100347a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f100348b = 1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f100349c = 2;
    }

    private static class c extends org.bouncycastle.math.ec.rfc7748.b {
        private c() {
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        int[] f100350a;

        /* renamed from: b  reason: collision with root package name */
        int[] f100351b;

        /* renamed from: c  reason: collision with root package name */
        int[] f100352c;

        /* renamed from: d  reason: collision with root package name */
        int[] f100353d;

        /* renamed from: e  reason: collision with root package name */
        int[] f100354e;

        private d() {
            this.f100350a = org.bouncycastle.math.ec.rfc7748.b.k();
            this.f100351b = org.bouncycastle.math.ec.rfc7748.b.k();
            this.f100352c = org.bouncycastle.math.ec.rfc7748.b.k();
            this.f100353d = org.bouncycastle.math.ec.rfc7748.b.k();
            this.f100354e = org.bouncycastle.math.ec.rfc7748.b.k();
        }
    }

    private static class e {

        /* renamed from: a  reason: collision with root package name */
        int[] f100355a;

        /* renamed from: b  reason: collision with root package name */
        int[] f100356b;

        private e() {
            this.f100355a = org.bouncycastle.math.ec.rfc7748.b.k();
            this.f100356b = org.bouncycastle.math.ec.rfc7748.b.k();
        }
    }

    private static class f {

        /* renamed from: a  reason: collision with root package name */
        int[] f100357a;

        /* renamed from: b  reason: collision with root package name */
        int[] f100358b;

        /* renamed from: c  reason: collision with root package name */
        int[] f100359c;

        /* renamed from: d  reason: collision with root package name */
        int[] f100360d;

        private f() {
            this.f100357a = org.bouncycastle.math.ec.rfc7748.b.k();
            this.f100358b = org.bouncycastle.math.ec.rfc7748.b.k();
            this.f100359c = org.bouncycastle.math.ec.rfc7748.b.k();
            this.f100360d = org.bouncycastle.math.ec.rfc7748.b.k();
        }
    }

    private static class g {

        /* renamed from: a  reason: collision with root package name */
        int[] f100361a;

        /* renamed from: b  reason: collision with root package name */
        int[] f100362b;

        /* renamed from: c  reason: collision with root package name */
        int[] f100363c;

        private g() {
            this.f100361a = org.bouncycastle.math.ec.rfc7748.b.k();
            this.f100362b = org.bouncycastle.math.ec.rfc7748.b.k();
            this.f100363c = org.bouncycastle.math.ec.rfc7748.b.k();
        }
    }

    private static boolean A(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13) {
        byte[] bArr5 = bArr;
        int i14 = i10;
        byte[] bArr6 = bArr2;
        int i15 = i11;
        if (b(bArr3, b10)) {
            byte[] g10 = g(bArr, i10, 32);
            byte[] g11 = g(bArr, i14 + 32, 32);
            if (!e(g10)) {
                return false;
            }
            int[] iArr = new int[8];
            if (!f(g11, iArr)) {
                return false;
            }
            e eVar = new e();
            if (!m(bArr6, i15, true, eVar)) {
                return false;
            }
            s h10 = h();
            byte[] bArr7 = new byte[h10.e()];
            o(h10, b10, bArr3);
            h10.update(g10, 0, 32);
            h10.update(bArr6, i15, 32);
            h10.update(bArr4, i12, i13);
            h10.doFinal(bArr7, 0);
            int[] iArr2 = new int[8];
            n(Z(bArr7), 0, iArr2);
            d dVar = new d();
            f0(iArr, iArr2, eVar, dVar);
            byte[] bArr8 = new byte[32];
            return s(dVar, bArr8, 0) != 0 && org.bouncycastle.util.a.g(bArr8, g10);
        }
        throw new IllegalArgumentException("ctx");
    }

    private static boolean B(int[] iArr, int[] iArr2) {
        return org.bouncycastle.math.ec.rfc7748.b.C(iArr) && org.bouncycastle.math.ec.rfc7748.b.A(iArr2);
    }

    private static boolean C(int[] iArr, int[] iArr2, int[] iArr3) {
        return org.bouncycastle.math.ec.rfc7748.b.C(iArr) && org.bouncycastle.math.ec.rfc7748.b.f(iArr2, iArr3);
    }

    private static void D(f fVar, d dVar) {
        int[] k10 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k11 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k12 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k13 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] iArr = dVar.f100353d;
        int[] k14 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k15 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] iArr2 = dVar.f100354e;
        org.bouncycastle.math.ec.rfc7748.b.d(dVar.f100351b, dVar.f100350a, k11, k10);
        org.bouncycastle.math.ec.rfc7748.b.d(fVar.f100358b, fVar.f100357a, k13, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k10, k12, k10);
        org.bouncycastle.math.ec.rfc7748.b.E(k11, k13, k11);
        org.bouncycastle.math.ec.rfc7748.b.E(dVar.f100353d, dVar.f100354e, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k12, fVar.f100360d, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k12, f100343w, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(dVar.f100352c, fVar.f100359c, k13);
        org.bouncycastle.math.ec.rfc7748.b.a(k13, k13, k13);
        org.bouncycastle.math.ec.rfc7748.b.d(k11, k10, iArr2, iArr);
        org.bouncycastle.math.ec.rfc7748.b.d(k13, k12, k15, k14);
        org.bouncycastle.math.ec.rfc7748.b.g(k15);
        org.bouncycastle.math.ec.rfc7748.b.E(iArr, k14, dVar.f100350a);
        org.bouncycastle.math.ec.rfc7748.b.E(k15, iArr2, dVar.f100351b);
        org.bouncycastle.math.ec.rfc7748.b.E(k14, k15, dVar.f100352c);
    }

    private static void E(f fVar, f fVar2) {
        int[] k10 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k11 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k12 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k13 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k14 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k15 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k16 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k17 = org.bouncycastle.math.ec.rfc7748.b.k();
        org.bouncycastle.math.ec.rfc7748.b.d(fVar.f100358b, fVar.f100357a, k11, k10);
        org.bouncycastle.math.ec.rfc7748.b.d(fVar2.f100358b, fVar2.f100357a, k13, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k10, k12, k10);
        org.bouncycastle.math.ec.rfc7748.b.E(k11, k13, k11);
        org.bouncycastle.math.ec.rfc7748.b.E(fVar.f100360d, fVar2.f100360d, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k12, f100343w, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(fVar.f100359c, fVar2.f100359c, k13);
        org.bouncycastle.math.ec.rfc7748.b.a(k13, k13, k13);
        org.bouncycastle.math.ec.rfc7748.b.d(k11, k10, k17, k14);
        org.bouncycastle.math.ec.rfc7748.b.d(k13, k12, k16, k15);
        org.bouncycastle.math.ec.rfc7748.b.g(k16);
        org.bouncycastle.math.ec.rfc7748.b.E(k14, k15, fVar2.f100357a);
        org.bouncycastle.math.ec.rfc7748.b.E(k16, k17, fVar2.f100358b);
        org.bouncycastle.math.ec.rfc7748.b.E(k15, k16, fVar2.f100359c);
        org.bouncycastle.math.ec.rfc7748.b.E(k14, k17, fVar2.f100360d);
    }

    private static void F(g gVar, d dVar) {
        int[] k10 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k11 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k12 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] iArr = dVar.f100353d;
        int[] k13 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k14 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] iArr2 = dVar.f100354e;
        org.bouncycastle.math.ec.rfc7748.b.d(dVar.f100351b, dVar.f100350a, k11, k10);
        org.bouncycastle.math.ec.rfc7748.b.E(k10, gVar.f100362b, k10);
        org.bouncycastle.math.ec.rfc7748.b.E(k11, gVar.f100361a, k11);
        org.bouncycastle.math.ec.rfc7748.b.E(dVar.f100353d, dVar.f100354e, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k12, gVar.f100363c, k12);
        org.bouncycastle.math.ec.rfc7748.b.d(k11, k10, iArr2, iArr);
        org.bouncycastle.math.ec.rfc7748.b.d(dVar.f100352c, k12, k14, k13);
        org.bouncycastle.math.ec.rfc7748.b.g(k14);
        org.bouncycastle.math.ec.rfc7748.b.E(iArr, k13, dVar.f100350a);
        org.bouncycastle.math.ec.rfc7748.b.E(k14, iArr2, dVar.f100351b);
        org.bouncycastle.math.ec.rfc7748.b.E(k13, k14, dVar.f100352c);
    }

    private static void G(boolean z10, f fVar, d dVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] k10 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k11 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k12 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k13 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] iArr5 = dVar.f100353d;
        int[] k14 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k15 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] iArr6 = dVar.f100354e;
        if (z10) {
            iArr = k12;
            iArr4 = k13;
            iArr3 = k14;
            iArr2 = k15;
        } else {
            iArr4 = k12;
            iArr = k13;
            iArr2 = k14;
            iArr3 = k15;
        }
        org.bouncycastle.math.ec.rfc7748.b.d(dVar.f100351b, dVar.f100350a, k11, k10);
        org.bouncycastle.math.ec.rfc7748.b.d(fVar.f100358b, fVar.f100357a, iArr, iArr4);
        org.bouncycastle.math.ec.rfc7748.b.E(k10, k12, k10);
        org.bouncycastle.math.ec.rfc7748.b.E(k11, k13, k11);
        org.bouncycastle.math.ec.rfc7748.b.E(dVar.f100353d, dVar.f100354e, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k12, fVar.f100360d, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k12, f100343w, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(dVar.f100352c, fVar.f100359c, k13);
        org.bouncycastle.math.ec.rfc7748.b.a(k13, k13, k13);
        org.bouncycastle.math.ec.rfc7748.b.d(k11, k10, iArr6, iArr5);
        org.bouncycastle.math.ec.rfc7748.b.d(k13, k12, iArr3, iArr2);
        org.bouncycastle.math.ec.rfc7748.b.g(iArr3);
        org.bouncycastle.math.ec.rfc7748.b.E(iArr5, k14, dVar.f100350a);
        org.bouncycastle.math.ec.rfc7748.b.E(k15, iArr6, dVar.f100351b);
        org.bouncycastle.math.ec.rfc7748.b.E(k14, k15, dVar.f100352c);
    }

    private static void H(boolean z10, f fVar, f fVar2, f fVar3) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        f fVar4 = fVar;
        f fVar5 = fVar2;
        f fVar6 = fVar3;
        int[] k10 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k11 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k12 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k13 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k14 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k15 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k16 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k17 = org.bouncycastle.math.ec.rfc7748.b.k();
        if (z10) {
            iArr4 = k12;
            iArr3 = k13;
            iArr2 = k15;
            iArr = k16;
        } else {
            iArr3 = k12;
            iArr4 = k13;
            iArr = k15;
            iArr2 = k16;
        }
        org.bouncycastle.math.ec.rfc7748.b.d(fVar4.f100358b, fVar4.f100357a, k11, k10);
        org.bouncycastle.math.ec.rfc7748.b.d(fVar5.f100358b, fVar5.f100357a, iArr4, iArr3);
        org.bouncycastle.math.ec.rfc7748.b.E(k10, k12, k10);
        org.bouncycastle.math.ec.rfc7748.b.E(k11, k13, k11);
        org.bouncycastle.math.ec.rfc7748.b.E(fVar4.f100360d, fVar5.f100360d, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k12, f100343w, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(fVar4.f100359c, fVar5.f100359c, k13);
        org.bouncycastle.math.ec.rfc7748.b.a(k13, k13, k13);
        org.bouncycastle.math.ec.rfc7748.b.d(k11, k10, k17, k14);
        org.bouncycastle.math.ec.rfc7748.b.d(k13, k12, iArr2, iArr);
        org.bouncycastle.math.ec.rfc7748.b.g(iArr2);
        org.bouncycastle.math.ec.rfc7748.b.E(k14, k15, fVar6.f100357a);
        int[] iArr5 = k16;
        org.bouncycastle.math.ec.rfc7748.b.E(iArr5, k17, fVar6.f100358b);
        org.bouncycastle.math.ec.rfc7748.b.E(k15, iArr5, fVar6.f100359c);
        org.bouncycastle.math.ec.rfc7748.b.E(k14, k17, fVar6.f100360d);
    }

    private static f I(d dVar) {
        f fVar = new f();
        org.bouncycastle.math.ec.rfc7748.b.j(dVar.f100350a, 0, fVar.f100357a, 0);
        org.bouncycastle.math.ec.rfc7748.b.j(dVar.f100351b, 0, fVar.f100358b, 0);
        org.bouncycastle.math.ec.rfc7748.b.j(dVar.f100352c, 0, fVar.f100359c, 0);
        org.bouncycastle.math.ec.rfc7748.b.E(dVar.f100353d, dVar.f100354e, fVar.f100360d);
        return fVar;
    }

    private static f J(e eVar) {
        f fVar = new f();
        org.bouncycastle.math.ec.rfc7748.b.j(eVar.f100355a, 0, fVar.f100357a, 0);
        org.bouncycastle.math.ec.rfc7748.b.j(eVar.f100356b, 0, fVar.f100358b, 0);
        P(fVar);
        return fVar;
    }

    private static f K(f fVar) {
        f fVar2 = new f();
        M(fVar, fVar2);
        return fVar2;
    }

    private static void L(e eVar, d dVar) {
        org.bouncycastle.math.ec.rfc7748.b.j(eVar.f100355a, 0, dVar.f100350a, 0);
        org.bouncycastle.math.ec.rfc7748.b.j(eVar.f100356b, 0, dVar.f100351b, 0);
        O(dVar);
    }

    private static void M(f fVar, f fVar2) {
        org.bouncycastle.math.ec.rfc7748.b.j(fVar.f100357a, 0, fVar2.f100357a, 0);
        org.bouncycastle.math.ec.rfc7748.b.j(fVar.f100358b, 0, fVar2.f100358b, 0);
        org.bouncycastle.math.ec.rfc7748.b.j(fVar.f100359c, 0, fVar2.f100359c, 0);
        org.bouncycastle.math.ec.rfc7748.b.j(fVar.f100360d, 0, fVar2.f100360d, 0);
    }

    private static void N(d dVar) {
        int[] k10 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k11 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k12 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] iArr = dVar.f100353d;
        int[] k13 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k14 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] iArr2 = dVar.f100354e;
        org.bouncycastle.math.ec.rfc7748.b.L(dVar.f100350a, k10);
        org.bouncycastle.math.ec.rfc7748.b.L(dVar.f100351b, k11);
        org.bouncycastle.math.ec.rfc7748.b.L(dVar.f100352c, k12);
        org.bouncycastle.math.ec.rfc7748.b.a(k12, k12, k12);
        org.bouncycastle.math.ec.rfc7748.b.d(k10, k11, iArr2, k14);
        org.bouncycastle.math.ec.rfc7748.b.a(dVar.f100350a, dVar.f100351b, iArr);
        org.bouncycastle.math.ec.rfc7748.b.L(iArr, iArr);
        org.bouncycastle.math.ec.rfc7748.b.N(iArr2, iArr, iArr);
        org.bouncycastle.math.ec.rfc7748.b.a(k12, k14, k13);
        org.bouncycastle.math.ec.rfc7748.b.g(k13);
        org.bouncycastle.math.ec.rfc7748.b.E(iArr, k13, dVar.f100350a);
        org.bouncycastle.math.ec.rfc7748.b.E(k14, iArr2, dVar.f100351b);
        org.bouncycastle.math.ec.rfc7748.b.E(k13, k14, dVar.f100352c);
    }

    private static void O(d dVar) {
        org.bouncycastle.math.ec.rfc7748.b.H(dVar.f100352c);
        org.bouncycastle.math.ec.rfc7748.b.j(dVar.f100350a, 0, dVar.f100353d, 0);
        org.bouncycastle.math.ec.rfc7748.b.j(dVar.f100351b, 0, dVar.f100354e, 0);
    }

    private static void P(f fVar) {
        org.bouncycastle.math.ec.rfc7748.b.H(fVar.f100359c);
        org.bouncycastle.math.ec.rfc7748.b.E(fVar.f100357a, fVar.f100358b, fVar.f100360d);
    }

    private static void Q(int i10, int i11, g gVar) {
        int i12 = i10 * 8 * 3 * 10;
        for (int i13 = 0; i13 < 8; i13++) {
            int i14 = ((i13 ^ i11) - 1) >> 31;
            org.bouncycastle.math.ec.rfc7748.b.h(i14, G, i12, gVar.f100361a, 0);
            int i15 = i12 + 10;
            org.bouncycastle.math.ec.rfc7748.b.h(i14, G, i15, gVar.f100362b, 0);
            int i16 = i15 + 10;
            org.bouncycastle.math.ec.rfc7748.b.h(i14, G, i16, gVar.f100363c, 0);
            i12 = i16 + 10;
        }
    }

    private static void R(int[] iArr, int i10, f fVar) {
        int i11 = i10 * 40;
        org.bouncycastle.math.ec.rfc7748.b.j(iArr, i11, fVar.f100357a, 0);
        int i12 = i11 + 10;
        org.bouncycastle.math.ec.rfc7748.b.j(iArr, i12, fVar.f100358b, 0);
        int i13 = i12 + 10;
        org.bouncycastle.math.ec.rfc7748.b.j(iArr, i13, fVar.f100359c, 0);
        org.bouncycastle.math.ec.rfc7748.b.j(iArr, i13 + 10, fVar.f100360d, 0);
    }

    private static void S(int[] iArr, int i10, int[] iArr2, f fVar) {
        int v10 = v(iArr, i10);
        int i11 = (v10 >>> 3) ^ 1;
        int i12 = (v10 ^ (-i11)) & 7;
        int i13 = 0;
        for (int i14 = 0; i14 < 8; i14++) {
            int i15 = ((i14 ^ i12) - 1) >> 31;
            org.bouncycastle.math.ec.rfc7748.b.h(i15, iArr2, i13, fVar.f100357a, 0);
            int i16 = i13 + 10;
            org.bouncycastle.math.ec.rfc7748.b.h(i15, iArr2, i16, fVar.f100358b, 0);
            int i17 = i16 + 10;
            org.bouncycastle.math.ec.rfc7748.b.h(i15, iArr2, i17, fVar.f100359c, 0);
            int i18 = i17 + 10;
            org.bouncycastle.math.ec.rfc7748.b.h(i15, iArr2, i18, fVar.f100360d, 0);
            i13 = i18 + 10;
        }
        org.bouncycastle.math.ec.rfc7748.b.i(i11, fVar.f100357a);
        org.bouncycastle.math.ec.rfc7748.b.i(i11, fVar.f100360d);
    }

    private static int[] T(e eVar, int i10) {
        f J = J(eVar);
        f K = K(J);
        E(J, K);
        int[] l10 = org.bouncycastle.math.ec.rfc7748.b.l(i10 * 4);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            org.bouncycastle.math.ec.rfc7748.b.j(J.f100357a, 0, l10, i11);
            int i13 = i11 + 10;
            org.bouncycastle.math.ec.rfc7748.b.j(J.f100358b, 0, l10, i13);
            int i14 = i13 + 10;
            org.bouncycastle.math.ec.rfc7748.b.j(J.f100359c, 0, l10, i14);
            int i15 = i14 + 10;
            org.bouncycastle.math.ec.rfc7748.b.j(J.f100360d, 0, l10, i15);
            i11 = i15 + 10;
            i12++;
            if (i12 == i10) {
                return l10;
            }
            E(K, J);
        }
    }

    private static f[] U(f fVar, int i10) {
        f fVar2 = new f();
        H(false, fVar, fVar, fVar2);
        f[] fVarArr = new f[i10];
        fVarArr[0] = K(fVar);
        for (int i11 = 1; i11 < i10; i11++) {
            f fVar3 = fVarArr[i11 - 1];
            f fVar4 = new f();
            fVarArr[i11] = fVar4;
            H(false, fVar3, fVar2, fVar4);
        }
        return fVarArr;
    }

    private static void V(d dVar) {
        org.bouncycastle.math.ec.rfc7748.b.P(dVar.f100350a);
        org.bouncycastle.math.ec.rfc7748.b.H(dVar.f100351b);
        org.bouncycastle.math.ec.rfc7748.b.H(dVar.f100352c);
        org.bouncycastle.math.ec.rfc7748.b.P(dVar.f100353d);
        org.bouncycastle.math.ec.rfc7748.b.H(dVar.f100354e);
    }

    private static void W(f fVar) {
        org.bouncycastle.math.ec.rfc7748.b.P(fVar.f100357a);
        org.bouncycastle.math.ec.rfc7748.b.H(fVar.f100358b);
        org.bouncycastle.math.ec.rfc7748.b.H(fVar.f100359c);
        org.bouncycastle.math.ec.rfc7748.b.P(fVar.f100360d);
    }

    public static void X() {
        int i10;
        synchronized (E) {
            if (G == null) {
                f fVar = new f();
                int[] iArr = f100340t;
                org.bouncycastle.math.ec.rfc7748.b.j(iArr, 0, fVar.f100357a, 0);
                int[] iArr2 = f100341u;
                org.bouncycastle.math.ec.rfc7748.b.j(iArr2, 0, fVar.f100358b, 0);
                P(fVar);
                F = U(fVar, 32);
                d dVar = new d();
                org.bouncycastle.math.ec.rfc7748.b.j(iArr, 0, dVar.f100350a, 0);
                org.bouncycastle.math.ec.rfc7748.b.j(iArr2, 0, dVar.f100351b, 0);
                O(dVar);
                G = org.bouncycastle.math.ec.rfc7748.b.l(192);
                int i11 = 0;
                for (int i12 = 0; i12 < 8; i12++) {
                    f[] fVarArr = new f[4];
                    f fVar2 = new f();
                    W(fVar2);
                    int i13 = 0;
                    while (true) {
                        i10 = 1;
                        if (i13 >= 4) {
                            break;
                        }
                        H(true, fVar2, I(dVar), fVar2);
                        N(dVar);
                        fVarArr[i13] = I(dVar);
                        if (i12 + i13 != 10) {
                            while (i10 < 8) {
                                N(dVar);
                                i10++;
                            }
                        }
                        i13++;
                    }
                    f[] fVarArr2 = new f[8];
                    fVarArr2[0] = fVar2;
                    int i14 = 0;
                    int i15 = 1;
                    while (i14 < 3) {
                        int i16 = i10 << i14;
                        int i17 = 0;
                        while (i17 < i16) {
                            f fVar3 = fVarArr2[i15 - i16];
                            f fVar4 = fVarArr[i14];
                            f fVar5 = new f();
                            fVarArr2[i15] = fVar5;
                            H(false, fVar3, fVar4, fVar5);
                            i17++;
                            i15++;
                        }
                        i14++;
                        i10 = 1;
                    }
                    int[] l10 = org.bouncycastle.math.ec.rfc7748.b.l(8);
                    int[] k10 = org.bouncycastle.math.ec.rfc7748.b.k();
                    org.bouncycastle.math.ec.rfc7748.b.j(fVarArr2[0].f100359c, 0, k10, 0);
                    org.bouncycastle.math.ec.rfc7748.b.j(k10, 0, l10, 0);
                    int i18 = 0;
                    while (true) {
                        i18++;
                        if (i18 >= 8) {
                            break;
                        }
                        org.bouncycastle.math.ec.rfc7748.b.E(k10, fVarArr2[i18].f100359c, k10);
                        org.bouncycastle.math.ec.rfc7748.b.j(k10, 0, l10, i18 * 10);
                    }
                    org.bouncycastle.math.ec.rfc7748.b.a(k10, k10, k10);
                    org.bouncycastle.math.ec.rfc7748.b.y(k10, k10);
                    int i19 = i18 - 1;
                    int[] k11 = org.bouncycastle.math.ec.rfc7748.b.k();
                    while (i19 > 0) {
                        int i20 = i19 - 1;
                        org.bouncycastle.math.ec.rfc7748.b.j(l10, i20 * 10, k11, 0);
                        org.bouncycastle.math.ec.rfc7748.b.E(k11, k10, k11);
                        org.bouncycastle.math.ec.rfc7748.b.j(k11, 0, l10, i19 * 10);
                        org.bouncycastle.math.ec.rfc7748.b.E(k10, fVarArr2[i19].f100359c, k10);
                        i19 = i20;
                    }
                    org.bouncycastle.math.ec.rfc7748.b.j(k10, 0, l10, 0);
                    for (int i21 = 0; i21 < 8; i21++) {
                        f fVar6 = fVarArr2[i21];
                        int[] k12 = org.bouncycastle.math.ec.rfc7748.b.k();
                        int[] k13 = org.bouncycastle.math.ec.rfc7748.b.k();
                        org.bouncycastle.math.ec.rfc7748.b.j(l10, i21 * 10, k13, 0);
                        org.bouncycastle.math.ec.rfc7748.b.E(fVar6.f100357a, k13, k12);
                        org.bouncycastle.math.ec.rfc7748.b.E(fVar6.f100358b, k13, k13);
                        g gVar = new g();
                        org.bouncycastle.math.ec.rfc7748.b.d(k13, k12, gVar.f100361a, gVar.f100362b);
                        org.bouncycastle.math.ec.rfc7748.b.E(k12, k13, gVar.f100363c);
                        int[] iArr3 = gVar.f100363c;
                        org.bouncycastle.math.ec.rfc7748.b.E(iArr3, f100344x, iArr3);
                        org.bouncycastle.math.ec.rfc7748.b.G(gVar.f100361a);
                        org.bouncycastle.math.ec.rfc7748.b.G(gVar.f100362b);
                        org.bouncycastle.math.ec.rfc7748.b.j(gVar.f100361a, 0, G, i11);
                        int i22 = i11 + 10;
                        org.bouncycastle.math.ec.rfc7748.b.j(gVar.f100362b, 0, G, i22);
                        int i23 = i22 + 10;
                        org.bouncycastle.math.ec.rfc7748.b.j(gVar.f100363c, 0, G, i23);
                        i11 = i23 + 10;
                    }
                }
            }
        }
    }

    private static void Y(byte[] bArr, int i10, byte[] bArr2) {
        System.arraycopy(bArr, i10, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b10 = (byte) (bArr2[31] & n.f92537c);
        bArr2[31] = b10;
        bArr2[31] = (byte) (b10 | h.J);
    }

    private static byte[] Z(byte[] bArr) {
        byte[] bArr2 = bArr;
        long j10 = ((long) (j(bArr2, 4) << 4)) & 4294967295L;
        long k10 = ((long) k(bArr2, 7)) & 4294967295L;
        long j11 = ((long) (j(bArr2, 11) << 4)) & 4294967295L;
        long k11 = ((long) k(bArr2, 14)) & 4294967295L;
        long j12 = ((long) (j(bArr2, 18) << 4)) & 4294967295L;
        long k12 = ((long) k(bArr2, 21)) & 4294967295L;
        long j13 = ((long) (j(bArr2, 25) << 4)) & 4294967295L;
        long k13 = ((long) k(bArr2, 28)) & 4294967295L;
        long k14 = ((long) k(bArr2, 49)) & 4294967295L;
        long j14 = ((long) (j(bArr2, 53) << 4)) & 4294967295L;
        long k15 = ((long) k(bArr2, 56)) & 4294967295L;
        long j15 = ((long) (j(bArr2, 60) << 4)) & 4294967295L;
        long j16 = ((long) bArr2[63]) & f100321a;
        long j17 = (((long) (j(bArr2, 46) << 4)) & 4294967295L) - (j16 * 5343);
        long j18 = j15 + (k15 >> 28);
        long j19 = k15 & f100322b;
        long j20 = k13 - (j18 * -50998291);
        long j21 = ((((long) (j(bArr2, 32) << 4)) & 4294967295L) - (j16 * -50998291)) - (j18 * 19280294);
        long k16 = ((((long) k(bArr2, 35)) & 4294967295L) - (j16 * 19280294)) - (j18 * 127719000);
        long k17 = ((((long) k(bArr2, 42)) & 4294967295L) - (j16 * -6428113)) - (j18 * 5343);
        long j22 = j13 - (j19 * -50998291);
        long j23 = (((((long) (j(bArr2, 39) << 4)) & 4294967295L) - (j16 * 127719000)) - (j18 * -6428113)) - (j19 * 5343);
        long j24 = j14 + (k14 >> 28);
        long j25 = k14 & f100322b;
        long j26 = (k16 - (j19 * -6428113)) - (j24 * 5343);
        long j27 = ((j21 - (j19 * 127719000)) - (j24 * -6428113)) - (j25 * 5343);
        long j28 = j17 + (k17 >> 28);
        long j29 = (k17 & f100322b) + (j23 >> 28);
        long j30 = j11 - (j29 * -50998291);
        long j31 = (k11 - (j28 * -50998291)) - (j29 * 19280294);
        long j32 = ((j12 - (j25 * -50998291)) - (j28 * 19280294)) - (j29 * 127719000);
        long j33 = (((j22 - (j24 * 19280294)) - (j25 * 127719000)) - (j28 * -6428113)) - (j29 * 5343);
        long j34 = (j23 & f100322b) + (j26 >> 28);
        long j35 = j26 & f100322b;
        long j36 = k10 - (j34 * -50998291);
        long j37 = j30 - (j34 * 19280294);
        long j38 = j31 - (j34 * 127719000);
        long j39 = ((((k12 - (j24 * -50998291)) - (j25 * 19280294)) - (j28 * 127719000)) - (j29 * -6428113)) - (j34 * 5343);
        long j40 = j35 + (j27 >> 28);
        long j41 = j27 & f100322b;
        long j42 = j36 - (j40 * 19280294);
        long j43 = j37 - (j40 * 127719000);
        long j44 = j38 - (j40 * -6428113);
        long j45 = (j32 - (j34 * -6428113)) - (j40 * 5343);
        long j46 = ((((j20 - (j19 * 19280294)) - (j24 * 127719000)) - (j25 * -6428113)) - (j28 * 5343)) + (j33 >> 28);
        long j47 = j33 & f100322b;
        long j48 = j46 & f100322b;
        long j49 = j48 >>> 27;
        long j50 = j41 + (j46 >> 28) + j49;
        long k18 = (((long) k(bArr2, 0)) & 4294967295L) - (j50 * -50998291);
        long j51 = ((j10 - (j40 * -50998291)) - (j50 * 19280294)) + (k18 >> 28);
        long j52 = k18 & f100322b;
        long j53 = (j42 - (j50 * 127719000)) + (j51 >> 28);
        long j54 = j51 & f100322b;
        long j55 = (j43 - (j50 * -6428113)) + (j53 >> 28);
        long j56 = j53 & f100322b;
        long j57 = (j44 - (j50 * 5343)) + (j55 >> 28);
        long j58 = j55 & f100322b;
        long j59 = j45 + (j57 >> 28);
        long j60 = j57 & f100322b;
        long j61 = j39 + (j59 >> 28);
        long j62 = j59 & f100322b;
        long j63 = j47 + (j61 >> 28);
        long j64 = j61 & f100322b;
        long j65 = j48 + (j63 >> 28);
        long j66 = j63 & f100322b;
        long j67 = j65 >> 28;
        long j68 = j65 & f100322b;
        long j69 = j67 - j49;
        long j70 = j52 + (j69 & -50998291);
        long j71 = j54 + (j69 & 19280294) + (j70 >> 28);
        long j72 = j70 & f100322b;
        long j73 = j56 + (j69 & 127719000) + (j71 >> 28);
        long j74 = j71 & f100322b;
        long j75 = j58 + (j69 & -6428113) + (j73 >> 28);
        long j76 = j73 & f100322b;
        long j77 = j60 + (j69 & 5343) + (j75 >> 28);
        long j78 = j75 & f100322b;
        long j79 = j62 + (j77 >> 28);
        long j80 = j77 & f100322b;
        long j81 = j64 + (j79 >> 28);
        long j82 = j79 & f100322b;
        long j83 = j66 + (j81 >> 28);
        long j84 = j81 & f100322b;
        long j85 = j83 & f100322b;
        byte[] bArr3 = new byte[32];
        r(j72 | (j74 << 28), bArr3, 0);
        r((j78 << 28) | j76, bArr3, 7);
        r(j80 | (j82 << 28), bArr3, 14);
        r(j84 | (j85 << 28), bArr3, 21);
        q((int) (j68 + (j83 >> 28)), bArr3, 28);
        return bArr3;
    }

    private static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[16];
        n(bArr, 0, iArr);
        int[] iArr2 = new int[8];
        n(bArr2, 0, iArr2);
        int[] iArr3 = new int[8];
        n(bArr3, 0, iArr3);
        i.H(iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[64];
        for (int i10 = 0; i10 < 16; i10++) {
            q(iArr[i10], bArr4, i10 * 4);
        }
        return Z(bArr4);
    }

    private static void a0(byte[] bArr, e eVar, d dVar) {
        int[] iArr = new int[8];
        n(bArr, 0, iArr);
        o.u0(8, iArr, 3, 1);
        o.t(8, (~iArr[0]) & 1, iArr, f100334n, iArr);
        o.q0(8, iArr, 0);
        int[] T = T(eVar, 8);
        f fVar = new f();
        L(eVar, dVar);
        R(T, 7, fVar);
        D(fVar, dVar);
        int i10 = 62;
        while (true) {
            S(iArr, i10, T, fVar);
            D(fVar, dVar);
            N(dVar);
            N(dVar);
            N(dVar);
            i10--;
            if (i10 >= 0) {
                N(dVar);
            } else {
                return;
            }
        }
    }

    private static boolean b(byte[] bArr, byte b10) {
        return (bArr == null && b10 == 0) || (bArr != null && bArr.length < 256);
    }

    private static void b0(byte[] bArr, d dVar) {
        X();
        int[] iArr = new int[8];
        n(bArr, 0, iArr);
        o.t(8, (~iArr[0]) & 1, iArr, f100334n, iArr);
        o.q0(8, iArr, 1);
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = vo.b.i(iArr[i10]);
        }
        g gVar = new g();
        V(dVar);
        int i11 = 28;
        while (true) {
            for (int i12 = 0; i12 < 8; i12++) {
                int i13 = iArr[i12] >>> i11;
                int i14 = (i13 >>> 3) & 1;
                Q(i12, (i13 ^ (-i14)) & 7, gVar);
                org.bouncycastle.math.ec.rfc7748.b.m(i14, gVar.f100361a, gVar.f100362b);
                org.bouncycastle.math.ec.rfc7748.b.i(i14, gVar.f100363c);
                F(gVar, dVar);
            }
            i11 -= 4;
            if (i11 >= 0) {
                N(dVar);
            } else {
                return;
            }
        }
    }

    private static int c(int[] iArr, int[] iArr2) {
        int[] k10 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k11 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k12 = org.bouncycastle.math.ec.rfc7748.b.k();
        org.bouncycastle.math.ec.rfc7748.b.L(iArr, k11);
        org.bouncycastle.math.ec.rfc7748.b.L(iArr2, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k11, k12, k10);
        org.bouncycastle.math.ec.rfc7748.b.N(k12, k11, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k10, f100342v, k10);
        org.bouncycastle.math.ec.rfc7748.b.b(k10);
        org.bouncycastle.math.ec.rfc7748.b.N(k10, k12, k10);
        org.bouncycastle.math.ec.rfc7748.b.G(k10);
        return org.bouncycastle.math.ec.rfc7748.b.B(k10);
    }

    private static void c0(byte[] bArr, byte[] bArr2, int i10) {
        d dVar = new d();
        b0(bArr, dVar);
        if (s(dVar, bArr2, i10) == 0) {
            throw new IllegalStateException();
        }
    }

    private static int d(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] k10 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k11 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k12 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k13 = org.bouncycastle.math.ec.rfc7748.b.k();
        org.bouncycastle.math.ec.rfc7748.b.L(iArr, k11);
        org.bouncycastle.math.ec.rfc7748.b.L(iArr2, k12);
        org.bouncycastle.math.ec.rfc7748.b.L(iArr3, k13);
        org.bouncycastle.math.ec.rfc7748.b.E(k11, k12, k10);
        org.bouncycastle.math.ec.rfc7748.b.N(k12, k11, k12);
        org.bouncycastle.math.ec.rfc7748.b.E(k12, k13, k12);
        org.bouncycastle.math.ec.rfc7748.b.L(k13, k13);
        org.bouncycastle.math.ec.rfc7748.b.E(k10, f100342v, k10);
        org.bouncycastle.math.ec.rfc7748.b.a(k10, k13, k10);
        org.bouncycastle.math.ec.rfc7748.b.N(k10, k12, k10);
        org.bouncycastle.math.ec.rfc7748.b.G(k10);
        return org.bouncycastle.math.ec.rfc7748.b.B(k10);
    }

    public static void d0(a.b bVar, byte[] bArr, int i10, int[] iArr, int[] iArr2) {
        if (bVar != null) {
            byte[] bArr2 = new byte[32];
            Y(bArr, i10, bArr2);
            d dVar = new d();
            b0(bArr2, dVar);
            if (d(dVar.f100350a, dVar.f100351b, dVar.f100352c) != 0) {
                org.bouncycastle.math.ec.rfc7748.b.j(dVar.f100351b, 0, iArr, 0);
                org.bouncycastle.math.ec.rfc7748.b.j(dVar.f100352c, 0, iArr2, 0);
                return;
            }
            throw new IllegalStateException();
        }
        throw new NullPointerException("This method is only for use by X25519");
    }

    private static boolean e(byte[] bArr) {
        int[] iArr = new int[8];
        l(bArr, 0, iArr, 0, 8);
        iArr[7] = iArr[7] & Integer.MAX_VALUE;
        return !i.w(iArr, f100333m);
    }

    private static void e0(e eVar, d dVar) {
        byte[] w10 = w(f100334n, 5);
        f[] U = U(J(eVar), 8);
        V(dVar);
        int i10 = 252;
        while (true) {
            byte b10 = w10[i10];
            if (b10 != 0) {
                int i11 = b10 >> 31;
                boolean z10 = true;
                int i12 = (b10 ^ i11) >>> 1;
                if (i11 == 0) {
                    z10 = false;
                }
                G(z10, U[i12], dVar);
            }
            i10--;
            if (i10 >= 0) {
                N(dVar);
            } else {
                return;
            }
        }
    }

    private static boolean f(byte[] bArr, int[] iArr) {
        n(bArr, 0, iArr);
        return !i.w(iArr, f100334n);
    }

    private static void f0(int[] iArr, int[] iArr2, e eVar, d dVar) {
        X();
        byte[] w10 = w(iArr, 7);
        byte[] w11 = w(iArr2, 5);
        f[] U = U(J(eVar), 8);
        V(dVar);
        int i10 = 252;
        while (true) {
            byte b10 = w10[i10];
            boolean z10 = false;
            if (b10 != 0) {
                int i11 = b10 >> 31;
                G(i11 != 0, F[(b10 ^ i11) >>> 1], dVar);
            }
            byte b11 = w11[i10];
            if (b11 != 0) {
                int i12 = b11 >> 31;
                int i13 = (b11 ^ i12) >>> 1;
                if (i12 != 0) {
                    z10 = true;
                }
                G(z10, U[i13], dVar);
            }
            i10--;
            if (i10 >= 0) {
                N(dVar);
            } else {
                return;
            }
        }
    }

    private static byte[] g(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    public static void g0(byte[] bArr, int i10, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        y(bArr, i10, (byte[]) null, (byte) 0, bArr2, i11, i12, bArr3, i13);
    }

    private static s h() {
        return new h0();
    }

    public static void h0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12, int i13, byte[] bArr4, int i14) {
        z(bArr, i10, bArr2, i11, (byte[]) null, (byte) 0, bArr3, i12, i13, bArr4, i14);
    }

    public static s i() {
        return h();
    }

    public static void i0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        z(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13, bArr5, i14);
    }

    private static int j(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        return ((bArr[i11 + 1] & 255) << 16) | (bArr[i10] & 255) | ((bArr[i11] & 255) << 8);
    }

    public static void j0(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, int i12, byte[] bArr4, int i13) {
        y(bArr, i10, bArr2, (byte) 0, bArr3, i11, i12, bArr4, i13);
    }

    private static int k(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        return (bArr[i12 + 1] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i11] & 255) << 8) | ((bArr[i12] & 255) << 16);
    }

    public static void k0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, s sVar, byte[] bArr4, int i12) {
        byte[] bArr5 = new byte[64];
        if (64 == sVar.doFinal(bArr5, 0)) {
            z(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr5, 0, 64, bArr4, i12);
            return;
        }
        throw new IllegalArgumentException("ph");
    }

    private static void l(byte[] bArr, int i10, int[] iArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            iArr[i11 + i13] = k(bArr, (i13 * 4) + i10);
        }
    }

    public static void l0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, byte[] bArr5, int i13) {
        z(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, i12, 64, bArr5, i13);
    }

    private static boolean m(byte[] bArr, int i10, boolean z10, e eVar) {
        byte[] g10 = g(bArr, i10, 32);
        boolean z11 = false;
        if (!e(g10)) {
            return false;
        }
        byte b10 = g10[31];
        int i11 = (b10 & 128) >>> 7;
        g10[31] = (byte) (b10 & n.f92537c);
        org.bouncycastle.math.ec.rfc7748.b.n(g10, 0, eVar.f100356b);
        int[] k10 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k11 = org.bouncycastle.math.ec.rfc7748.b.k();
        org.bouncycastle.math.ec.rfc7748.b.L(eVar.f100356b, k10);
        org.bouncycastle.math.ec.rfc7748.b.E(f100342v, k10, k11);
        org.bouncycastle.math.ec.rfc7748.b.O(k10);
        org.bouncycastle.math.ec.rfc7748.b.b(k11);
        if (!org.bouncycastle.math.ec.rfc7748.b.M(k10, k11, eVar.f100355a)) {
            return false;
        }
        org.bouncycastle.math.ec.rfc7748.b.G(eVar.f100355a);
        if (i11 == 1 && org.bouncycastle.math.ec.rfc7748.b.C(eVar.f100355a)) {
            return false;
        }
        int[] iArr = eVar.f100355a;
        if (i11 != (iArr[0] & 1)) {
            z11 = true;
        }
        if (z10 ^ z11) {
            org.bouncycastle.math.ec.rfc7748.b.F(iArr, iArr);
        }
        return true;
    }

    public static void m0(byte[] bArr, int i10, byte[] bArr2, s sVar, byte[] bArr3, int i11) {
        byte[] bArr4 = new byte[64];
        if (64 == sVar.doFinal(bArr4, 0)) {
            y(bArr, i10, bArr2, (byte) 1, bArr4, 0, 64, bArr3, i11);
            return;
        }
        throw new IllegalArgumentException("ph");
    }

    private static void n(byte[] bArr, int i10, int[] iArr) {
        l(bArr, i10, iArr, 0, 8);
    }

    public static void n0(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11, byte[] bArr4, int i12) {
        y(bArr, i10, bArr2, (byte) 1, bArr3, i11, 64, bArr4, i12);
    }

    private static void o(s sVar, byte b10, byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = f100332l;
            int length = bArr2.length;
            int i10 = length + 2;
            int length2 = bArr.length + i10;
            byte[] bArr3 = new byte[length2];
            System.arraycopy(bArr2, 0, bArr3, 0, length);
            bArr3[length] = b10;
            bArr3[length + 1] = (byte) bArr.length;
            System.arraycopy(bArr, 0, bArr3, i10, bArr.length);
            sVar.update(bArr3, 0, length2);
        }
    }

    public static boolean o0(byte[] bArr, int i10) {
        e eVar = new e();
        if (!m(bArr, i10, false, eVar)) {
            return false;
        }
        org.bouncycastle.math.ec.rfc7748.b.G(eVar.f100355a);
        org.bouncycastle.math.ec.rfc7748.b.G(eVar.f100356b);
        if (B(eVar.f100355a, eVar.f100356b)) {
            return false;
        }
        d dVar = new d();
        e0(eVar, dVar);
        org.bouncycastle.math.ec.rfc7748.b.G(dVar.f100350a);
        org.bouncycastle.math.ec.rfc7748.b.G(dVar.f100351b);
        org.bouncycastle.math.ec.rfc7748.b.G(dVar.f100352c);
        return C(dVar.f100350a, dVar.f100351b, dVar.f100352c);
    }

    private static void p(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        int i12 = i11 + 1;
        bArr[i12] = (byte) (i10 >>> 8);
        bArr[i12 + 1] = (byte) (i10 >>> 16);
    }

    public static boolean p0(byte[] bArr, int i10) {
        return m(bArr, i10, false, new e());
    }

    private static void q(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        int i12 = i11 + 1;
        bArr[i12] = (byte) (i10 >>> 8);
        int i13 = i12 + 1;
        bArr[i13] = (byte) (i10 >>> 16);
        bArr[i13 + 1] = (byte) (i10 >>> 24);
    }

    public static boolean q0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12, int i13) {
        return A(bArr, i10, bArr2, i11, (byte[]) null, (byte) 0, bArr3, i12, i13);
    }

    private static void r(long j10, byte[] bArr, int i10) {
        q((int) j10, bArr, i10);
        p((int) (j10 >>> 32), bArr, i10 + 4);
    }

    public static boolean r0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12, int i13) {
        return A(bArr, i10, bArr2, i11, bArr3, (byte) 0, bArr4, i12, i13);
    }

    private static int s(d dVar, byte[] bArr, int i10) {
        int[] k10 = org.bouncycastle.math.ec.rfc7748.b.k();
        int[] k11 = org.bouncycastle.math.ec.rfc7748.b.k();
        org.bouncycastle.math.ec.rfc7748.b.x(dVar.f100352c, k11);
        org.bouncycastle.math.ec.rfc7748.b.E(dVar.f100350a, k11, k10);
        org.bouncycastle.math.ec.rfc7748.b.E(dVar.f100351b, k11, k11);
        org.bouncycastle.math.ec.rfc7748.b.G(k10);
        org.bouncycastle.math.ec.rfc7748.b.G(k11);
        int c10 = c(k10, k11);
        org.bouncycastle.math.ec.rfc7748.b.s(k11, bArr, i10);
        int i11 = (i10 + 32) - 1;
        bArr[i11] = (byte) (((k10[0] & 1) << 7) | bArr[i11]);
        return c10;
    }

    public static boolean s0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, s sVar) {
        byte[] bArr4 = new byte[64];
        if (64 == sVar.doFinal(bArr4, 0)) {
            return A(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, 0, 64);
        }
        throw new IllegalArgumentException("ph");
    }

    public static void t(SecureRandom secureRandom, byte[] bArr) {
        secureRandom.nextBytes(bArr);
    }

    public static boolean t0(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte[] bArr4, int i12) {
        return A(bArr, i10, bArr2, i11, bArr3, (byte) 1, bArr4, i12, 64);
    }

    public static void u(byte[] bArr, int i10, byte[] bArr2, int i11) {
        s h10 = h();
        byte[] bArr3 = new byte[h10.e()];
        h10.update(bArr, i10, 32);
        h10.doFinal(bArr3, 0);
        byte[] bArr4 = new byte[32];
        Y(bArr3, 0, bArr4);
        c0(bArr4, bArr2, i11);
    }

    private static int v(int[] iArr, int i10) {
        return (iArr[i10 >>> 3] >>> ((i10 & 7) << 2)) & 15;
    }

    private static byte[] w(int[] iArr, int i10) {
        int i11;
        int[] iArr2 = new int[16];
        int i12 = 0;
        int i13 = 8;
        int i14 = 16;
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
        byte[] bArr = new byte[253];
        int i18 = 32 - i10;
        int i19 = 0;
        int i20 = 0;
        while (i12 < 16) {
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

    private static void x(s sVar, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, byte[] bArr4, byte b10, byte[] bArr5, int i11, int i12, byte[] bArr6, int i13) {
        o(sVar, b10, bArr4);
        sVar.update(bArr, 32, 32);
        sVar.update(bArr5, i11, i12);
        sVar.doFinal(bArr, 0);
        byte[] Z = Z(bArr);
        byte[] bArr7 = new byte[32];
        c0(Z, bArr7, 0);
        o(sVar, b10, bArr4);
        sVar.update(bArr7, 0, 32);
        sVar.update(bArr3, i10, 32);
        sVar.update(bArr5, i11, i12);
        sVar.doFinal(bArr, 0);
        byte[] a10 = a(Z, Z(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i13, 32);
        System.arraycopy(a10, 0, bArr6, i13 + 32, 32);
    }

    private static void y(byte[] bArr, int i10, byte[] bArr2, byte b10, byte[] bArr3, int i11, int i12, byte[] bArr4, int i13) {
        if (b(bArr2, b10)) {
            s h10 = h();
            byte[] bArr5 = new byte[h10.e()];
            byte[] bArr6 = bArr;
            int i14 = i10;
            h10.update(bArr, i10, 32);
            h10.doFinal(bArr5, 0);
            byte[] bArr7 = new byte[32];
            Y(bArr5, 0, bArr7);
            byte[] bArr8 = new byte[32];
            c0(bArr7, bArr8, 0);
            x(h10, bArr5, bArr7, bArr8, 0, bArr2, b10, bArr3, i11, i12, bArr4, i13);
            return;
        }
        throw new IllegalArgumentException("ctx");
    }

    private static void z(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, byte b10, byte[] bArr4, int i12, int i13, byte[] bArr5, int i14) {
        if (b(bArr3, b10)) {
            s h10 = h();
            byte[] bArr6 = new byte[h10.e()];
            byte[] bArr7 = bArr;
            int i15 = i10;
            h10.update(bArr, i10, 32);
            h10.doFinal(bArr6, 0);
            byte[] bArr8 = new byte[32];
            Y(bArr6, 0, bArr8);
            x(h10, bArr6, bArr8, bArr2, i11, bArr3, b10, bArr4, i12, i13, bArr5, i14);
            return;
        }
        throw new IllegalArgumentException("ctx");
    }
}
