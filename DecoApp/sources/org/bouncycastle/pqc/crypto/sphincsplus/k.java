package org.bouncycastle.pqc.crypto.sphincsplus;

import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.crypto.generators.d0;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.o1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.o;

abstract class k {

    /* renamed from: a  reason: collision with root package name */
    final boolean f101859a;

    /* renamed from: b  reason: collision with root package name */
    final int f101860b;

    /* renamed from: c  reason: collision with root package name */
    final int f101861c;

    /* renamed from: d  reason: collision with root package name */
    final int f101862d;

    /* renamed from: e  reason: collision with root package name */
    final int f101863e;

    /* renamed from: f  reason: collision with root package name */
    final int f101864f;

    /* renamed from: g  reason: collision with root package name */
    final int f101865g;

    /* renamed from: h  reason: collision with root package name */
    final int f101866h;

    /* renamed from: i  reason: collision with root package name */
    final int f101867i;

    /* renamed from: j  reason: collision with root package name */
    final int f101868j;

    /* renamed from: k  reason: collision with root package name */
    final int f101869k;

    /* renamed from: l  reason: collision with root package name */
    final int f101870l;

    /* renamed from: m  reason: collision with root package name */
    final int f101871m;

    static class a extends k {

        /* renamed from: n  reason: collision with root package name */
        private final byte[] f101872n = new byte[64];

        /* renamed from: o  reason: collision with root package name */
        private final s f101873o;

        /* renamed from: p  reason: collision with root package name */
        private final byte[] f101874p;

        /* renamed from: q  reason: collision with root package name */
        private final org.bouncycastle.crypto.macs.k f101875q;

        /* renamed from: r  reason: collision with root package name */
        private final d0 f101876r;

        /* renamed from: s  reason: collision with root package name */
        private final byte[] f101877s;

        /* renamed from: t  reason: collision with root package name */
        private final s f101878t;

        public a(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
            super(z10, i10, i11, i12, i13, i14, i15);
            d0 d0Var;
            e0 e0Var = new e0();
            this.f101873o = e0Var;
            if (i10 == 32) {
                this.f101878t = new h0();
                this.f101875q = new org.bouncycastle.crypto.macs.k(new h0());
                d0Var = new d0(new h0());
            } else {
                this.f101878t = new e0();
                this.f101875q = new org.bouncycastle.crypto.macs.k(new e0());
                d0Var = new d0(new e0());
            }
            this.f101876r = d0Var;
            this.f101874p = new byte[e0Var.e()];
            this.f101877s = new byte[this.f101875q.c()];
        }

        private byte[] j(a aVar) {
            byte[] bArr = new byte[22];
            System.arraycopy(aVar.f101835a, 3, bArr, 0, 1);
            System.arraycopy(aVar.f101835a, 8, bArr, 1, 8);
            System.arraycopy(aVar.f101835a, 19, bArr, 9, 1);
            System.arraycopy(aVar.f101835a, 20, bArr, 10, 12);
            return bArr;
        }

        public byte[] a(byte[] bArr, a aVar, byte[] bArr2) {
            byte[] j10 = j(aVar);
            if (this.f101859a) {
                bArr2 = i(org.bouncycastle.util.a.B(bArr, j10), bArr2);
            }
            this.f101873o.update(bArr, 0, bArr.length);
            this.f101873o.update(this.f101872n, 0, 64 - bArr.length);
            this.f101873o.update(j10, 0, j10.length);
            this.f101873o.update(bArr2, 0, bArr2.length);
            this.f101873o.doFinal(this.f101874p, 0);
            return org.bouncycastle.util.a.W(this.f101874p, 0, this.f101860b);
        }

        public byte[] b(byte[] bArr, a aVar, byte[] bArr2, byte[] bArr3) {
            byte[] B = org.bouncycastle.util.a.B(bArr2, bArr3);
            byte[] j10 = j(aVar);
            if (this.f101859a) {
                B = i(org.bouncycastle.util.a.B(bArr, j10), B);
            }
            this.f101873o.update(bArr, 0, bArr.length);
            this.f101873o.update(this.f101872n, 0, 64 - this.f101860b);
            this.f101873o.update(j10, 0, j10.length);
            this.f101873o.update(B, 0, B.length);
            this.f101873o.doFinal(this.f101874p, 0);
            return org.bouncycastle.util.a.W(this.f101874p, 0, this.f101860b);
        }

