package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;

public class t0 implements f {

    /* renamed from: c  reason: collision with root package name */
    private static final int f50184c = 32;

    /* renamed from: d  reason: collision with root package name */
    private static final int f50185d = 4;

    /* renamed from: e  reason: collision with root package name */
    private static final int f50186e = 20;

    /* renamed from: f  reason: collision with root package name */
    private static final int f50187f = -1209970333;

    /* renamed from: g  reason: collision with root package name */
    private static final int f50188g = -1640531527;

    /* renamed from: h  reason: collision with root package name */
    private static final int f50189h = 5;

    /* renamed from: a  reason: collision with root package name */
    private int[] f50190a = null;

    /* renamed from: b  reason: collision with root package name */
    private boolean f50191b;

    private int c(byte[] bArr, int i10) {
        int i11 = 0;
        for (int i12 = 3; i12 >= 0; i12--) {
            i11 = (i11 << 8) + (bArr[i12 + i10] & 255);
        }
        return i11;
    }

    private int e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int c10 = c(bArr, i10);
        int c11 = c(bArr, i10 + 4);
        int c12 = c(bArr, i10 + 8);
        int c13 = c(bArr, i10 + 12);
        int[] iArr = this.f50190a;
        int i12 = c12 - iArr[43];
        int i13 = c10 - iArr[42];
        int i14 = 20;
        while (i14 >= 1) {
            int g10 = g(((i13 * 2) + 1) * i13, 5);
            int g11 = g(((i12 * 2) + 1) * i12, 5);
            int i15 = i14 * 2;
            i14--;
            int i16 = i13;
            i13 = h(c13 - this.f50190a[i15], g11) ^ g10;
            c13 = i12;
            i12 = h(c11 - this.f50190a[i15 + 1], g10) ^ g11;
            c11 = i16;
        }
        int[] iArr2 = this.f50190a;
        j(i13, bArr2, i11);
        j(c11 - iArr2[0], bArr2, i11 + 4);
        j(i12, bArr2, i11 + 8);
        j(c13 - iArr2[1], bArr2, i11 + 12);
        return 16;
    }

    private int f(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int c10 = c(bArr, i10);
        int c11 = c(bArr, i10 + 4);
        int c12 = c(bArr, i10 + 8);
        int c13 = c(bArr, i10 + 12);
        int[] iArr = this.f50190a;
        int i12 = c11 + iArr[0];
        int i13 = c13 + iArr[1];
        int i14 = 1;
        while (i14 <= 20) {
            int g10 = g(((i12 * 2) + 1) * i12, 5);
            int g11 = g(((i13 * 2) + 1) * i13, 5);
            int i15 = i14 * 2;
            i14++;
            int g12 = g(c12 ^ g11, g10) + this.f50190a[i15 + 1];
            c12 = i13;
            i13 = g(c10 ^ g10, g11) + this.f50190a[i15];
            c10 = i12;
            i12 = g12;
        }
        int[] iArr2 = this.f50190a;
        int i16 = c12 + iArr2[43];
        j(c10 + iArr2[42], bArr2, i11);
        j(i12, bArr2, i11 + 4);
        j(i16, bArr2, i11 + 8);
        j(i13, bArr2, i11 + 12);
        return 16;
    }

    private int g(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    private int h(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    private void i(byte[] bArr) {
        int[] iArr;
        int length = (bArr.length + 3) / 4;
        int length2 = ((bArr.length + 4) - 1) / 4;
        int[] iArr2 = new int[length2];
        for (int length3 = bArr.length - 1; length3 >= 0; length3--) {
            int i10 = length3 / 4;
            iArr2[i10] = (iArr2[i10] << 8) + (bArr[length3] & 255);
        }
        int[] iArr3 = new int[44];
        this.f50190a = iArr3;
        iArr3[0] = f50187f;
        int i11 = 1;
        while (true) {
            iArr = this.f50190a;
            if (i11 >= iArr.length) {
                break;
            }
            iArr[i11] = iArr[i11 - 1] + f50188g;
            i11++;
        }
        int length4 = length2 > iArr.length ? length2 * 3 : iArr.length * 3;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < length4; i16++) {
            int[] iArr4 = this.f50190a;
            i13 = g(iArr4[i12] + i13 + i14, 3);
            iArr4[i12] = i13;
            i14 = g(iArr2[i15] + i13 + i14, i14 + i13);
            iArr2[i15] = i14;
            i12 = (i12 + 1) % this.f50190a.length;
            i15 = (i15 + 1) % length2;
        }
    }

    private void j(int i10, byte[] bArr, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            bArr[i12 + i11] = (byte) i10;
            i10 >>>= 8;
        }
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            this.f50191b = z10;
            i(((n1) kVar).a());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to RC6 init - " + kVar.getClass().getName());
    }

    public String b() {
        return "RC6";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int blockSize = getBlockSize();
        if (this.f50190a == null) {
            throw new IllegalStateException("RC6 engine not initialised");
        } else if (i10 + blockSize > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (blockSize + i11 <= bArr2.length) {
            return this.f50191b ? f(bArr, i10, bArr2, i11) : e(bArr, i10, bArr2, i11);
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public int getBlockSize() {
        return 16;
    }

    public void reset() {
    }
}
