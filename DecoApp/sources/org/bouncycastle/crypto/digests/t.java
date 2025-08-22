package org.bouncycastle.crypto.digests;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.bouncycastle.util.m;

public class t extends l {

    /* renamed from: k  reason: collision with root package name */
    private static final int f34536k = 16;

    /* renamed from: l  reason: collision with root package name */
    private static final int f34537l = 3;

    /* renamed from: m  reason: collision with root package name */
    private static final int f34538m = 7;

    /* renamed from: n  reason: collision with root package name */
    private static final int f34539n = 11;

    /* renamed from: o  reason: collision with root package name */
    private static final int f34540o = 19;

    /* renamed from: p  reason: collision with root package name */
    private static final int f34541p = 3;

    /* renamed from: q  reason: collision with root package name */
    private static final int f34542q = 5;

    /* renamed from: r  reason: collision with root package name */
    private static final int f34543r = 9;

    /* renamed from: s  reason: collision with root package name */
    private static final int f34544s = 13;

    /* renamed from: t  reason: collision with root package name */
    private static final int f34545t = 3;

    /* renamed from: u  reason: collision with root package name */
    private static final int f34546u = 9;

    /* renamed from: v  reason: collision with root package name */
    private static final int f34547v = 11;

    /* renamed from: w  reason: collision with root package name */
    private static final int f34548w = 15;

    /* renamed from: e  reason: collision with root package name */
    private int f34549e;

    /* renamed from: f  reason: collision with root package name */
    private int f34550f;

    /* renamed from: g  reason: collision with root package name */
    private int f34551g;

    /* renamed from: h  reason: collision with root package name */
    private int f34552h;

    /* renamed from: i  reason: collision with root package name */
    private int[] f34553i = new int[16];

    /* renamed from: j  reason: collision with root package name */
    private int f34554j;

    public t() {
        reset();
    }

    public t(t tVar) {
        super((l) tVar);
        r(tVar);
    }

