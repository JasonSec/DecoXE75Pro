package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class d0 extends l implements g {

    /* renamed from: o  reason: collision with root package name */
    private static final int f34295o = 28;

    /* renamed from: p  reason: collision with root package name */
    static final int[] f34296p = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* renamed from: e  reason: collision with root package name */
    private int f34297e;

    /* renamed from: f  reason: collision with root package name */
    private int f34298f;

    /* renamed from: g  reason: collision with root package name */
    private int f34299g;

    /* renamed from: h  reason: collision with root package name */
    private int f34300h;

    /* renamed from: i  reason: collision with root package name */
    private int f34301i;

    /* renamed from: j  reason: collision with root package name */
    private int f34302j;

    /* renamed from: k  reason: collision with root package name */
    private int f34303k;

    /* renamed from: l  reason: collision with root package name */
    private int f34304l;

    /* renamed from: m  reason: collision with root package name */
    private int[] f34305m = new int[64];

    /* renamed from: n  reason: collision with root package name */
    private int f34306n;

    public d0() {
        reset();
    }

    public d0(d0 d0Var) {
        super((l) d0Var);
        u(d0Var);
    }

    public d0(byte[] bArr) {
        super(bArr);
        this.f34297e = o.a(bArr, 16);
        this.f34298f = o.a(bArr, 20);
        this.f34299g = o.a(bArr, 24);
        this.f34300h = o.a(bArr, 28);
        this.f34301i = o.a(bArr, 32);
        this.f34302j = o.a(bArr, 36);
        this.f34303k = o.a(bArr, 40);
        this.f34304l = o.a(bArr, 44);
        this.f34306n = o.a(bArr, 48);
        for (int i10 = 0; i10 != this.f34306n; i10++) {
            this.f34305m[i10] = o.a(bArr, (i10 * 4) + 52);
        }
    }

    private int o(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    private int p(int i10, int i11, int i12) {
        return ((i10 & i12) ^ (i10 & i11)) ^ (i11 & i12);
    }

    private int q(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    private int r(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    private int s(int i10) {
        return (i10 >>> 3) ^ (((i10 >>> 7) | (i10 << 25)) ^ ((i10 >>> 18) | (i10 << 14)));
    }

    private int t(int i10) {
        return (i10 >>> 10) ^ (((i10 >>> 17) | (i10 << 15)) ^ ((i10 >>> 19) | (i10 << 13)));
    }

    private void u(d0 d0Var) {
        super.c(d0Var);
        this.f34297e = d0Var.f34297e;
        this.f34298f = d0Var.f34298f;
        this.f34299g = d0Var.f34299g;
        this.f34300h = d0Var.f34300h;
        this.f34301i = d0Var.f34301i;
        this.f34302j = d0Var.f34302j;
        this.f34303k = d0Var.f34303k;
        this.f34304l = d0Var.f34304l;
        int[] iArr = d0Var.f34305m;
        System.arraycopy(iArr, 0, this.f34305m, 0, iArr.length);
        this.f34306n = d0Var.f34306n;
    }

    public byte[] a() {
        byte[] bArr = new byte[((this.f34306n * 4) + 52)];
        super.k(bArr);
        o.h(this.f34297e, bArr, 16);
        o.h(this.f34298f, bArr, 20);
        o.h(this.f34299g, bArr, 24);
        o.h(this.f34300h, bArr, 28);
        o.h(this.f34301i, bArr, 32);
        o.h(this.f34302j, bArr, 36);
        o.h(this.f34303k, bArr, 40);
        o.h(this.f34304l, bArr, 44);
        o.h(this.f34306n, bArr, 48);
        for (int i10 = 0; i10 != this.f34306n; i10++) {
            o.h(this.f34305m[i10], bArr, (i10 * 4) + 52);
        }
        return bArr;
    }

    public String b() {
        return "SHA-224";
    }

    public m copy() {
        return new d0(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        j();
        o.h(this.f34297e, bArr, i10);
        o.h(this.f34298f, bArr, i10 + 4);
        o.h(this.f34299g, bArr, i10 + 8);
        o.h(this.f34300h, bArr, i10 + 12);
        o.h(this.f34301i, bArr, i10 + 16);
        o.h(this.f34302j, bArr, i10 + 20);
        o.h(this.f34303k, bArr, i10 + 24);
        reset();
        return 28;
    }

    public int e() {
        return 28;
    }

    public void i(m mVar) {
        u((d0) mVar);
    }

    /* access modifiers changed from: protected */
    public void l() {
        for (int i10 = 16; i10 <= 63; i10++) {
            int[] iArr = this.f34305m;
            int t10 = t(iArr[i10 - 2]);
            int[] iArr2 = this.f34305m;
            iArr[i10] = t10 + iArr2[i10 - 7] + s(iArr2[i10 - 15]) + this.f34305m[i10 - 16];
        }
        int i11 = this.f34297e;
        int i12 = this.f34298f;
        int i13 = this.f34299g;
        int i14 = this.f34300h;
        int i15 = this.f34301i;
        int i16 = this.f34302j;
        int i17 = this.f34303k;
        int i18 = this.f34304l;
        int i19 = 0;
        for (int i20 = 0; i20 < 8; i20++) {
            int r10 = r(i15) + o(i15, i16, i17);
            int[] iArr3 = f34296p;
            int i21 = i18 + r10 + iArr3[i19] + this.f34305m[i19];
            int i22 = i14 + i21;
            int q10 = i21 + q(i11) + p(i11, i12, i13);
            int i23 = i19 + 1;
            int r11 = i17 + r(i22) + o(i22, i15, i16) + iArr3[i23] + this.f34305m[i23];
            int i24 = i13 + r11;
            int q11 = r11 + q(q10) + p(q10, i11, i12);
            int i25 = i23 + 1;
            int r12 = i16 + r(i24) + o(i24, i22, i15) + iArr3[i25] + this.f34305m[i25];
            int i26 = i12 + r12;
            int q12 = r12 + q(q11) + p(q11, q10, i11);
            int i27 = i25 + 1;
            int r13 = i15 + r(i26) + o(i26, i24, i22) + iArr3[i27] + this.f34305m[i27];
            int i28 = i11 + r13;
            int q13 = r13 + q(q12) + p(q12, q11, q10);
            int i29 = i27 + 1;
            int r14 = i22 + r(i28) + o(i28, i26, i24) + iArr3[i29] + this.f34305m[i29];
            i18 = q10 + r14;
            i14 = r14 + q(q13) + p(q13, q12, q11);
            int i30 = i29 + 1;
            int r15 = i24 + r(i18) + o(i18, i28, i26) + iArr3[i30] + this.f34305m[i30];
            i17 = q11 + r15;
            i13 = r15 + q(i14) + p(i14, q13, q12);
            int i31 = i30 + 1;
            int r16 = i26 + r(i17) + o(i17, i18, i28) + iArr3[i31] + this.f34305m[i31];
            i16 = q12 + r16;
            i12 = r16 + q(i13) + p(i13, i14, q13);
            int i32 = i31 + 1;
            int r17 = i28 + r(i16) + o(i16, i17, i18) + iArr3[i32] + this.f34305m[i32];
            i15 = q13 + r17;
            i11 = r17 + q(i12) + p(i12, i13, i14);
            i19 = i32 + 1;
        }
        this.f34297e += i11;
        this.f34298f += i12;
        this.f34299g += i13;
        this.f34300h += i14;
        this.f34301i += i15;
        this.f34302j += i16;
        this.f34303k += i17;
        this.f34304l += i18;
        this.f34306n = 0;
        for (int i33 = 0; i33 < 16; i33++) {
            this.f34305m[i33] = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void m(long j10) {
        if (this.f34306n > 14) {
            l();
        }
        int[] iArr = this.f34305m;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) (j10 & -1);
    }

    /* access modifiers changed from: protected */
    public void n(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        int i13 = (bArr[i12 + 1] & 255) | (bArr[i10] << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i11] & 255) << 16) | ((bArr[i12] & 255) << 8);
        int[] iArr = this.f34305m;
        int i14 = this.f34306n;
        iArr[i14] = i13;
        int i15 = i14 + 1;
        this.f34306n = i15;
        if (i15 == 16) {
            l();
        }
    }

    public void reset() {
        super.reset();
        this.f34297e = -1056596264;
        this.f34298f = 914150663;
        this.f34299g = 812702999;
        this.f34300h = -150054599;
        this.f34301i = -4191439;
        this.f34302j = 1750603025;
        this.f34303k = 1694076839;
        this.f34304l = -1090891868;
        this.f34306n = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f34305m;
            if (i10 != iArr.length) {
                iArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }
}
