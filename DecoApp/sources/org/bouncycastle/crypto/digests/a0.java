package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.util.m;

public class a0 extends l {

    /* renamed from: o  reason: collision with root package name */
    private static final int f34200o = 32;

    /* renamed from: e  reason: collision with root package name */
    private int f34201e;

    /* renamed from: f  reason: collision with root package name */
    private int f34202f;

    /* renamed from: g  reason: collision with root package name */
    private int f34203g;

    /* renamed from: h  reason: collision with root package name */
    private int f34204h;

    /* renamed from: i  reason: collision with root package name */
    private int f34205i;

    /* renamed from: j  reason: collision with root package name */
    private int f34206j;

    /* renamed from: k  reason: collision with root package name */
    private int f34207k;

    /* renamed from: l  reason: collision with root package name */
    private int f34208l;

    /* renamed from: m  reason: collision with root package name */
    private int[] f34209m = new int[16];

    /* renamed from: n  reason: collision with root package name */
    private int f34210n;

    public a0() {
        reset();
    }

    public a0(a0 a0Var) {
        super((l) a0Var);
        x(a0Var);
    }

    private int A(int i10, int i11, int i12) {
        return (i10 | (~i11)) ^ i12;
    }

    private int B(int i10, int i11, int i12) {
        return (i10 & i12) | (i11 & (~i12));
    }

