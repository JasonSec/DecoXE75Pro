package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class e0 extends l implements g {

    /* renamed from: o  reason: collision with root package name */
    private static final int f34309o = 32;

    /* renamed from: p  reason: collision with root package name */
    static final int[] f34310p = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* renamed from: e  reason: collision with root package name */
    private int f34311e;

    /* renamed from: f  reason: collision with root package name */
    private int f34312f;

    /* renamed from: g  reason: collision with root package name */
    private int f34313g;

    /* renamed from: h  reason: collision with root package name */
    private int f34314h;

    /* renamed from: i  reason: collision with root package name */
    private int f34315i;

    /* renamed from: j  reason: collision with root package name */
    private int f34316j;

    /* renamed from: k  reason: collision with root package name */
    private int f34317k;

    /* renamed from: l  reason: collision with root package name */
    private int f34318l;

    /* renamed from: m  reason: collision with root package name */
    private int[] f34319m = new int[64];

    /* renamed from: n  reason: collision with root package name */
    private int f34320n;

    public e0() {
        reset();
    }

    public e0(e0 e0Var) {
        super((l) e0Var);
        u(e0Var);
    }

    public e0(byte[] bArr) {
        super(bArr);
        this.f34311e = o.a(bArr, 16);
        this.f34312f = o.a(bArr, 20);
        this.f34313g = o.a(bArr, 24);
        this.f34314h = o.a(bArr, 28);
        this.f34315i = o.a(bArr, 32);
        this.f34316j = o.a(bArr, 36);
        this.f34317k = o.a(bArr, 40);
        this.f34318l = o.a(bArr, 44);
        this.f34320n = o.a(bArr, 48);
        for (int i10 = 0; i10 != this.f34320n; i10++) {
            this.f34319m[i10] = o.a(bArr, (i10 * 4) + 52);
        }
    }

    private static int o(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    private static int p(int i10, int i11, int i12) {
        return ((i10 ^ i11) & i12) | (i10 & i11);
    }

    private static int q(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    private static int r(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    private static int s(int i10) {
        return (i10 >>> 3) ^ (((i10 >>> 7) | (i10 << 25)) ^ ((i10 >>> 18) | (i10 << 14)));
    }

    private static int t(int i10) {
        return (i10 >>> 10) ^ (((i10 >>> 17) | (i10 << 15)) ^ ((i10 >>> 19) | (i10 << 13)));
    }

    private void u(e0 e0Var) {
        super.c(e0Var);
        this.f34311e = e0Var.f34311e;
        this.f34312f = e0Var.f34312f;
        this.f34313g = e0Var.f34313g;
        this.f34314h = e0Var.f34314h;
        this.f34315i = e0Var.f34315i;
        this.f34316j = e0Var.f34316j;
        this.f34317k = e0Var.f34317k;
        this.f34318l = e0Var.f34318l;
        int[] iArr = e0Var.f34319m;
        System.arraycopy(iArr, 0, this.f34319m, 0, iArr.length);
        this.f34320n = e0Var.f34320n;
    }

    public byte[] a() {
        byte[] bArr = new byte[((this.f34320n * 4) + 52)];
        super.k(bArr);
        o.h(this.f34311e, bArr, 16);
        o.h(this.f34312f, bArr, 20);
        o.h(this.f34313g, bArr, 24);
        o.h(this.f34314h, bArr, 28);
        o.h(this.f34315i, bArr, 32);
        o.h(this.f34316j, bArr, 36);
        o.h(this.f34317k, bArr, 40);
        o.h(this.f34318l, bArr, 44);
        o.h(this.f34320n, bArr, 48);
        for (int i10 = 0; i10 != this.f34320n; i10++) {
            o.h(this.f34319m[i10], bArr, (i10 * 4) + 52);
        }
        return bArr;
    }

    public String b() {
        return "SHA-256";
    }

    public m copy() {
        return new e0(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        j();
        o.h(this.f34311e, bArr, i10);
        o.h(this.f34312f, bArr, i10 + 4);
        o.h(this.f34313g, bArr, i10 + 8);
        o.h(this.f34314h, bArr, i10 + 12);
        o.h(this.f34315i, bArr, i10 + 16);
        o.h(this.f34316j, bArr, i10 + 20);
        o.h(this.f34317k, bArr, i10 + 24);
        o.h(this.f34318l, bArr, i10 + 28);
        reset();
        return 32;
    }

    public int e() {
        return 32;
    }

    public void i(m mVar) {
        u((e0) mVar);
    }

    /* access modifiers changed from: protected */
    public void l() {
        for (int i10 = 16; i10 <= 63; i10++) {
            int[] iArr = this.f34319m;
            int t10 = t(iArr[i10 - 2]);
            int[] iArr2 = this.f34319m;
            iArr[i10] = t10 + iArr2[i10 - 7] + s(iArr2[i10 - 15]) + this.f34319m[i10 - 16];
        }
        int i11 = this.f34311e;
        int i12 = this.f34312f;
        int i13 = this.f34313g;
        int i14 = this.f34314h;
        int i15 = this.f34315i;
        int i16 = this.f34316j;
        int i17 = this.f34317k;
        int i18 = this.f34318l;
        int i19 = 0;
        for (int i20 = 0; i20 < 8; i20++) {
            int r10 = r(i15) + o(i15, i16, i17);
            int[] iArr3 = f34310p;
            int i21 = i18 + r10 + iArr3[i19] + this.f34319m[i19];
            int i22 = i14 + i21;
            int q10 = i21 + q(i11) + p(i11, i12, i13);
            int i23 = i19 + 1;
            int r11 = i17 + r(i22) + o(i22, i15, i16) + iArr3[i23] + this.f34319m[i23];
            int i24 = i13 + r11;
            int q11 = r11 + q(q10) + p(q10, i11, i12);
            int i25 = i23 + 1;
            int r12 = i16 + r(i24) + o(i24, i22, i15) + iArr3[i25] + this.f34319m[i25];
            int i26 = i12 + r12;
            int q12 = r12 + q(q11) + p(q11, q10, i11);
            int i27 = i25 + 1;
            int r13 = i15 + r(i26) + o(i26, i24, i22) + iArr3[i27] + this.f34319m[i27];
            int i28 = i11 + r13;
            int q13 = r13 + q(q12) + p(q12, q11, q10);
            int i29 = i27 + 1;
            int r14 = i22 + r(i28) + o(i28, i26, i24) + iArr3[i29] + this.f34319m[i29];
            i18 = q10 + r14;
            i14 = r14 + q(q13) + p(q13, q12, q11);
            int i30 = i29 + 1;
            int r15 = i24 + r(i18) + o(i18, i28, i26) + iArr3[i30] + this.f34319m[i30];
            i17 = q11 + r15;
            i13 = r15 + q(i14) + p(i14, q13, q12);
            int i31 = i30 + 1;
            int r16 = i26 + r(i17) + o(i17, i18, i28) + iArr3[i31] + this.f34319m[i31];
            i16 = q12 + r16;
            i12 = r16 + q(i13) + p(i13, i14, q13);
            int i32 = i31 + 1;
            int r17 = i28 + r(i16) + o(i16, i17, i18) + iArr3[i32] + this.f34319m[i32];
            i15 = q13 + r17;
            i11 = r17 + q(i12) + p(i12, i13, i14);
            i19 = i32 + 1;
        }
        this.f34311e += i11;
        this.f34312f += i12;
        this.f34313g += i13;
        this.f34314h += i14;
        this.f34315i += i15;
        this.f34316j += i16;
        this.f34317k += i17;
        this.f34318l += i18;
        this.f34320n = 0;
        for (int i33 = 0; i33 < 16; i33++) {
            this.f34319m[i33] = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void m(long j10) {
        if (this.f34320n > 14) {
            l();
        }
        int[] iArr = this.f34319m;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) (j10 & -1);
    }

    /* access modifiers changed from: protected */
    public void n(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = (bArr[i12 + 1] & 255) | (bArr[i10] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i11] & 255) << 16) | ((bArr[i12] & 255) << 8);
        int[] iArr = this.f34319m;
        int i14 = this.f34320n;
        iArr[i14] = i13;
        int i15 = i14 + 1;
        this.f34320n = i15;
        if (i15 == 16) {
            l();
        }
    }

    public void reset() {
        super.reset();
        this.f34311e = 1779033703;
        this.f34312f = -1150833019;
        this.f34313g = 1013904242;
        this.f34314h = -1521486534;
        this.f34315i = 1359893119;
        this.f34316j = -1694144372;
        this.f34317k = 528734635;
        this.f34318l = 1541459225;
        this.f34320n = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f34319m;
            if (i10 != iArr.length) {
                iArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }
}
