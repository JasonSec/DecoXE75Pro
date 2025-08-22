package org.bouncycastle.cert.selector;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.util.o;

class a {

    /* renamed from: org.bouncycastle.cert.selector.a$a  reason: collision with other inner class name */
    private static abstract class C0616a {

        /* renamed from: d  reason: collision with root package name */
        private static final int f98047d = 64;

        /* renamed from: a  reason: collision with root package name */
        private byte[] f98048a;

        /* renamed from: b  reason: collision with root package name */
        private int f98049b;

        /* renamed from: c  reason: collision with root package name */
        private long f98050c;

        protected C0616a() {
            this.f98048a = new byte[4];
            this.f98049b = 0;
        }

        protected C0616a(C0616a aVar) {
            this.f98048a = new byte[aVar.f98048a.length];
            a(aVar);
        }

        /* access modifiers changed from: protected */
        public void a(C0616a aVar) {
            byte[] bArr = aVar.f98048a;
            System.arraycopy(bArr, 0, this.f98048a, 0, bArr.length);
            this.f98049b = aVar.f98049b;
            this.f98050c = aVar.f98050c;
        }

        public void b() {
            long j10 = this.f98050c << 3;
            byte b10 = Byte.MIN_VALUE;
            while (true) {
                g(b10);
                if (this.f98049b != 0) {
                    b10 = 0;
                } else {
                    d(j10);
                    c();
                    return;
                }
            }
        }

        /* access modifiers changed from: protected */
        public abstract void c();

        /* access modifiers changed from: protected */
        public abstract void d(long j10);

        /* access modifiers changed from: protected */
        public abstract void e(byte[] bArr, int i10);

        public void f() {
            this.f98050c = 0;
            this.f98049b = 0;
            int i10 = 0;
            while (true) {
                byte[] bArr = this.f98048a;
                if (i10 < bArr.length) {
                    bArr[i10] = 0;
                    i10++;
                } else {
                    return;
                }
            }
        }

        public void g(byte b10) {
            byte[] bArr = this.f98048a;
            int i10 = this.f98049b;
            int i11 = i10 + 1;
            this.f98049b = i11;
            bArr[i10] = b10;
            if (i11 == bArr.length) {
                e(bArr, 0);
                this.f98049b = 0;
            }
            this.f98050c++;
        }

        public void h(byte[] bArr, int i10, int i11) {
            while (this.f98049b != 0 && i11 > 0) {
                g(bArr[i10]);
                i10++;
                i11--;
            }
            while (i11 > this.f98048a.length) {
                e(bArr, i10);
                byte[] bArr2 = this.f98048a;
                i10 += bArr2.length;
                i11 -= bArr2.length;
                this.f98050c += (long) bArr2.length;
            }
            while (i11 > 0) {
                g(bArr[i10]);
                i10++;
                i11--;
            }
        }
    }

    private static class b extends C0616a {

        /* renamed from: l  reason: collision with root package name */
        private static final int f98051l = 20;

        /* renamed from: m  reason: collision with root package name */
        private static final int f98052m = 1518500249;

        /* renamed from: n  reason: collision with root package name */
        private static final int f98053n = 1859775393;

        /* renamed from: o  reason: collision with root package name */
        private static final int f98054o = -1894007588;

        /* renamed from: p  reason: collision with root package name */
        private static final int f98055p = -899497514;

        /* renamed from: e  reason: collision with root package name */
        private int f98056e;

        /* renamed from: f  reason: collision with root package name */
        private int f98057f;

        /* renamed from: g  reason: collision with root package name */
        private int f98058g;

        /* renamed from: h  reason: collision with root package name */
        private int f98059h;

        /* renamed from: i  reason: collision with root package name */
        private int f98060i;

        /* renamed from: j  reason: collision with root package name */
        private int[] f98061j = new int[80];

        /* renamed from: k  reason: collision with root package name */
        private int f98062k;

        public b() {
            f();
        }

        private int j(int i10, int i11, int i12) {
            return ((~i10) & i12) | (i11 & i10);
        }

        private int k(int i10, int i11, int i12) {
            return (i10 & i12) | (i10 & i11) | (i11 & i12);
        }