        /* access modifiers changed from: package-private */
        public d c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
            int i10 = ((this.f101867i * this.f101868j) + 7) / 8;
            int i11 = this.f101869k;
            int i12 = i11 / this.f101866h;
            int i13 = i11 - i12;
            int i14 = (i12 + 7) / 8;
            int i15 = (i13 + 7) / 8;
            byte[] bArr5 = new byte[this.f101878t.e()];
            this.f101878t.update(bArr, 0, bArr.length);
            this.f101878t.update(bArr2, 0, bArr2.length);
            this.f101878t.update(bArr3, 0, bArr3.length);
            this.f101878t.update(bArr4, 0, bArr4.length);
            this.f101878t.doFinal(bArr5, 0);
            byte[] h10 = h(org.bouncycastle.util.a.C(bArr, bArr2, bArr5), new byte[(i10 + i14 + i15)]);
            byte[] bArr6 = new byte[8];
            System.arraycopy(h10, i10, bArr6, 8 - i15, i15);
            long d10 = o.d(bArr6, 0) & (-1 >>> (64 - i13));
            byte[] bArr7 = new byte[4];
            System.arraycopy(h10, i15 + i10, bArr7, 4 - i14, i14);
            return new d(d10, o.a(bArr7, 0) & (-1 >>> (32 - i12)), org.bouncycastle.util.a.W(h10, 0, i10));
        }

        /* access modifiers changed from: package-private */
        public byte[] d(byte[] bArr, a aVar) {
            int length = bArr.length;
            this.f101873o.update(bArr, 0, bArr.length);
            byte[] j10 = j(aVar);
            this.f101873o.update(j10, 0, j10.length);
            this.f101873o.doFinal(this.f101874p, 0);
            return org.bouncycastle.util.a.W(this.f101874p, 0, length);
        }

