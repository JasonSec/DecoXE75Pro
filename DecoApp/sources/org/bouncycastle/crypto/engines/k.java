package org.bouncycastle.crypto.engines;

public final class k extends j {

    /* renamed from: v  reason: collision with root package name */
    protected static final int f49926v = 12;

    /* renamed from: w  reason: collision with root package name */
    protected static final int f49927w = 16;

    /* renamed from: q  reason: collision with root package name */
    protected int[] f49928q = new int[48];

    /* renamed from: r  reason: collision with root package name */
    protected int[] f49929r = new int[48];

    /* renamed from: s  reason: collision with root package name */
    protected int[] f49930s = new int[192];

    /* renamed from: t  reason: collision with root package name */
    protected int[] f49931t = new int[192];

    /* renamed from: u  reason: collision with root package name */
    private int[] f49932u = new int[8];

    public String b() {
        return "CAST6";
    }

    public int getBlockSize() {
        return 16;
    }

    /* access modifiers changed from: protected */
    public int m(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = new int[4];
        p(f(bArr, i10), f(bArr, i10 + 4), f(bArr, i10 + 8), f(bArr, i10 + 12), iArr);
        c(iArr[0], bArr2, i11);
        c(iArr[1], bArr2, i11 + 4);
        c(iArr[2], bArr2, i11 + 8);
        c(iArr[3], bArr2, i11 + 12);
        return 16;
    }

    /* access modifiers changed from: protected */
    public int n(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = new int[4];
        q(f(bArr, i10), f(bArr, i10 + 4), f(bArr, i10 + 8), f(bArr, i10 + 12), iArr);
        c(iArr[0], bArr2, i11);
        c(iArr[1], bArr2, i11 + 4);
        c(iArr[2], bArr2, i11 + 8);
        c(iArr[3], bArr2, i11 + 12);
        return 16;
    }

    /* access modifiers changed from: protected */
    public void o(byte[] bArr) {
        byte[] bArr2 = bArr;
        int i10 = 1518500249;
        int i11 = 19;
        for (int i12 = 0; i12 < 24; i12++) {
            for (int i13 = 0; i13 < 8; i13++) {
                int i14 = (i12 * 8) + i13;
                this.f49931t[i14] = i10;
                i10 += 1859775393;
                this.f49930s[i14] = i11;
                i11 = (i11 + 17) & 31;
            }
        }
        byte[] bArr3 = new byte[64];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        for (int i15 = 0; i15 < 8; i15++) {
            this.f49932u[i15] = f(bArr3, i15 * 4);
        }
        for (int i16 = 0; i16 < 12; i16++) {
            int i17 = i16 * 2;
            int i18 = i17 * 8;
            int[] iArr = this.f49932u;
            iArr[6] = iArr[6] ^ i(iArr[7], this.f49931t[i18], this.f49930s[i18]);
            int[] iArr2 = this.f49932u;
            int i19 = i18 + 1;
            iArr2[5] = iArr2[5] ^ j(iArr2[6], this.f49931t[i19], this.f49930s[i19]);
            int[] iArr3 = this.f49932u;
            int i20 = i18 + 2;
            iArr3[4] = iArr3[4] ^ k(iArr3[5], this.f49931t[i20], this.f49930s[i20]);
            int[] iArr4 = this.f49932u;
            int i21 = i18 + 3;
            iArr4[3] = i(iArr4[4], this.f49931t[i21], this.f49930s[i21]) ^ iArr4[3];
            int[] iArr5 = this.f49932u;
            int i22 = i18 + 4;
            iArr5[2] = j(iArr5[3], this.f49931t[i22], this.f49930s[i22]) ^ iArr5[2];
            int[] iArr6 = this.f49932u;
            int i23 = i18 + 5;
            iArr6[1] = k(iArr6[2], this.f49931t[i23], this.f49930s[i23]) ^ iArr6[1];
            int[] iArr7 = this.f49932u;
            int i24 = i18 + 6;
            iArr7[0] = iArr7[0] ^ i(iArr7[1], this.f49931t[i24], this.f49930s[i24]);
            int[] iArr8 = this.f49932u;
            int i25 = i18 + 7;
            iArr8[7] = j(iArr8[0], this.f49931t[i25], this.f49930s[i25]) ^ iArr8[7];
            int i26 = (i17 + 1) * 8;
            int[] iArr9 = this.f49932u;
            iArr9[6] = iArr9[6] ^ i(iArr9[7], this.f49931t[i26], this.f49930s[i26]);
            int[] iArr10 = this.f49932u;
            int i27 = i26 + 1;
            iArr10[5] = iArr10[5] ^ j(iArr10[6], this.f49931t[i27], this.f49930s[i27]);
            int[] iArr11 = this.f49932u;
            int i28 = i26 + 2;
            iArr11[4] = iArr11[4] ^ k(iArr11[5], this.f49931t[i28], this.f49930s[i28]);
            int[] iArr12 = this.f49932u;
            int i29 = i26 + 3;
            iArr12[3] = i(iArr12[4], this.f49931t[i29], this.f49930s[i29]) ^ iArr12[3];
            int[] iArr13 = this.f49932u;
            int i30 = i26 + 4;
            iArr13[2] = j(iArr13[3], this.f49931t[i30], this.f49930s[i30]) ^ iArr13[2];
            int[] iArr14 = this.f49932u;
            int i31 = i26 + 5;
            iArr14[1] = k(iArr14[2], this.f49931t[i31], this.f49930s[i31]) ^ iArr14[1];
            int[] iArr15 = this.f49932u;
            int i32 = i26 + 6;
            iArr15[0] = iArr15[0] ^ i(iArr15[1], this.f49931t[i32], this.f49930s[i32]);
            int[] iArr16 = this.f49932u;
            int i33 = i26 + 7;
            iArr16[7] = j(iArr16[0], this.f49931t[i33], this.f49930s[i33]) ^ iArr16[7];
            int[] iArr17 = this.f49928q;
            int i34 = i16 * 4;
            int[] iArr18 = this.f49932u;
            iArr17[i34] = iArr18[0] & 31;
            int i35 = i34 + 1;
            iArr17[i35] = iArr18[2] & 31;
            int i36 = i34 + 2;
            iArr17[i36] = iArr18[4] & 31;
            int i37 = i34 + 3;
            iArr17[i37] = iArr18[6] & 31;
            int[] iArr19 = this.f49929r;
            iArr19[i34] = iArr18[7];
            iArr19[i35] = iArr18[5];
            iArr19[i36] = iArr18[3];
            iArr19[i37] = iArr18[1];
        }
    }