        private int n(int i10, int i11, int i12) {
            return (i10 ^ i11) ^ i12;
        }

        /* access modifiers changed from: protected */
        public void c() {
            for (int i10 = 16; i10 < 80; i10++) {
                int[] iArr = this.f98061j;
                int i11 = ((iArr[i10 - 3] ^ iArr[i10 - 8]) ^ iArr[i10 - 14]) ^ iArr[i10 - 16];
                iArr[i10] = (i11 >>> 31) | (i11 << 1);
            }
            int i12 = this.f98056e;
            int i13 = this.f98057f;
            int i14 = this.f98058g;
            int i15 = this.f98059h;
            int i16 = this.f98060i;
            int i17 = 0;
            int i18 = 0;
            while (i17 < 4) {
                int i19 = i18 + 1;
                int j10 = i16 + ((i12 << 5) | (i12 >>> 27)) + j(i13, i14, i15) + this.f98061j[i18] + f98052m;
                int i20 = (i13 >>> 2) | (i13 << 30);
                int i21 = i19 + 1;
                int j11 = i15 + ((j10 << 5) | (j10 >>> 27)) + j(i12, i20, i14) + this.f98061j[i19] + f98052m;
                int i22 = (i12 >>> 2) | (i12 << 30);
                int i23 = i21 + 1;
                int j12 = i14 + ((j11 << 5) | (j11 >>> 27)) + j(j10, i22, i20) + this.f98061j[i21] + f98052m;
                i16 = (j10 >>> 2) | (j10 << 30);
                int i24 = i23 + 1;
                i13 = i20 + ((j12 << 5) | (j12 >>> 27)) + j(j11, i16, i22) + this.f98061j[i23] + f98052m;
                i15 = (j11 >>> 2) | (j11 << 30);
                i12 = i22 + ((i13 << 5) | (i13 >>> 27)) + j(j12, i15, i16) + this.f98061j[i24] + f98052m;
                i14 = (j12 >>> 2) | (j12 << 30);
                i17++;
                i18 = i24 + 1;
            }
            int i25 = 0;
            while (i25 < 4) {
                int i26 = i18 + 1;
                int n10 = i16 + ((i12 << 5) | (i12 >>> 27)) + n(i13, i14, i15) + this.f98061j[i18] + f98053n;
                int i27 = (i13 >>> 2) | (i13 << 30);
                int i28 = i26 + 1;
                int n11 = i15 + ((n10 << 5) | (n10 >>> 27)) + n(i12, i27, i14) + this.f98061j[i26] + f98053n;
                int i29 = (i12 >>> 2) | (i12 << 30);
                int i30 = i28 + 1;
                int n12 = i14 + ((n11 << 5) | (n11 >>> 27)) + n(n10, i29, i27) + this.f98061j[i28] + f98053n;
                i16 = (n10 >>> 2) | (n10 << 30);
                int i31 = i30 + 1;
                i13 = i27 + ((n12 << 5) | (n12 >>> 27)) + n(n11, i16, i29) + this.f98061j[i30] + f98053n;
                i15 = (n11 >>> 2) | (n11 << 30);
                i12 = i29 + ((i13 << 5) | (i13 >>> 27)) + n(n12, i15, i16) + this.f98061j[i31] + f98053n;
                i14 = (n12 >>> 2) | (n12 << 30);
                i25++;
                i18 = i31 + 1;
            }
            int i32 = 0;
            while (i32 < 4) {
                int i33 = i18 + 1;
                int k10 = i16 + ((i12 << 5) | (i12 >>> 27)) + k(i13, i14, i15) + this.f98061j[i18] + f98054o;
                int i34 = (i13 >>> 2) | (i13 << 30);
                int i35 = i33 + 1;
                int k11 = i15 + ((k10 << 5) | (k10 >>> 27)) + k(i12, i34, i14) + this.f98061j[i33] + f98054o;
                int i36 = (i12 >>> 2) | (i12 << 30);
                int i37 = i35 + 1;
                int k12 = i14 + ((k11 << 5) | (k11 >>> 27)) + k(k10, i36, i34) + this.f98061j[i35] + f98054o;
                i16 = (k10 >>> 2) | (k10 << 30);
                int i38 = i37 + 1;
                i13 = i34 + ((k12 << 5) | (k12 >>> 27)) + k(k11, i16, i36) + this.f98061j[i37] + f98054o;
                i15 = (k11 >>> 2) | (k11 << 30);
                i12 = i36 + ((i13 << 5) | (i13 >>> 27)) + k(k12, i15, i16) + this.f98061j[i38] + f98054o;
                i14 = (k12 >>> 2) | (k12 << 30);
                i32++;
                i18 = i38 + 1;
            }
            int i39 = 0;
            while (i39 <= 3) {
                int i40 = i18 + 1;
                int n13 = i16 + ((i12 << 5) | (i12 >>> 27)) + n(i13, i14, i15) + this.f98061j[i18] + f98055p;
                int i41 = (i13 >>> 2) | (i13 << 30);
                int i42 = i40 + 1;
                int n14 = i15 + ((n13 << 5) | (n13 >>> 27)) + n(i12, i41, i14) + this.f98061j[i40] + f98055p;
                int i43 = (i12 >>> 2) | (i12 << 30);
                int i44 = i42 + 1;
                int n15 = i14 + ((n14 << 5) | (n14 >>> 27)) + n(n13, i43, i41) + this.f98061j[i42] + f98055p;
                i16 = (n13 >>> 2) | (n13 << 30);
                int i45 = i44 + 1;
                i13 = i41 + ((n15 << 5) | (n15 >>> 27)) + n(n14, i16, i43) + this.f98061j[i44] + f98055p;
                i15 = (n14 >>> 2) | (n14 << 30);
                i12 = i43 + ((i13 << 5) | (i13 >>> 27)) + n(n15, i15, i16) + this.f98061j[i45] + f98055p;
                i14 = (n15 >>> 2) | (n15 << 30);
                i39++;
                i18 = i45 + 1;
            }
            this.f98056e += i12;
            this.f98057f += i13;
            this.f98058g += i14;
            this.f98059h += i15;
            this.f98060i += i16;
            this.f98062k = 0;
            for (int i46 = 0; i46 < 16; i46++) {
                this.f98061j[i46] = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void d(long j10) {
            if (this.f98062k > 14) {
                c();
            }
            int[] iArr = this.f98061j;
            iArr[14] = (int) (j10 >>> 32);
            iArr[15] = (int) (j10 & -1);
        }

        /* access modifiers changed from: protected */
        public void e(byte[] bArr, int i10) {
            int i11 = i10 + 1;
            int i12 = i11 + 1;
            int i13 = (bArr[i12 + 1] & 255) | (bArr[i10] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i11] & 255) << 16) | ((bArr[i12] & 255) << 8);
            int[] iArr = this.f98061j;
            int i14 = this.f98062k;
            iArr[i14] = i13;
            int i15 = i14 + 1;
            this.f98062k = i15;
            if (i15 == 16) {
                c();
            }
        }

