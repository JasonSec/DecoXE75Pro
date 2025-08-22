package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.s;
import org.bouncycastle.util.l;
import org.bouncycastle.util.o;

public class a {

    /* renamed from: e  reason: collision with root package name */
    private static final int f50303e = 1024;

    /* renamed from: f  reason: collision with root package name */
    private static final int f50304f = 128;

    /* renamed from: g  reason: collision with root package name */
    private static final int f50305g = 128;

    /* renamed from: h  reason: collision with root package name */
    private static final int f50306h = 64;

    /* renamed from: i  reason: collision with root package name */
    private static final int f50307i = 72;

    /* renamed from: j  reason: collision with root package name */
    private static final int f50308j = 4;

    /* renamed from: k  reason: collision with root package name */
    private static final int f50309k = 1;

    /* renamed from: l  reason: collision with root package name */
    private static final int f50310l = 16777216;

    /* renamed from: m  reason: collision with root package name */
    private static final int f50311m = 4;

    /* renamed from: n  reason: collision with root package name */
    private static final int f50312n = 1;

    /* renamed from: o  reason: collision with root package name */
    private static final long f50313o = 4294967295L;

    /* renamed from: p  reason: collision with root package name */
    private static final byte[] f50314p = new byte[4];

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.crypto.params.b f50315a;

    /* renamed from: b  reason: collision with root package name */
    private b[] f50316b;

    /* renamed from: c  reason: collision with root package name */
    private int f50317c;

    /* renamed from: d  reason: collision with root package name */
    private int f50318d;

    private static class b {

        /* renamed from: b  reason: collision with root package name */
        private static final int f50319b = 128;
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final long[] f50320a;

        private b() {
            this.f50320a = new long[128];
        }

        /* access modifiers changed from: private */
        public void g(b bVar) {
            System.arraycopy(bVar.f50320a, 0, this.f50320a, 0, 128);
        }

        /* access modifiers changed from: private */
        public void j(b bVar, b bVar2) {
            long[] jArr = this.f50320a;
            long[] jArr2 = bVar.f50320a;
            long[] jArr3 = bVar2.f50320a;
            for (int i10 = 0; i10 < 128; i10++) {
                jArr[i10] = jArr2[i10] ^ jArr3[i10];
            }
        }

        /* access modifiers changed from: private */
        public void k(b bVar) {
            long[] jArr = this.f50320a;
            long[] jArr2 = bVar.f50320a;
            for (int i10 = 0; i10 < 128; i10++) {
                jArr[i10] = jArr[i10] ^ jArr2[i10];
            }
        }

        /* access modifiers changed from: private */
        public void l(b bVar, b bVar2) {
            long[] jArr = this.f50320a;
            long[] jArr2 = bVar.f50320a;
            long[] jArr3 = bVar2.f50320a;
            for (int i10 = 0; i10 < 128; i10++) {
                jArr[i10] = jArr[i10] ^ (jArr2[i10] ^ jArr3[i10]);
            }
        }

        public b f() {
            org.bouncycastle.util.a.k0(this.f50320a, 0);
            return this;
        }

        /* access modifiers changed from: package-private */
        public void h(byte[] bArr) {
            if (bArr.length >= 1024) {
                o.w(bArr, 0, this.f50320a);
                return;
            }
            throw new IllegalArgumentException("input shorter than blocksize");
        }

