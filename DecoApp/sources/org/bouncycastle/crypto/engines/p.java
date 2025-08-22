package org.bouncycastle.crypto.engines;

import org.bouncycastle.util.j;
import org.bouncycastle.util.o;

public class p extends f1 {
    public p() {
    }

    public p(int i10) {
        super(i10);
    }

    public static void s(int i10, int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        int i11 = 16;
        if (iArr3.length != 16) {
            throw new IllegalArgumentException();
        } else if (iArr4.length != 16) {
            throw new IllegalArgumentException();
        } else if (i10 % 2 == 0) {
            char c10 = 0;
            int i12 = iArr3[0];
            int i13 = iArr3[1];
            int i14 = iArr3[2];
            int i15 = iArr3[3];
            int i16 = iArr3[4];
            int i17 = iArr3[5];
            int i18 = iArr3[6];
            int i19 = 7;
            int i20 = iArr3[7];
            int i21 = 8;
            int i22 = iArr3[8];
            int i23 = iArr3[9];
            int i24 = iArr3[10];
            int i25 = iArr3[11];
            int i26 = 12;
            int i27 = iArr3[12];
            int i28 = iArr3[13];
            int i29 = iArr3[14];
            int i30 = iArr3[15];
            int i31 = i29;
            int i32 = i28;
            int i33 = i27;
            int i34 = i25;
            int i35 = i24;
            int i36 = i23;
            int i37 = i22;
            int i38 = i20;
            int i39 = i18;
            int i40 = i17;
            int i41 = i16;
            int i42 = i15;
            int i43 = i14;
            int i44 = i13;
            int i45 = i12;
            int i46 = i10;
            while (i46 > 0) {
                int i47 = i45 + i41;
                int e10 = j.e(i33 ^ i47, i11);
                int i48 = i37 + e10;
                int e11 = j.e(i41 ^ i48, i26);
                int i49 = i47 + e11;
                int e12 = j.e(e10 ^ i49, i21);
                int i50 = i48 + e12;
                int e13 = j.e(e11 ^ i50, i19);
                int i51 = i44 + i40;
                int e14 = j.e(i32 ^ i51, i11);
                int i52 = i36 + e14;
                int e15 = j.e(i40 ^ i52, i26);
                int i53 = i51 + e15;
                int e16 = j.e(e14 ^ i53, i21);
                int i54 = i52 + e16;
                int e17 = j.e(e15 ^ i54, i19);
                int i55 = i43 + i39;
                int e18 = j.e(i31 ^ i55, i11);
                int i56 = i35 + e18;
                int e19 = j.e(i39 ^ i56, i26);
                int i57 = i55 + e19;
                int e20 = j.e(e18 ^ i57, i21);
                int i58 = i56 + e20;
                int e21 = j.e(e19 ^ i58, i19);
                int i59 = i42 + i38;
                int e22 = j.e(i30 ^ i59, 16);
                int i60 = i34 + e22;
                int e23 = j.e(i38 ^ i60, i26);
                int i61 = i59 + e23;
                int e24 = j.e(e22 ^ i61, 8);
                int i62 = i60 + e24;
                int e25 = j.e(e23 ^ i62, 7);
                int i63 = i49 + e17;
                int e26 = j.e(e24 ^ i63, 16);
                int i64 = i58 + e26;
                int e27 = j.e(e17 ^ i64, 12);
                i45 = i63 + e27;
                i30 = j.e(e26 ^ i45, 8);
                i35 = i64 + i30;
                i40 = j.e(e27 ^ i35, 7);
                int i65 = i53 + e21;
                int e28 = j.e(e12 ^ i65, 16);
                int i66 = i62 + e28;
                int e29 = j.e(e21 ^ i66, 12);
                i44 = i65 + e29;
                i33 = j.e(e28 ^ i44, 8);
                i34 = i66 + i33;
                i39 = j.e(e29 ^ i34, 7);
                int i67 = i57 + e25;
                int e30 = j.e(e16 ^ i67, 16);
                int i68 = i50 + e30;
                int e31 = j.e(e25 ^ i68, 12);
                i43 = i67 + e31;
                i32 = j.e(e30 ^ i43, 8);
                i37 = i68 + i32;
                i38 = j.e(e31 ^ i37, 7);
                int i69 = i61 + e13;
                i11 = 16;
                int e32 = j.e(e20 ^ i69, 16);
                int i70 = i54 + e32;
                int e33 = j.e(e13 ^ i70, 12);
                i42 = i69 + e33;
                i31 = j.e(e32 ^ i42, 8);
                i36 = i70 + i31;
                i41 = j.e(e33 ^ i36, 7);
                i46 -= 2;
                c10 = 0;
                i26 = 12;
                i21 = 8;
                i19 = 7;
            }
            iArr4[c10] = i45 + iArr3[c10];
            iArr4[1] = i44 + iArr3[1];
            iArr4[2] = i43 + iArr3[2];
            iArr4[3] = i42 + iArr3[3];
            iArr4[4] = i41 + iArr3[4];
            iArr4[5] = i40 + iArr3[5];
            iArr4[6] = i39 + iArr3[6];
            iArr4[7] = i38 + iArr3[7];
            iArr4[8] = i37 + iArr3[8];
            iArr4[9] = i36 + iArr3[9];
            iArr4[10] = i35 + iArr3[10];
            iArr4[11] = i34 + iArr3[11];
            iArr4[12] = i33 + iArr3[12];
            iArr4[13] = i32 + iArr3[13];
            iArr4[14] = i31 + iArr3[14];
            iArr4[15] = i30 + iArr3[15];
        } else {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
    }

    public String b() {
        return "ChaCha" + this.f49810a;
    }

    /* access modifiers changed from: protected */
    public void d() {
        int[] iArr = this.f49812c;
        int i10 = iArr[12] + 1;
        iArr[12] = i10;
        if (i10 == 0) {
            iArr[13] = iArr[13] + 1;
        }
    }

    /* access modifiers changed from: protected */
    public void f(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 > 0) {
            int[] iArr = this.f49812c;
            iArr[13] = iArr[13] + i10;
        }
        int[] iArr2 = this.f49812c;
        int i12 = iArr2[12];
        int i13 = i11 + i12;
        iArr2[12] = i13;
        if (i12 != 0 && i13 < i12) {
            iArr2[13] = iArr2[13] + 1;
        }
    }