    /* access modifiers changed from: protected */
    public final void p(int i10, int i11, int i12, int i13, int[] iArr) {
        int i14;
        int i15 = 0;
        while (true) {
            if (i15 >= 6) {
                break;
            }
            int i16 = (11 - i15) * 4;
            i12 ^= i(i13, this.f49929r[i16], this.f49928q[i16]);
            int i17 = i16 + 1;
            i11 ^= j(i12, this.f49929r[i17], this.f49928q[i17]);
            int i18 = i16 + 2;
            i10 ^= k(i11, this.f49929r[i18], this.f49928q[i18]);
            int i19 = i16 + 3;
            i13 ^= i(i10, this.f49929r[i19], this.f49928q[i19]);
            i15++;
        }
        for (i14 = 6; i14 < 12; i14++) {
            int i20 = (11 - i14) * 4;
            int i21 = i20 + 3;
            i13 ^= i(i10, this.f49929r[i21], this.f49928q[i21]);
            int i22 = i20 + 2;
            i10 ^= k(i11, this.f49929r[i22], this.f49928q[i22]);
            int i23 = i20 + 1;
            i11 ^= j(i12, this.f49929r[i23], this.f49928q[i23]);
            i12 ^= i(i13, this.f49929r[i20], this.f49928q[i20]);
        }
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
    }

    /* access modifiers changed from: protected */
    public final void q(int i10, int i11, int i12, int i13, int[] iArr) {
        int i14;
        int i15 = 0;
        while (true) {
            if (i15 >= 6) {
                break;
            }
            int i16 = i15 * 4;
            i12 ^= i(i13, this.f49929r[i16], this.f49928q[i16]);
            int i17 = i16 + 1;
            i11 ^= j(i12, this.f49929r[i17], this.f49928q[i17]);
            int i18 = i16 + 2;
            i10 ^= k(i11, this.f49929r[i18], this.f49928q[i18]);
            int i19 = i16 + 3;
            i13 ^= i(i10, this.f49929r[i19], this.f49928q[i19]);
            i15++;
        }
        for (i14 = 6; i14 < 12; i14++) {
            int i20 = i14 * 4;
            int i21 = i20 + 3;
            i13 ^= i(i10, this.f49929r[i21], this.f49928q[i21]);
            int i22 = i20 + 2;
            i10 ^= k(i11, this.f49929r[i22], this.f49928q[i22]);
            int i23 = i20 + 1;
            i11 ^= j(i12, this.f49929r[i23], this.f49928q[i23]);
            i12 ^= i(i13, this.f49929r[i20], this.f49928q[i20]);
        }
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
    }

    public void reset() {
    }
}
