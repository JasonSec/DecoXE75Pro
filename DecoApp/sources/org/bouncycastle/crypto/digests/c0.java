package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class c0 extends l implements g {

    /* renamed from: l  reason: collision with root package name */
    private static final int f34257l = 20;

    /* renamed from: m  reason: collision with root package name */
    private static final int f34258m = 1518500249;

    /* renamed from: n  reason: collision with root package name */
    private static final int f34259n = 1859775393;

    /* renamed from: o  reason: collision with root package name */
    private static final int f34260o = -1894007588;

    /* renamed from: p  reason: collision with root package name */
    private static final int f34261p = -899497514;

    /* renamed from: e  reason: collision with root package name */
    private int f34262e;

    /* renamed from: f  reason: collision with root package name */
    private int f34263f;

    /* renamed from: g  reason: collision with root package name */
    private int f34264g;

    /* renamed from: h  reason: collision with root package name */
    private int f34265h;

    /* renamed from: i  reason: collision with root package name */
    private int f34266i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f34267j = new int[80];

    /* renamed from: k  reason: collision with root package name */
    private int f34268k;

    public c0() {
        reset();
    }

    public c0(c0 c0Var) {
        super((l) c0Var);
        o(c0Var);
    }

    public c0(byte[] bArr) {
        super(bArr);
        this.f34262e = o.a(bArr, 16);
        this.f34263f = o.a(bArr, 20);
        this.f34264g = o.a(bArr, 24);
        this.f34265h = o.a(bArr, 28);
        this.f34266i = o.a(bArr, 32);
        this.f34268k = o.a(bArr, 36);
        for (int i10 = 0; i10 != this.f34268k; i10++) {
            this.f34267j[i10] = o.a(bArr, (i10 * 4) + 40);
        }
    }

    private void o(c0 c0Var) {
        this.f34262e = c0Var.f34262e;
        this.f34263f = c0Var.f34263f;
        this.f34264g = c0Var.f34264g;
        this.f34265h = c0Var.f34265h;
        this.f34266i = c0Var.f34266i;
        int[] iArr = c0Var.f34267j;
        System.arraycopy(iArr, 0, this.f34267j, 0, iArr.length);
        this.f34268k = c0Var.f34268k;
    }

    private int p(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    private int q(int i10, int i11, int i12) {
        return (i10 & i12) | (i10 & i11) | (i11 & i12);
    }

    private int r(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    public byte[] a() {
        byte[] bArr = new byte[((this.f34268k * 4) + 40)];
        super.k(bArr);
        o.h(this.f34262e, bArr, 16);
        o.h(this.f34263f, bArr, 20);
        o.h(this.f34264g, bArr, 24);
        o.h(this.f34265h, bArr, 28);
        o.h(this.f34266i, bArr, 32);
        o.h(this.f34268k, bArr, 36);
        for (int i10 = 0; i10 != this.f34268k; i10++) {
            o.h(this.f34267j[i10], bArr, (i10 * 4) + 40);
        }
        return bArr;
    }

    public String b() {
        return "SHA-1";
    }

    public m copy() {
        return new c0(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        j();
        o.h(this.f34262e, bArr, i10);
        o.h(this.f34263f, bArr, i10 + 4);
        o.h(this.f34264g, bArr, i10 + 8);
        o.h(this.f34265h, bArr, i10 + 12);
        o.h(this.f34266i, bArr, i10 + 16);
        reset();
        return 20;
    }

    public int e() {
        return 20;
    }

    public void i(m mVar) {
        c0 c0Var = (c0) mVar;
        super.c(c0Var);
        o(c0Var);
    }

    /* access modifiers changed from: protected */
    public void l() {
        for (int i10 = 16; i10 < 80; i10++) {
            int[] iArr = this.f34267j;
            int i11 = ((iArr[i10 - 3] ^ iArr[i10 - 8]) ^ iArr[i10 - 14]) ^ iArr[i10 - 16];
            iArr[i10] = (i11 >>> 31) | (i11 << 1);
        }
        int i12 = this.f34262e;
        int i13 = this.f34263f;
        int i14 = this.f34264g;
        int i15 = this.f34265h;
        int i16 = this.f34266i;
        int i17 = 0;
        int i18 = 0;
        while (i17 < 4) {
            int i19 = i18 + 1;
            int p10 = i16 + ((i12 << 5) | (i12 >>> 27)) + p(i13, i14, i15) + this.f34267j[i18] + f34258m;
            int i20 = (i13 >>> 2) | (i13 << 30);
            int i21 = i19 + 1;
            int p11 = i15 + ((p10 << 5) | (p10 >>> 27)) + p(i12, i20, i14) + this.f34267j[i19] + f34258m;
            int i22 = (i12 >>> 2) | (i12 << 30);
            int i23 = i21 + 1;
            int p12 = i14 + ((p11 << 5) | (p11 >>> 27)) + p(p10, i22, i20) + this.f34267j[i21] + f34258m;
            i16 = (p10 >>> 2) | (p10 << 30);
            int i24 = i23 + 1;
            i13 = i20 + ((p12 << 5) | (p12 >>> 27)) + p(p11, i16, i22) + this.f34267j[i23] + f34258m;
            i15 = (p11 >>> 2) | (p11 << 30);
            i12 = i22 + ((i13 << 5) | (i13 >>> 27)) + p(p12, i15, i16) + this.f34267j[i24] + f34258m;
            i14 = (p12 >>> 2) | (p12 << 30);
            i17++;
            i18 = i24 + 1;
        }
        int i25 = 0;
        while (i25 < 4) {
            int i26 = i18 + 1;
            int r10 = i16 + ((i12 << 5) | (i12 >>> 27)) + r(i13, i14, i15) + this.f34267j[i18] + f34259n;
            int i27 = (i13 >>> 2) | (i13 << 30);
            int i28 = i26 + 1;
            int r11 = i15 + ((r10 << 5) | (r10 >>> 27)) + r(i12, i27, i14) + this.f34267j[i26] + f34259n;
            int i29 = (i12 >>> 2) | (i12 << 30);
            int i30 = i28 + 1;
            int r12 = i14 + ((r11 << 5) | (r11 >>> 27)) + r(r10, i29, i27) + this.f34267j[i28] + f34259n;
            i16 = (r10 >>> 2) | (r10 << 30);
            int i31 = i30 + 1;
            i13 = i27 + ((r12 << 5) | (r12 >>> 27)) + r(r11, i16, i29) + this.f34267j[i30] + f34259n;
            i15 = (r11 >>> 2) | (r11 << 30);
            i12 = i29 + ((i13 << 5) | (i13 >>> 27)) + r(r12, i15, i16) + this.f34267j[i31] + f34259n;
            i14 = (r12 >>> 2) | (r12 << 30);
            i25++;
            i18 = i31 + 1;
        }
        int i32 = 0;
        while (i32 < 4) {
            int i33 = i18 + 1;
            int q10 = i16 + ((i12 << 5) | (i12 >>> 27)) + q(i13, i14, i15) + this.f34267j[i18] + f34260o;
            int i34 = (i13 >>> 2) | (i13 << 30);
            int i35 = i33 + 1;
            int q11 = i15 + ((q10 << 5) | (q10 >>> 27)) + q(i12, i34, i14) + this.f34267j[i33] + f34260o;
            int i36 = (i12 >>> 2) | (i12 << 30);
            int i37 = i35 + 1;
            int q12 = i14 + ((q11 << 5) | (q11 >>> 27)) + q(q10, i36, i34) + this.f34267j[i35] + f34260o;
            i16 = (q10 >>> 2) | (q10 << 30);
            int i38 = i37 + 1;
            i13 = i34 + ((q12 << 5) | (q12 >>> 27)) + q(q11, i16, i36) + this.f34267j[i37] + f34260o;
            i15 = (q11 >>> 2) | (q11 << 30);
            i12 = i36 + ((i13 << 5) | (i13 >>> 27)) + q(q12, i15, i16) + this.f34267j[i38] + f34260o;
            i14 = (q12 >>> 2) | (q12 << 30);
            i32++;
            i18 = i38 + 1;
        }
        int i39 = 0;
        while (i39 <= 3) {
            int i40 = i18 + 1;
            int r13 = i16 + ((i12 << 5) | (i12 >>> 27)) + r(i13, i14, i15) + this.f34267j[i18] + f34261p;
            int i41 = (i13 >>> 2) | (i13 << 30);
            int i42 = i40 + 1;
            int r14 = i15 + ((r13 << 5) | (r13 >>> 27)) + r(i12, i41, i14) + this.f34267j[i40] + f34261p;
            int i43 = (i12 >>> 2) | (i12 << 30);
            int i44 = i42 + 1;
            int r15 = i14 + ((r14 << 5) | (r14 >>> 27)) + r(r13, i43, i41) + this.f34267j[i42] + f34261p;
            i16 = (r13 >>> 2) | (r13 << 30);
            int i45 = i44 + 1;
            i13 = i41 + ((r15 << 5) | (r15 >>> 27)) + r(r14, i16, i43) + this.f34267j[i44] + f34261p;
            i15 = (r14 >>> 2) | (r14 << 30);
            i12 = i43 + ((i13 << 5) | (i13 >>> 27)) + r(r15, i15, i16) + this.f34267j[i45] + f34261p;
            i14 = (r15 >>> 2) | (r15 << 30);
            i39++;
            i18 = i45 + 1;
        }
        this.f34262e += i12;
        this.f34263f += i13;
        this.f34264g += i14;
        this.f34265h += i15;
        this.f34266i += i16;
        this.f34268k = 0;
        for (int i46 = 0; i46 < 16; i46++) {
            this.f34267j[i46] = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void m(long j10) {
        if (this.f34268k > 14) {
            l();
        }
        int[] iArr = this.f34267j;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    /* access modifiers changed from: protected */
    public void n(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = (bArr[i12 + 1] & 255) | (bArr[i10] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i11] & 255) << 16) | ((bArr[i12] & 255) << 8);
        int[] iArr = this.f34267j;
        int i14 = this.f34268k;
        iArr[i14] = i13;
        int i15 = i14 + 1;
        this.f34268k = i15;
        if (i15 == 16) {
            l();
        }
    }

    public void reset() {
        super.reset();
        this.f34262e = 1732584193;
        this.f34263f = -271733879;
        this.f34264g = -1732584194;
        this.f34265h = 271733878;
        this.f34266i = -1009589776;
        this.f34268k = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f34267j;
            if (i10 != iArr.length) {
                iArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }
}