    private void C(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    private int o(int i10, int i11, int i12, int i13, int i14, int i15) {
        return w(i10 + y(i11, i12, i13) + i14, i15);
    }

    private int p(int i10, int i11, int i12, int i13, int i14, int i15) {
        return w(i10 + z(i11, i12, i13) + i14 + 1518500249, i15);
    }

    private int q(int i10, int i11, int i12, int i13, int i14, int i15) {
        return w(i10 + A(i11, i12, i13) + i14 + 1859775393, i15);
    }

    private int r(int i10, int i11, int i12, int i13, int i14, int i15) {
        return w(((i10 + B(i11, i12, i13)) + i14) - 1894007588, i15);
    }

    private int s(int i10, int i11, int i12, int i13, int i14, int i15) {
        return w(i10 + y(i11, i12, i13) + i14, i15);
    }

    private int t(int i10, int i11, int i12, int i13, int i14, int i15) {
        return w(i10 + z(i11, i12, i13) + i14 + 1836072691, i15);
    }

    private int u(int i10, int i11, int i12, int i13, int i14, int i15) {
        return w(i10 + A(i11, i12, i13) + i14 + 1548603684, i15);
    }

    private int v(int i10, int i11, int i12, int i13, int i14, int i15) {
        return w(i10 + B(i11, i12, i13) + i14 + 1352829926, i15);
    }

    private int w(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private void x(a0 a0Var) {
        super.c(a0Var);
        this.f34201e = a0Var.f34201e;
        this.f34202f = a0Var.f34202f;
        this.f34203g = a0Var.f34203g;
        this.f34204h = a0Var.f34204h;
        this.f34205i = a0Var.f34205i;
        this.f34206j = a0Var.f34206j;
        this.f34207k = a0Var.f34207k;
        this.f34208l = a0Var.f34208l;
        int[] iArr = a0Var.f34209m;
        System.arraycopy(iArr, 0, this.f34209m, 0, iArr.length);
        this.f34210n = a0Var.f34210n;
    }

    private int y(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    private int z(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    public String b() {
        return "RIPEMD256";
    }

    public m copy() {
        return new a0(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        j();
        C(this.f34201e, bArr, i10);
        C(this.f34202f, bArr, i10 + 4);
        C(this.f34203g, bArr, i10 + 8);
        C(this.f34204h, bArr, i10 + 12);
        C(this.f34205i, bArr, i10 + 16);
        C(this.f34206j, bArr, i10 + 20);
        C(this.f34207k, bArr, i10 + 24);
        C(this.f34208l, bArr, i10 + 28);
        reset();
        return 32;
    }

    public int e() {
        return 32;
    }

    public void i(m mVar) {
        x((a0) mVar);
    }

    /* access modifiers changed from: protected */
    public void l() {
        int i10 = this.f34201e;
        int i11 = this.f34202f;
        int i12 = this.f34203g;
        int i13 = this.f34204h;
        int i14 = this.f34205i;
        int i15 = this.f34206j;
        int i16 = this.f34207k;
        int i17 = this.f34208l;
        int o10 = o(i10, i11, i12, i13, this.f34209m[0], 11);
        int o11 = o(i13, o10, i11, i12, this.f34209m[1], 14);
        int o12 = o(i12, o11, o10, i11, this.f34209m[2], 15);
        int o13 = o(i11, o12, o11, o10, this.f34209m[3], 12);
        int o14 = o(o10, o13, o12, o11, this.f34209m[4], 5);
        int o15 = o(o11, o14, o13, o12, this.f34209m[5], 8);
        int o16 = o(o12, o15, o14, o13, this.f34209m[6], 7);
        int o17 = o(o13, o16, o15, o14, this.f34209m[7], 9);
        int o18 = o(o14, o17, o16, o15, this.f34209m[8], 11);
        int o19 = o(o15, o18, o17, o16, this.f34209m[9], 13);
        int o20 = o(o16, o19, o18, o17, this.f34209m[10], 14);
        int o21 = o(o17, o20, o19, o18, this.f34209m[11], 15);
        int o22 = o(o18, o21, o20, o19, this.f34209m[12], 6);
        int o23 = o(o19, o22, o21, o20, this.f34209m[13], 7);
        int o24 = o(o20, o23, o22, o21, this.f34209m[14], 9);
        int o25 = o(o21, o24, o23, o22, this.f34209m[15], 8);
        int v10 = v(i14, i15, i16, i17, this.f34209m[5], 8);
        int v11 = v(i17, v10, i15, i16, this.f34209m[14], 9);
        int v12 = v(i16, v11, v10, i15, this.f34209m[7], 9);
        int v13 = v(i15, v12, v11, v10, this.f34209m[0], 11);
        int v14 = v(v10, v13, v12, v11, this.f34209m[9], 13);
        int v15 = v(v11, v14, v13, v12, this.f34209m[2], 15);
        int v16 = v(v12, v15, v14, v13, this.f34209m[11], 15);
        int v17 = v(v13, v16, v15, v14, this.f34209m[4], 5);
        int v18 = v(v14, v17, v16, v15, this.f34209m[13], 7);
        int v19 = v(v15, v18, v17, v16, this.f34209m[6], 7);
        int v20 = v(v16, v19, v18, v17, this.f34209m[15], 8);
        int v21 = v(v17, v20, v19, v18, this.f34209m[8], 11);
        int v22 = v(v18, v21, v20, v19, this.f34209m[1], 14);
        int v23 = v(v19, v22, v21, v20, this.f34209m[10], 14);
        int v24 = v(v20, v23, v22, v21, this.f34209m[3], 12);
        int v25 = v(v21, v24, v23, v22, this.f34209m[12], 6);
        int p10 = p(v22, o25, o24, o23, this.f34209m[7], 7);
        int p11 = p(o23, p10, o25, o24, this.f34209m[4], 6);
        int p12 = p(o24, p11, p10, o25, this.f34209m[13], 8);
        int p13 = p(o25, p12, p11, p10, this.f34209m[1], 13);
        int p14 = p(p10, p13, p12, p11, this.f34209m[10], 11);
        int p15 = p(p11, p14, p13, p12, this.f34209m[6], 9);
        int p16 = p(p12, p15, p14, p13, this.f34209m[15], 7);
        int p17 = p(p13, p16, p15, p14, this.f34209m[3], 15);
        int p18 = p(p14, p17, p16, p15, this.f34209m[12], 7);
        int p19 = p(p15, p18, p17, p16, this.f34209m[0], 12);
        int p20 = p(p16, p19, p18, p17, this.f34209m[9], 15);
        int p21 = p(p17, p20, p19, p18, this.f34209m[5], 9);
        int p22 = p(p18, p21, p20, p19, this.f34209m[2], 11);
        int p23 = p(p19, p22, p21, p20, this.f34209m[14], 7);
        int p24 = p(p20, p23, p22, p21, this.f34209m[11], 13);
        int p25 = p(p21, p24, p23, p22, this.f34209m[8], 12);
        int u10 = u(o22, v25, v24, v23, this.f34209m[6], 9);
        int u11 = u(v23, u10, v25, v24, this.f34209m[11], 13);
        int u12 = u(v24, u11, u10, v25, this.f34209m[3], 15);
        int u13 = u(v25, u12, u11, u10, this.f34209m[7], 7);
        int u14 = u(u10, u13, u12, u11, this.f34209m[0], 12);
        int u15 = u(u11, u14, u13, u12, this.f34209m[13], 8);
        int u16 = u(u12, u15, u14, u13, this.f34209m[5], 9);
        int u17 = u(u13, u16, u15, u14, this.f34209m[10], 11);
        int u18 = u(u14, u17, u16, u15, this.f34209m[14], 7);
        int u19 = u(u15, u18, u17, u16, this.f34209m[15], 7);
        int u20 = u(u16, u19, u18, u17, this.f34209m[8], 12);
        int u21 = u(u17, u20, u19, u18, this.f34209m[12], 7);
        int u22 = u(u18, u21, u20, u19, this.f34209m[4], 6);
        int u23 = u(u19, u22, u21, u20, this.f34209m[9], 15);
        int u24 = u(u20, u23, u22, u21, this.f34209m[1], 13);
        int u25 = u(u21, u24, u23, u22, this.f34209m[2], 11);
        int q10 = q(p22, u25, p24, p23, this.f34209m[3], 11);
        int q11 = q(p23, q10, u25, p24, this.f34209m[10], 13);
        int q12 = q(p24, q11, q10, u25, this.f34209m[14], 6);
        int q13 = q(u25, q12, q11, q10, this.f34209m[4], 7);
        int q14 = q(q10, q13, q12, q11, this.f34209m[9], 14);
        int q15 = q(q11, q14, q13, q12, this.f34209m[15], 9);
        int q16 = q(q12, q15, q14, q13, this.f34209m[8], 13);
        int q17 = q(q13, q16, q15, q14, this.f34209m[1], 15);
        int q18 = q(q14, q17, q16, q15, this.f34209m[2], 14);
        int q19 = q(q15, q18, q17, q16, this.f34209m[7], 8);
        int q20 = q(q16, q19, q18, q17, this.f34209m[0], 13);
        int q21 = q(q17, q20, q19, q18, this.f34209m[6], 6);
        int q22 = q(q18, q21, q20, q19, this.f34209m[13], 5);
        int q23 = q(q19, q22, q21, q20, this.f34209m[11], 12);
        int q24 = q(q20, q23, q22, q21, this.f34209m[5], 7);
        int q25 = q(q21, q24, q23, q22, this.f34209m[12], 5);
        int t10 = t(u22, p25, u24, u23, this.f34209m[15], 9);
        int t11 = t(u23, t10, p25, u24, this.f34209m[5], 7);
        int t12 = t(u24, t11, t10, p25, this.f34209m[1], 15);
        int t13 = t(p25, t12, t11, t10, this.f34209m[3], 11);
        int t14 = t(t10, t13, t12, t11, this.f34209m[7], 8);
        int t15 = t(t11, t14, t13, t12, this.f34209m[14], 6);
        int t16 = t(t12, t15, t14, t13, this.f34209m[6], 6);
        int t17 = t(t13, t16, t15, t14, this.f34209m[9], 14);
        int t18 = t(t14, t17, t16, t15, this.f34209m[11], 12);
        int t19 = t(t15, t18, t17, t16, this.f34209m[8], 13);
        int t20 = t(t16, t19, t18, t17, this.f34209m[12], 5);
        int t21 = t(t17, t20, t19, t18, this.f34209m[2], 14);
        int t22 = t(t18, t21, t20, t19, this.f34209m[10], 13);
        int t23 = t(t19, t22, t21, t20, this.f34209m[0], 13);
        int t24 = t(t20, t23, t22, t21, this.f34209m[4], 7);
        int t25 = t(t21, t24, t23, t22, this.f34209m[13], 5);
        int r10 = r(q22, q25, t24, q23, this.f34209m[1], 11);
        int r11 = r(q23, r10, q25, t24, this.f34209m[9], 12);
        int r12 = r(t24, r11, r10, q25, this.f34209m[11], 14);
        int r13 = r(q25, r12, r11, r10, this.f34209m[10], 15);
        int r14 = r(r10, r13, r12, r11, this.f34209m[0], 14);
        int r15 = r(r11, r14, r13, r12, this.f34209m[8], 15);
        int r16 = r(r12, r15, r14, r13, this.f34209m[12], 9);
        int r17 = r(r13, r16, r15, r14, this.f34209m[4], 8);
        int r18 = r(r14, r17, r16, r15, this.f34209m[13], 9);
        int r19 = r(r15, r18, r17, r16, this.f34209m[3], 14);
        int r20 = r(r16, r19, r18, r17, this.f34209m[7], 5);
        int r21 = r(r17, r20, r19, r18, this.f34209m[15], 6);
        int r22 = r(r18, r21, r20, r19, this.f34209m[14], 8);
        int r23 = r(r19, r22, r21, r20, this.f34209m[5], 6);
        int r24 = r(r20, r23, r22, r21, this.f34209m[6], 5);
        int r25 = r(r21, r24, r23, r22, this.f34209m[2], 12);
        int s10 = s(t22, t25, q24, t23, this.f34209m[8], 15);
        int s11 = s(t23, s10, t25, q24, this.f34209m[6], 5);
        int s12 = s(q24, s11, s10, t25, this.f34209m[4], 8);
        int s13 = s(t25, s12, s11, s10, this.f34209m[1], 11);
        int s14 = s(s10, s13, s12, s11, this.f34209m[3], 14);
        int s15 = s(s11, s14, s13, s12, this.f34209m[11], 14);
        int s16 = s(s12, s15, s14, s13, this.f34209m[15], 6);
        int s17 = s(s13, s16, s15, s14, this.f34209m[0], 14);
        int s18 = s(s14, s17, s16, s15, this.f34209m[5], 6);
        int s19 = s(s15, s18, s17, s16, this.f34209m[12], 9);
        int s20 = s(s16, s19, s18, s17, this.f34209m[2], 12);
        int s21 = s(s17, s20, s19, s18, this.f34209m[13], 9);
        int s22 = s(s18, s21, s20, s19, this.f34209m[9], 12);
        int s23 = s(s19, s22, s21, s20, this.f34209m[7], 5);
        int s24 = s(s20, s23, s22, s21, this.f34209m[10], 15);
        int s25 = s(s21, s24, s23, s22, this.f34209m[14], 8);
        this.f34201e += r22;
        this.f34202f += r25;
        this.f34203g += r24;
        this.f34204h += s23;
        this.f34205i += s22;
        this.f34206j += s25;
        this.f34207k += s24;
        this.f34208l += r23;
        this.f34210n = 0;
        int i18 = 0;
        while (true) {
            int[] iArr = this.f34209m;
            if (i18 != iArr.length) {
                iArr[i18] = 0;
                i18++;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void m(long j10) {
        if (this.f34210n > 14) {
            l();
        }
        int[] iArr = this.f34209m;
        iArr[14] = (int) (-1 & j10);
        iArr[15] = (int) (j10 >>> 32);
    }

    /* access modifiers changed from: protected */
    public void n(byte[] bArr, int i10) {
        int[] iArr = this.f34209m;
        int i11 = this.f34210n;
        int i12 = i11 + 1;
        this.f34210n = i12;
        iArr[i11] = ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        if (i12 == 16) {
            l();
        }
    }

    public void reset() {
        super.reset();
        this.f34201e = 1732584193;
        this.f34202f = -271733879;
        this.f34203g = -1732584194;
        this.f34204h = 271733878;
        this.f34205i = 1985229328;
        this.f34206j = -19088744;
        this.f34207k = -1985229329;
        this.f34208l = 19088743;
        this.f34210n = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f34209m;
            if (i10 != iArr.length) {
                iArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }
}