        public byte[] e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            this.f101875q.a(new n1(bArr));
            this.f101875q.update(bArr2, 0, bArr2.length);
            this.f101875q.update(bArr3, 0, bArr3.length);
            this.f101875q.doFinal(this.f101877s, 0);
            return org.bouncycastle.util.a.W(this.f101877s, 0, this.f101860b);
        }

        public byte[] f(byte[] bArr, a aVar, byte[] bArr2) {
            byte[] j10 = j(aVar);
            if (this.f101859a) {
                bArr2 = i(org.bouncycastle.util.a.B(bArr, j10), bArr2);
            }
            this.f101873o.update(bArr, 0, bArr.length);
            this.f101873o.update(this.f101872n, 0, 64 - this.f101860b);
            this.f101873o.update(j10, 0, j10.length);
            this.f101873o.update(bArr2, 0, bArr2.length);
            this.f101873o.doFinal(this.f101874p, 0);
            return org.bouncycastle.util.a.W(this.f101874p, 0, this.f101860b);
        }

        /* access modifiers changed from: protected */
        public byte[] h(byte[] bArr, byte[] bArr2) {
            int length = bArr2.length;
            byte[] bArr3 = new byte[length];
            this.f101876r.a(new o1(bArr));
            this.f101876r.b(bArr3, 0, length);
            for (int i10 = 0; i10 < bArr2.length; i10++) {
                bArr3[i10] = (byte) (bArr3[i10] ^ bArr2[i10]);
            }
            return bArr3;
        }

        /* access modifiers changed from: protected */
        public byte[] i(byte[] bArr, byte[] bArr2) {
            int length = bArr2.length;
            byte[] bArr3 = new byte[length];
            d0 d0Var = new d0(new e0());
            d0Var.a(new o1(bArr));
            d0Var.b(bArr3, 0, length);
            for (int i10 = 0; i10 < bArr2.length; i10++) {
                bArr3[i10] = (byte) (bArr3[i10] ^ bArr2[i10]);
            }
            return bArr3;
        }
    }

    static class b extends k {

        /* renamed from: n  reason: collision with root package name */
        private final m0 f101879n = new j0(256);

        public b(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
            super(z10, i10, i11, i12, i13, i14, i15);
        }

        /* access modifiers changed from: package-private */
        public byte[] a(byte[] bArr, a aVar, byte[] bArr2) {
            if (this.f101859a) {
                bArr2 = h(bArr, aVar, bArr2);
            }
            int i10 = this.f101860b;
            byte[] bArr3 = new byte[i10];
            this.f101879n.update(bArr, 0, bArr.length);
            m0 m0Var = this.f101879n;
            byte[] bArr4 = aVar.f101835a;
            m0Var.update(bArr4, 0, bArr4.length);
            this.f101879n.update(bArr2, 0, bArr2.length);
            this.f101879n.g(bArr3, 0, i10);
            return bArr3;
        }

        /* access modifiers changed from: package-private */
        public byte[] b(byte[] bArr, a aVar, byte[] bArr2, byte[] bArr3) {
            byte[] B = org.bouncycastle.util.a.B(bArr2, bArr3);
            if (this.f101859a) {
                B = h(bArr, aVar, B);
            }
            int i10 = this.f101860b;
            byte[] bArr4 = new byte[i10];
            this.f101879n.update(bArr, 0, bArr.length);
            m0 m0Var = this.f101879n;
            byte[] bArr5 = aVar.f101835a;
            m0Var.update(bArr5, 0, bArr5.length);
            this.f101879n.update(B, 0, B.length);
            this.f101879n.g(bArr4, 0, i10);
            return bArr4;
        }

        /* access modifiers changed from: package-private */
        public d c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
            int i10 = ((this.f101867i * this.f101868j) + 7) / 8;
            int i11 = this.f101869k;
            int i12 = i11 / this.f101866h;
            int i13 = i11 - i12;
            int i14 = (i12 + 7) / 8;
            int i15 = (i13 + 7) / 8;
            int i16 = i10 + i14 + i15;
            byte[] bArr5 = new byte[i16];
            this.f101879n.update(bArr, 0, bArr.length);
            this.f101879n.update(bArr2, 0, bArr2.length);
            this.f101879n.update(bArr3, 0, bArr3.length);
            this.f101879n.update(bArr4, 0, bArr4.length);
            this.f101879n.g(bArr5, 0, i16);
            byte[] bArr6 = new byte[8];
            System.arraycopy(bArr5, i10, bArr6, 8 - i15, i15);
            long d10 = o.d(bArr6, 0) & (-1 >>> (64 - i13));
            byte[] bArr7 = new byte[4];
            System.arraycopy(bArr5, i15 + i10, bArr7, 4 - i14, i14);
            return new d(d10, o.a(bArr7, 0) & (-1 >>> (32 - i12)), org.bouncycastle.util.a.W(bArr5, 0, i10));
        }

        /* access modifiers changed from: package-private */
        public byte[] d(byte[] bArr, a aVar) {
            this.f101879n.update(bArr, 0, bArr.length);
            m0 m0Var = this.f101879n;
            byte[] bArr2 = aVar.f101835a;
            m0Var.update(bArr2, 0, bArr2.length);
            int i10 = this.f101860b;
            byte[] bArr3 = new byte[i10];
            this.f101879n.g(bArr3, 0, i10);
            return bArr3;
        }

        public byte[] e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            this.f101879n.update(bArr, 0, bArr.length);
            this.f101879n.update(bArr2, 0, bArr2.length);
            this.f101879n.update(bArr3, 0, bArr3.length);
            int i10 = this.f101860b;
            byte[] bArr4 = new byte[i10];
            this.f101879n.g(bArr4, 0, i10);
            return bArr4;
        }

        /* access modifiers changed from: package-private */
        public byte[] f(byte[] bArr, a aVar, byte[] bArr2) {
            if (this.f101859a) {
                bArr2 = h(bArr, aVar, bArr2);
            }
            int i10 = this.f101860b;
            byte[] bArr3 = new byte[i10];
            this.f101879n.update(bArr, 0, bArr.length);
            m0 m0Var = this.f101879n;
            byte[] bArr4 = aVar.f101835a;
            m0Var.update(bArr4, 0, bArr4.length);
            this.f101879n.update(bArr2, 0, bArr2.length);
            this.f101879n.g(bArr3, 0, i10);
            return bArr3;
        }

        /* access modifiers changed from: protected */
        public byte[] h(byte[] bArr, a aVar, byte[] bArr2) {
            int length = bArr2.length;
            byte[] bArr3 = new byte[length];
            this.f101879n.update(bArr, 0, bArr.length);
            m0 m0Var = this.f101879n;
            byte[] bArr4 = aVar.f101835a;
            m0Var.update(bArr4, 0, bArr4.length);
            this.f101879n.g(bArr3, 0, length);
            for (int i10 = 0; i10 < bArr2.length; i10++) {
                bArr3[i10] = (byte) (bArr3[i10] ^ bArr2[i10]);
            }
            return bArr3;
        }
    }

    public k(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f101860b = i10;
        if (i11 == 16) {
            this.f101862d = 4;
            this.f101864f = (i10 * 8) / 4;
            if (i10 > 8) {
                if (i10 <= 136) {
                    this.f101865g = 3;
                } else if (i10 <= 256) {
                    this.f101865g = 4;
                } else {
                    throw new IllegalArgumentException("cannot precompute SPX_WOTS_LEN2 for n outside {2, .., 256}");
                }
                this.f101861c = i11;
                this.f101863e = this.f101864f + this.f101865g;
                this.f101859a = z10;
                this.f101866h = i12;
                this.f101867i = i13;
                this.f101868j = i14;
                this.f101869k = i15;
                this.f101870l = i15 / i12;
                this.f101871m = 1 << i13;
            }
        } else if (i11 == 256) {
            this.f101862d = 8;
            this.f101864f = (i10 * 8) / 8;
            if (i10 <= 1) {
                this.f101865g = 1;
                this.f101861c = i11;
                this.f101863e = this.f101864f + this.f101865g;
                this.f101859a = z10;
                this.f101866h = i12;
                this.f101867i = i13;
                this.f101868j = i14;
                this.f101869k = i15;
                this.f101870l = i15 / i12;
                this.f101871m = 1 << i13;
            } else if (i10 > 256) {
                throw new IllegalArgumentException("cannot precompute SPX_WOTS_LEN2 for n outside {2, .., 256}");
            }
        } else {
            throw new IllegalArgumentException("wots_w assumed 16 or 256");
        }
        this.f101865g = 2;
        this.f101861c = i11;
        this.f101863e = this.f101864f + this.f101865g;
        this.f101859a = z10;
        this.f101866h = i12;
        this.f101867i = i13;
        this.f101868j = i14;
        this.f101869k = i15;
        this.f101870l = i15 / i12;
        this.f101871m = 1 << i13;
    }

    protected static byte[] g(byte[] bArr, byte[] bArr2) {
        byte[] p10 = org.bouncycastle.util.a.p(bArr);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            p10[i10] = (byte) (p10[i10] ^ bArr2[i10]);
        }
        return p10;
    }

    /* access modifiers changed from: package-private */
    public abstract byte[] a(byte[] bArr, a aVar, byte[] bArr2);

    /* access modifiers changed from: package-private */
    public abstract byte[] b(byte[] bArr, a aVar, byte[] bArr2, byte[] bArr3);

    /* access modifiers changed from: package-private */
    public abstract d c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    /* access modifiers changed from: package-private */
    public abstract byte[] d(byte[] bArr, a aVar);

    /* access modifiers changed from: package-private */
    public abstract byte[] e(byte[] bArr, byte[] bArr2, byte[] bArr3);

    /* access modifiers changed from: package-private */
    public abstract byte[] f(byte[] bArr, a aVar, byte[] bArr2);
}
