package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;

public class g0 implements f {

    /* renamed from: b  reason: collision with root package name */
    protected static final int f49819b = 8;

    /* renamed from: c  reason: collision with root package name */
    private static final int f49820c = 65535;

    /* renamed from: d  reason: collision with root package name */
    private static final int f49821d = 65537;

    /* renamed from: a  reason: collision with root package name */
    private int[] f49822a = null;

    private int e(byte[] bArr, int i10) {
        return ((bArr[i10] << 8) & 65280) + (bArr[i10 + 1] & 255);
    }

    private int[] f(byte[] bArr) {
        int i10;
        int[] iArr = new int[52];
        int i11 = 0;
        if (bArr.length < 16) {
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArr, 0, bArr2, 16 - bArr.length, bArr.length);
            bArr = bArr2;
        }
        while (true) {
            if (i11 >= 8) {
                break;
            }
            iArr[i11] = e(bArr, i11 * 2);
            i11++;
        }
        for (i10 = 8; i10 < 52; i10++) {
            int i12 = i10 & 7;
            if (i12 < 6) {
                iArr[i10] = (((iArr[i10 - 7] & 127) << 9) | (iArr[i10 - 6] >> 7)) & 65535;
            } else if (i12 == 6) {
                iArr[i10] = (((iArr[i10 - 7] & 127) << 9) | (iArr[i10 - 14] >> 7)) & 65535;
            } else {
                iArr[i10] = (((iArr[i10 - 15] & 127) << 9) | (iArr[i10 - 14] >> 7)) & 65535;
            }
        }
        return iArr;
    }

    private int[] g(boolean z10, byte[] bArr) {
        return z10 ? f(bArr) : i(f(bArr));
    }

    private void h(int[] iArr, byte[] bArr, int i10, byte[] bArr2, int i11) {
        int e10 = e(bArr, i10);
        int e11 = e(bArr, i10 + 2);
        int e12 = e(bArr, i10 + 4);
        int e13 = e(bArr, i10 + 6);
        int i12 = 0;
        int i13 = e12;
        int i14 = e11;
        int i15 = e10;
        int i16 = 0;
        while (i12 < 8) {
            int i17 = i16 + 1;
            int j10 = j(i15, iArr[i16]);
            int i18 = i17 + 1;
            int i19 = (i14 + iArr[i17]) & 65535;
            int i20 = i18 + 1;
            int i21 = (i13 + iArr[i18]) & 65535;
            int i22 = i20 + 1;
            int j11 = j(e13, iArr[i20]);
            int i23 = i22 + 1;
            int j12 = j(i21 ^ j10, iArr[i22]);
            int j13 = j(((i19 ^ j11) + j12) & 65535, iArr[i23]);
            int i24 = (j12 + j13) & 65535;
            e13 = j11 ^ i24;
            i13 = i24 ^ i19;
            i12++;
            i14 = i21 ^ j13;
            i15 = j10 ^ j13;
            i16 = i23 + 1;
        }
        int i25 = i16 + 1;
        l(j(i15, iArr[i16]), bArr2, i11);
        int i26 = i25 + 1;
        l(i13 + iArr[i25], bArr2, i11 + 2);
        l(i14 + iArr[i26], bArr2, i11 + 4);
        l(j(e13, iArr[i26 + 1]), bArr2, i11 + 6);
    }

    private int[] i(int[] iArr) {
        int[] iArr2 = new int[52];
        int k10 = k(iArr[0]);
        int i10 = 1;
        int c10 = c(iArr[1]);
        int c11 = c(iArr[2]);
        iArr2[51] = k(iArr[3]);
        iArr2[50] = c11;
        iArr2[49] = c10;
        int i11 = 48;
        iArr2[48] = k10;
        int i12 = 4;
        while (i10 < 8) {
            int i13 = i12 + 1;
            int i14 = iArr[i12];
            int i15 = i13 + 1;
            int i16 = i11 - 1;
            iArr2[i16] = iArr[i13];
            int i17 = i16 - 1;
            iArr2[i17] = i14;
            int i18 = i15 + 1;
            int k11 = k(iArr[i15]);
            int i19 = i18 + 1;
            int c12 = c(iArr[i18]);
            int i20 = i19 + 1;
            int c13 = c(iArr[i19]);
            int i21 = i17 - 1;
            iArr2[i21] = k(iArr[i20]);
            int i22 = i21 - 1;
            iArr2[i22] = c12;
            int i23 = i22 - 1;
            iArr2[i23] = c13;
            i11 = i23 - 1;
            iArr2[i11] = k11;
            i10++;
            i12 = i20 + 1;
        }
        int i24 = i12 + 1;
        int i25 = iArr[i12];
        int i26 = i24 + 1;
        int i27 = i11 - 1;
        iArr2[i27] = iArr[i24];
        int i28 = i27 - 1;
        iArr2[i28] = i25;
        int i29 = i26 + 1;
        int k12 = k(iArr[i26]);
        int i30 = i29 + 1;
        int c14 = c(iArr[i29]);
        int i31 = i30 + 1;
        int c15 = c(iArr[i30]);
        int i32 = i28 - 1;
        iArr2[i32] = k(iArr[i31]);
        int i33 = i32 - 1;
        iArr2[i33] = c15;
        int i34 = i33 - 1;
        iArr2[i34] = c14;
        iArr2[i34 - 1] = k12;
        return iArr2;
    }

    private int j(int i10, int i11) {
        int i12;
        if (i10 == 0) {
            i12 = f49821d - i11;
        } else if (i11 == 0) {
            i12 = f49821d - i10;
        } else {
            int i13 = i10 * i11;
            int i14 = i13 & 65535;
            int i15 = i13 >>> 16;
            i12 = (i14 - i15) + (i14 < i15 ? 1 : 0);
        }
        return i12 & 65535;
    }

    private int k(int i10) {
        if (i10 < 2) {
            return i10;
        }
        int i11 = f49821d / i10;
        int i12 = f49821d % i10;
        int i13 = 1;
        while (i12 != 1) {
            int i14 = i10 / i12;
            i10 %= i12;
            i13 = (i13 + (i14 * i11)) & 65535;
            if (i10 == 1) {
                return i13;
            }
            int i15 = i12 / i10;
            i12 %= i10;
            i11 = (i11 + (i15 * i13)) & 65535;
        }
        return (1 - i11) & 65535;
    }

    private void l(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >>> 8);
        bArr[i11 + 1] = (byte) i10;
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            this.f49822a = g(z10, ((n1) kVar).a());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to IDEA init - " + kVar.getClass().getName());
    }

    public String b() {
        return "IDEA";
    }

    /* access modifiers changed from: package-private */
    public int c(int i10) {
        return (0 - i10) & 65535;
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArr = this.f49822a;
        if (iArr == null) {
            throw new IllegalStateException("IDEA engine not initialised");
        } else if (i10 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 8 <= bArr2.length) {
            h(iArr, bArr, i10, bArr2, i11);
            return 8;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public int getBlockSize() {
        return 8;
    }

    public void reset() {
    }
}