        public void f() {
            super.f();
            this.f98056e = 1732584193;
            this.f98057f = -271733879;
            this.f98058g = -1732584194;
            this.f98059h = 271733878;
            this.f98060i = -1009589776;
            this.f98062k = 0;
            int i10 = 0;
            while (true) {
                int[] iArr = this.f98061j;
                if (i10 != iArr.length) {
                    iArr[i10] = 0;
                    i10++;
                } else {
                    return;
                }
            }
        }

        public int i(byte[] bArr, int i10) {
            b();
            o.h(this.f98056e, bArr, i10);
            o.h(this.f98057f, bArr, i10 + 4);
            o.h(this.f98058g, bArr, i10 + 8);
            o.h(this.f98059h, bArr, i10 + 12);
            o.h(this.f98060i, bArr, i10 + 16);
            f();
            return 20;
        }

        public String l() {
            return "SHA-1";
        }

        public int m() {
            return 20;
        }
    }

    a() {
    }

    static byte[] a(c1 c1Var) {
        b bVar = new b();
        byte[] bArr = new byte[bVar.m()];
        try {
            byte[] G = c1Var.G(j.f96487a);
            bVar.h(G, 0, G.length);
            bVar.i(bArr, 0);
            return bArr;
        } catch (IOException unused) {
            return new byte[0];
        }
    }
}