    private int o(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    private int p(int i10, int i11, int i12) {
        return (i10 & i12) | (i10 & i11) | (i11 & i12);
    }

    private int q(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    private void r(t tVar) {
        super.c(tVar);
        this.f34549e = tVar.f34549e;
        this.f34550f = tVar.f34550f;
        this.f34551g = tVar.f34551g;
        this.f34552h = tVar.f34552h;
        int[] iArr = tVar.f34553i;
        System.arraycopy(iArr, 0, this.f34553i, 0, iArr.length);
        this.f34554j = tVar.f34554j;
    }

    private int s(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private void t(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public String b() {
        return "MD4";
    }

    public m copy() {
        return new t(this);
    }

    public int doFinal(byte[] bArr, int i10) {
        j();
        t(this.f34549e, bArr, i10);
        t(this.f34550f, bArr, i10 + 4);
        t(this.f34551g, bArr, i10 + 8);
        t(this.f34552h, bArr, i10 + 12);
        reset();
        return 16;
    }

    public int e() {
        return 16;
    }

    public void i(m mVar) {
        r((t) mVar);
    }

    /* access modifiers changed from: protected */
    public void l() {
        int i10 = this.f34549e;
        int i11 = this.f34550f;
        int i12 = this.f34551g;
        int i13 = this.f34552h;
        int s10 = s(i10 + o(i11, i12, i13) + this.f34553i[0], 3);
        int s11 = s(i13 + o(s10, i11, i12) + this.f34553i[1], 7);
        int s12 = s(i12 + o(s11, s10, i11) + this.f34553i[2], 11);
        int s13 = s(i11 + o(s12, s11, s10) + this.f34553i[3], 19);
        int s14 = s(s10 + o(s13, s12, s11) + this.f34553i[4], 3);
        int s15 = s(s11 + o(s14, s13, s12) + this.f34553i[5], 7);
        int s16 = s(s12 + o(s15, s14, s13) + this.f34553i[6], 11);
        int s17 = s(s13 + o(s16, s15, s14) + this.f34553i[7], 19);
        int s18 = s(s14 + o(s17, s16, s15) + this.f34553i[8], 3);
        int s19 = s(s15 + o(s18, s17, s16) + this.f34553i[9], 7);
        int s20 = s(s16 + o(s19, s18, s17) + this.f34553i[10], 11);
        int s21 = s(s17 + o(s20, s19, s18) + this.f34553i[11], 19);
        int s22 = s(s18 + o(s21, s20, s19) + this.f34553i[12], 3);
        int s23 = s(s19 + o(s22, s21, s20) + this.f34553i[13], 7);
        int s24 = s(s20 + o(s23, s22, s21) + this.f34553i[14], 11);
        int s25 = s(s21 + o(s24, s23, s22) + this.f34553i[15], 19);
        int s26 = s(s22 + p(s25, s24, s23) + this.f34553i[0] + 1518500249, 3);
        int s27 = s(s23 + p(s26, s25, s24) + this.f34553i[4] + 1518500249, 5);
        int s28 = s(s24 + p(s27, s26, s25) + this.f34553i[8] + 1518500249, 9);
        int s29 = s(s25 + p(s28, s27, s26) + this.f34553i[12] + 1518500249, 13);
        int s30 = s(s26 + p(s29, s28, s27) + this.f34553i[1] + 1518500249, 3);
        int s31 = s(s27 + p(s30, s29, s28) + this.f34553i[5] + 1518500249, 5);
        int s32 = s(s28 + p(s31, s30, s29) + this.f34553i[9] + 1518500249, 9);
        int s33 = s(s29 + p(s32, s31, s30) + this.f34553i[13] + 1518500249, 13);
        int s34 = s(s30 + p(s33, s32, s31) + this.f34553i[2] + 1518500249, 3);
        int s35 = s(s31 + p(s34, s33, s32) + this.f34553i[6] + 1518500249, 5);
        int s36 = s(s32 + p(s35, s34, s33) + this.f34553i[10] + 1518500249, 9);
        int s37 = s(s33 + p(s36, s35, s34) + this.f34553i[14] + 1518500249, 13);
        int s38 = s(s34 + p(s37, s36, s35) + this.f34553i[3] + 1518500249, 3);
        int s39 = s(s35 + p(s38, s37, s36) + this.f34553i[7] + 1518500249, 5);
        int s40 = s(s36 + p(s39, s38, s37) + this.f34553i[11] + 1518500249, 9);
        int s41 = s(s37 + p(s40, s39, s38) + this.f34553i[15] + 1518500249, 13);
        int s42 = s(s38 + q(s41, s40, s39) + this.f34553i[0] + 1859775393, 3);
        int s43 = s(s39 + q(s42, s41, s40) + this.f34553i[8] + 1859775393, 9);
        int s44 = s(s40 + q(s43, s42, s41) + this.f34553i[4] + 1859775393, 11);
        int s45 = s(s41 + q(s44, s43, s42) + this.f34553i[12] + 1859775393, 15);
        int s46 = s(s42 + q(s45, s44, s43) + this.f34553i[2] + 1859775393, 3);
        int s47 = s(s43 + q(s46, s45, s44) + this.f34553i[10] + 1859775393, 9);
        int s48 = s(s44 + q(s47, s46, s45) + this.f34553i[6] + 1859775393, 11);
        int s49 = s(s45 + q(s48, s47, s46) + this.f34553i[14] + 1859775393, 15);
        int s50 = s(s46 + q(s49, s48, s47) + this.f34553i[1] + 1859775393, 3);
        int s51 = s(s47 + q(s50, s49, s48) + this.f34553i[9] + 1859775393, 9);
        int s52 = s(s48 + q(s51, s50, s49) + this.f34553i[5] + 1859775393, 11);
        int s53 = s(s49 + q(s52, s51, s50) + this.f34553i[13] + 1859775393, 15);
        int s54 = s(s50 + q(s53, s52, s51) + this.f34553i[3] + 1859775393, 3);
        int s55 = s(s51 + q(s54, s53, s52) + this.f34553i[11] + 1859775393, 9);
        int s56 = s(s52 + q(s55, s54, s53) + this.f34553i[7] + 1859775393, 11);
        int s57 = s(s53 + q(s56, s55, s54) + this.f34553i[15] + 1859775393, 15);
        this.f34549e += s54;
        this.f34550f += s57;
        this.f34551g += s56;
        this.f34552h += s55;
        this.f34554j = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = this.f34553i;
            if (i14 != iArr.length) {
                iArr[i14] = 0;
                i14++;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void m(long j10) {
        if (this.f34554j > 14) {
            l();
        }
        int[] iArr = this.f34553i;
        iArr[14] = (int) (-1 & j10);
        iArr[15] = (int) (j10 >>> 32);
    }

    /* access modifiers changed from: protected */
    public void n(byte[] bArr, int i10) {
        int[] iArr = this.f34553i;
        int i11 = this.f34554j;
        int i12 = i11 + 1;
        this.f34554j = i12;
        iArr[i11] = ((bArr[i10 + 3] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        if (i12 == 16) {
            l();
        }
    }

    public void reset() {
        super.reset();
        this.f34549e = 1732584193;
        this.f34550f = -271733879;
        this.f34551g = -1732584194;
        this.f34552h = 271733878;
        this.f34554j = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f34553i;
            if (i10 != iArr.length) {
                iArr[i10] = 0;
                i10++;
            } else {
                return;
            }
        }
    }
}