        /* access modifiers changed from: package-private */
        public void i(byte[] bArr) {
            if (bArr.length >= 1024) {
                o.H(this.f50320a, bArr, 0);
                return;
            }
            throw new IllegalArgumentException("output shorter than blocksize");
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        b f50321a;

        /* renamed from: b  reason: collision with root package name */
        b f50322b;

        /* renamed from: c  reason: collision with root package name */
        b f50323c;

        /* renamed from: d  reason: collision with root package name */
        b f50324d;

        private c() {
            this.f50321a = new b();
            this.f50322b = new b();
            this.f50323c = new b();
            this.f50324d = new b();
        }

        private void d() {
            for (int i10 = 0; i10 < 8; i10++) {
                int i11 = i10 * 16;
                a.C(this.f50322b, i11, i11 + 1, i11 + 2, i11 + 3, i11 + 4, i11 + 5, i11 + 6, i11 + 7, i11 + 8, i11 + 9, i11 + 10, i11 + 11, i11 + 12, i11 + 13, i11 + 14, i11 + 15);
            }
            for (int i12 = 0; i12 < 8; i12++) {
                int i13 = i12 * 2;
                a.C(this.f50322b, i13, i13 + 1, i13 + 16, i13 + 17, i13 + 32, i13 + 33, i13 + 48, i13 + 49, i13 + 64, i13 + 65, i13 + 80, i13 + 81, i13 + 96, i13 + 97, i13 + 112, i13 + 113);
            }
        }

        /* access modifiers changed from: private */
        public void e(b bVar, b bVar2) {
            this.f50322b.g(bVar);
            d();
            bVar2.j(bVar, this.f50322b);
        }

        /* access modifiers changed from: private */
        public void f(b bVar, b bVar2, b bVar3) {
            this.f50321a.j(bVar, bVar2);
            this.f50322b.g(this.f50321a);
            d();
            bVar3.j(this.f50321a, this.f50322b);
        }

        /* access modifiers changed from: private */
        public void g(b bVar, b bVar2, b bVar3) {
            this.f50321a.j(bVar, bVar2);
            this.f50322b.g(this.f50321a);
            d();
            bVar3.l(this.f50321a, this.f50322b);
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        int f50325a;

        /* renamed from: b  reason: collision with root package name */
        int f50326b;

        /* renamed from: c  reason: collision with root package name */
        int f50327c;

        d() {
        }
    }

    private static void A(long[] jArr, int i10, int i11, int i12, int i13) {
        long j10 = jArr[i10];
        long j11 = jArr[i11];
        long j12 = j10 + j11 + ((j10 & 4294967295L) * 2 * (4294967295L & j11));
        long f10 = l.f(jArr[i12] ^ j12, i13);
        jArr[i10] = j12;
        jArr[i12] = f10;
    }

    private void B() {
        if (this.f50316b != null) {
            int i10 = 0;
            while (true) {
                b[] bVarArr = this.f50316b;
                if (i10 < bVarArr.length) {
                    b bVar = bVarArr[i10];
                    if (bVar != null) {
                        bVar.f();
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static void C(b bVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25) {
        int i26 = i10;
        int i27 = i11;
        int i28 = i12;
        int i29 = i13;
        int i30 = i15;
        int i31 = i16;
        int i32 = i17;
        int i33 = i18;
        int i34 = i19;
        int i35 = i20;
        int i36 = i21;
        int i37 = i22;
        int i38 = i23;
        int i39 = i24;
        int i40 = i25;
        long[] b10 = bVar.f50320a;
        a(b10, i26, i14, i33, i37);
        a(b10, i27, i30, i34, i38);
        a(b10, i28, i31, i35, i39);
        long[] jArr = b10;
        int i41 = i13;
        a(jArr, i41, i32, i36, i40);
        a(jArr, i26, i30, i35, i40);
        a(jArr, i27, i31, i36, i37);
        a(jArr, i28, i32, i33, i38);
        a(jArr, i41, i14, i34, i39);
    }

    private static void a(long[] jArr, int i10, int i11, int i12, int i13) {
        A(jArr, i10, i11, i13, 32);
        A(jArr, i12, i13, i11, 24);
        A(jArr, i10, i11, i13, 16);
        A(jArr, i12, i13, i11, 63);
    }

    private static void c(byte[] bArr, s sVar, byte[] bArr2) {
        if (bArr2 == null) {
            sVar.update(f50314p, 0, 4);
            return;
        }
        o.m(bArr2.length, bArr, 0);
        sVar.update(bArr, 0, 4);
        sVar.update(bArr2, 0, bArr2.length);
    }

    private void d(byte[] bArr, byte[] bArr2, int i10, int i11) {
        b bVar = this.f50316b[this.f50318d - 1];
        for (int i12 = 1; i12 < this.f50315a.e(); i12++) {
            int i13 = this.f50318d;
            bVar.k(this.f50316b[(i12 * i13) + (i13 - 1)]);
        }
        bVar.i(bArr);
        r(bArr, bArr2, i10, i11);
    }

    private void e(org.bouncycastle.crypto.params.b bVar) {
        int f10 = bVar.f();
        if (f10 < bVar.e() * 8) {
            f10 = bVar.e() * 8;
        }
        int e10 = f10 / (bVar.e() * 4);
        this.f50317c = e10;
        this.f50318d = e10 * 4;
        u(e10 * bVar.e() * 4);
    }

    private void f(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[72];
        System.arraycopy(bArr2, 0, bArr3, 0, 64);
        bArr3[64] = 1;
        for (int i10 = 0; i10 < this.f50315a.e(); i10++) {
            o.m(i10, bArr2, 68);
            o.m(i10, bArr3, 68);
            r(bArr2, bArr, 0, 1024);
            this.f50316b[(this.f50318d * i10) + 0].h(bArr);
            r(bArr3, bArr, 0, 1024);
            this.f50316b[(this.f50318d * i10) + 1].h(bArr);
        }
    }

    private void g() {
        c cVar = new c();
        d dVar = new d();
        for (int i10 = 0; i10 < this.f50315a.d(); i10++) {
            dVar.f50325a = i10;
            for (int i11 = 0; i11 < 4; i11++) {
                dVar.f50327c = i11;
                for (int i12 = 0; i12 < this.f50315a.e(); i12++) {
                    dVar.f50326b = i12;
                    h(cVar, dVar);
                }
            }
        }
    }

    private void h(c cVar, d dVar) {
        b bVar;
        b bVar2;
        c cVar2 = cVar;
        d dVar2 = dVar;
        boolean x10 = x(dVar2);
        int q10 = q(dVar);
        int i10 = (dVar2.f50326b * this.f50318d) + (dVar2.f50327c * this.f50317c) + q10;
        int m10 = m(i10);
        if (x10) {
            b f10 = cVar2.f50323c.f();
            b f11 = cVar2.f50324d.f();
            t(cVar2, dVar2, f11, f10);
            bVar2 = f10;
            bVar = f11;
        } else {
            bVar2 = null;
            bVar = null;
        }
        boolean y10 = y(dVar2);
        int i11 = q10;
        int i12 = i10;
        int i13 = m10;
        while (i11 < this.f50317c) {
            long n10 = n(cVar, i11, bVar2, bVar, i13, x10);
            int p10 = p(dVar2, n10);
            int o10 = o(dVar, i11, n10, p10 == dVar2.f50326b);
            b[] bVarArr = this.f50316b;
            b bVar3 = bVarArr[i13];
            b bVar4 = bVarArr[(this.f50318d * p10) + o10];
            b bVar5 = bVarArr[i12];
            if (y10) {
                cVar2.g(bVar3, bVar4, bVar5);
            } else {
                cVar2.f(bVar3, bVar4, bVar5);
            }
            i11++;
            i13 = i12;
            i12++;
        }
    }

    private int m(int i10) {
        int i11 = this.f50318d;
        return i10 % i11 == 0 ? (i10 + i11) - 1 : i10 - 1;
    }

    private long n(c cVar, int i10, b bVar, b bVar2, int i11, boolean z10) {
        if (!z10) {
            return this.f50316b[i11].f50320a[0];
        }
        int i12 = i10 % 128;
        if (i12 == 0) {
            z(cVar, bVar2, bVar);
        }
        return bVar.f50320a[i12];
    }

    private int o(d dVar, int i10, long j10, boolean z10) {
        int i11;
        int i12;
        int i13 = dVar.f50325a;
        int i14 = -1;
        int i15 = 0;
        int i16 = dVar.f50327c;
        if (i13 != 0) {
            int i17 = this.f50317c;
            int i18 = this.f50318d;
            int i19 = ((i16 + 1) * i17) % i18;
            int i20 = i18 - i17;
            if (z10) {
                i12 = (i20 + i10) - 1;
            } else {
                if (i10 != 0) {
                    i14 = 0;
                }
                i12 = i20 + i14;
            }
            i15 = i19;
            i11 = i12;
        } else if (z10) {
            i11 = ((i16 * this.f50317c) + i10) - 1;
        } else {
            int i21 = i16 * this.f50317c;
            if (i10 != 0) {
                i14 = 0;
            }
            i11 = i21 + i14;
        }
        long j11 = j10 & 4294967295L;
        return ((int) (((long) i15) + (((long) (i11 - 1)) - ((((long) i11) * ((j11 * j11) >>> 32)) >>> 32)))) % this.f50318d;
    }

    private int p(d dVar, long j10) {
        int e10 = (int) ((j10 >>> 32) % ((long) this.f50315a.e()));
        return (dVar.f50325a == 0 && dVar.f50327c == 0) ? dVar.f50326b : e10;
    }

    private static int q(d dVar) {
        return (dVar.f50325a == 0 && dVar.f50327c == 0) ? 2 : 0;
    }

    private void r(byte[] bArr, byte[] bArr2, int i10, int i11) {
        byte[] bArr3 = new byte[4];
        o.m(i11, bArr3, 0);
        if (i11 <= 64) {
            org.bouncycastle.crypto.digests.a aVar = new org.bouncycastle.crypto.digests.a(i11 * 8);
            aVar.update(bArr3, 0, 4);
            aVar.update(bArr, 0, bArr.length);
            aVar.doFinal(bArr2, i10);
            return;
        }
        org.bouncycastle.crypto.digests.a aVar2 = new org.bouncycastle.crypto.digests.a(512);
        byte[] bArr4 = new byte[64];
        aVar2.update(bArr3, 0, 4);
        aVar2.update(bArr, 0, bArr.length);
        aVar2.doFinal(bArr4, 0);
        System.arraycopy(bArr4, 0, bArr2, i10, 32);
        int i12 = i10 + 32;
        int i13 = 2;
        int i14 = ((i11 + 31) / 32) - 2;
        while (i13 <= i14) {
            aVar2.update(bArr4, 0, 64);
            aVar2.doFinal(bArr4, 0);
            System.arraycopy(bArr4, 0, bArr2, i12, 32);
            i13++;
            i12 += 32;
        }
        org.bouncycastle.crypto.digests.a aVar3 = new org.bouncycastle.crypto.digests.a((i11 - (i14 * 32)) * 8);
        aVar3.update(bArr4, 0, 64);
        aVar3.doFinal(bArr2, i12);
    }

    private void t(c cVar, d dVar, b bVar, b bVar2) {
        bVar.f50320a[0] = w(dVar.f50325a);
        bVar.f50320a[1] = w(dVar.f50326b);
        bVar.f50320a[2] = w(dVar.f50327c);
        bVar.f50320a[3] = w(this.f50316b.length);
        bVar.f50320a[4] = w(this.f50315a.d());
        bVar.f50320a[5] = w(this.f50315a.i());
        if (dVar.f50325a == 0 && dVar.f50327c == 0) {
            z(cVar, bVar, bVar2);
        }
    }

    private void u(int i10) {
        this.f50316b = new b[i10];
        int i11 = 0;
        while (true) {
            b[] bVarArr = this.f50316b;
            if (i11 < bVarArr.length) {
                bVarArr[i11] = new b();
                i11++;
            } else {
                return;
            }
        }
    }

    private void v(byte[] bArr, byte[] bArr2, int i10) {
        org.bouncycastle.crypto.digests.a aVar = new org.bouncycastle.crypto.digests.a(512);
        o.o(new int[]{this.f50315a.e(), i10, this.f50315a.f(), this.f50315a.d(), this.f50315a.j(), this.f50315a.i()}, bArr, 0);
        aVar.update(bArr, 0, 24);
        c(bArr, aVar, bArr2);
        c(bArr, aVar, this.f50315a.g());
        c(bArr, aVar, this.f50315a.h());
        c(bArr, aVar, this.f50315a.b());
        byte[] bArr3 = new byte[72];
        aVar.doFinal(bArr3, 0);
        f(bArr, bArr3);
    }

    private long w(int i10) {
        return ((long) i10) & 4294967295L;
    }

    private boolean x(d dVar) {
        if (this.f50315a.i() != 1) {
            return this.f50315a.i() == 2 && dVar.f50325a == 0 && dVar.f50327c < 2;
        }
        return true;
    }

    private boolean y(d dVar) {
        return (dVar.f50325a == 0 || this.f50315a.j() == 16) ? false : true;
    }

    private void z(c cVar, b bVar, b bVar2) {
        long[] b10 = bVar.f50320a;
        b10[6] = b10[6] + 1;
        cVar.e(bVar, bVar2);
        cVar.e(bVar2, bVar2);
    }

    public int i(byte[] bArr, byte[] bArr2) {
        return j(bArr, bArr2, 0, bArr2.length);
    }

    public int j(byte[] bArr, byte[] bArr2, int i10, int i11) {
        if (i11 >= 4) {
            byte[] bArr3 = new byte[1024];
            v(bArr3, bArr, i11);
            g();
            d(bArr3, bArr2, i10, i11);
            B();
            return i11;
        }
        throw new IllegalStateException("output length less than 4");
    }

    public int k(char[] cArr, byte[] bArr) {
        return i(this.f50315a.c().convert(cArr), bArr);
    }

    public int l(char[] cArr, byte[] bArr, int i10, int i11) {
        return j(this.f50315a.c().convert(cArr), bArr, i10, i11);
    }

    public void s(org.bouncycastle.crypto.params.b bVar) {
        this.f50315a = bVar;
        if (bVar.e() < 1) {
            throw new IllegalStateException("lanes must be greater than 1");
        } else if (bVar.e() > 16777216) {
            throw new IllegalStateException("lanes must be less than 16777216");
        } else if (bVar.f() < bVar.e() * 2) {
            throw new IllegalStateException("memory is less than: " + (bVar.e() * 2) + " expected " + (bVar.e() * 2));
        } else if (bVar.d() >= 1) {
            e(bVar);
        } else {
            throw new IllegalStateException("iterations is less than: 1");
        }
    }
}