    /* access modifiers changed from: protected */
    public void g(byte[] bArr) {
        s(this.f49810a, this.f49812c, this.f49813d);
        o.o(this.f49813d, bArr, 0);
    }

    /* access modifiers changed from: protected */
    public long h() {
        int[] iArr = this.f49812c;
        return (((long) iArr[13]) << 32) | (((long) iArr[12]) & 4294967295L);
    }

    /* access modifiers changed from: protected */
    public void m() {
        int[] iArr = this.f49812c;
        iArr[13] = 0;
        iArr[12] = 0;
    }

    /* access modifiers changed from: protected */
    public void o() {
        int[] iArr = this.f49812c;
        int i10 = iArr[12];
        if (i10 == 0 && iArr[13] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int i11 = i10 - 1;
        iArr[12] = i11;
        if (i11 == -1) {
            iArr[13] = iArr[13] - 1;
        }
    }

    /* access modifiers changed from: protected */
    public void p(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 != 0) {
            int[] iArr = this.f49812c;
            int i12 = iArr[13];
            if ((((long) i12) & 4294967295L) >= (((long) i10) & 4294967295L)) {
                iArr[13] = i12 - i10;
            } else {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
        }
        int[] iArr2 = this.f49812c;
        int i13 = iArr2[12];
        if ((((long) i13) & 4294967295L) >= (4294967295L & ((long) i11))) {
            iArr2[12] = i13 - i11;
            return;
        }
        int i14 = iArr2[13];
        if (i14 != 0) {
            iArr2[13] = i14 - 1;
            iArr2[12] = i13 - i11;
            return;
        }
        throw new IllegalStateException("attempt to reduce counter past zero.");
    }

    /* access modifiers changed from: protected */
    public void r(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length == 16 || bArr.length == 32) {
                l(bArr.length, this.f49812c, 0);
                o.t(bArr, 0, this.f49812c, 4, 4);
                o.t(bArr, bArr.length - 16, this.f49812c, 8, 4);
            } else {
                throw new IllegalArgumentException(b() + " requires 128 bit or 256 bit key");
            }
        }
        o.t(bArr2, 0, this.f49812c, 14, 2);
    }
}
