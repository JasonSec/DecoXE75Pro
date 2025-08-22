package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;

public class z implements f {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50924a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50925b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50926c;

    /* renamed from: d  reason: collision with root package name */
    private f f50927d;

    /* renamed from: e  reason: collision with root package name */
    private int f50928e;

    /* renamed from: f  reason: collision with root package name */
    private int f50929f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f50930g;

    public z(f fVar) {
        this.f50927d = fVar;
        int blockSize = fVar.getBlockSize();
        this.f50929f = blockSize;
        this.f50924a = new byte[blockSize];
        this.f50925b = new byte[blockSize];
        this.f50926c = new byte[blockSize];
    }

    private int c(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        int i12;
        int i13;
        int i14;
        int i15 = this.f50929f;
        if (i10 + i15 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + i15 <= bArr2.length) {
            int i16 = this.f50928e;
            int i17 = 2;
            int i18 = 0;
            if (i16 > i15) {
                byte b10 = bArr[i10];
                this.f50925b[i15 - 2] = b10;
                bArr2[i11] = f(b10, i15 - 2);
                byte b11 = bArr[i10 + 1];
                byte[] bArr3 = this.f50925b;
                int i19 = this.f50929f;
                bArr3[i19 - 1] = b11;
                bArr2[i11 + 1] = f(b11, i19 - 1);
                this.f50927d.d(this.f50925b, 0, this.f50926c, 0);
                while (i17 < this.f50929f) {
                    byte b12 = bArr[i10 + i17];
                    int i20 = i17 - 2;
                    this.f50925b[i20] = b12;
                    bArr2[i11 + i17] = f(b12, i20);
                    i17++;
                }
            } else {
                if (i16 == 0) {
                    this.f50927d.d(this.f50925b, 0, this.f50926c, 0);
                    while (true) {
                        i14 = this.f50929f;
                        if (i18 >= i14) {
                            break;
                        }
                        int i21 = i10 + i18;
                        this.f50925b[i18] = bArr[i21];
                        bArr2[i18] = f(bArr[i21], i18);
                        i18++;
                    }
                    i13 = this.f50928e + i14;
                } else if (i16 == i15) {
                    this.f50927d.d(this.f50925b, 0, this.f50926c, 0);
                    byte b13 = bArr[i10];
                    byte b14 = bArr[i10 + 1];
                    bArr2[i11] = f(b13, 0);
                    bArr2[i11 + 1] = f(b14, 1);
                    byte[] bArr4 = this.f50925b;
                    System.arraycopy(bArr4, 2, bArr4, 0, this.f50929f - 2);
                    byte[] bArr5 = this.f50925b;
                    int i22 = this.f50929f;
                    bArr5[i22 - 2] = b13;
                    bArr5[i22 - 1] = b14;
                    this.f50927d.d(bArr5, 0, this.f50926c, 0);
                    while (true) {
                        i12 = this.f50929f;
                        if (i17 >= i12) {
                            break;
                        }
                        byte b15 = bArr[i10 + i17];
                        int i23 = i17 - 2;
                        this.f50925b[i23] = b15;
                        bArr2[i11 + i17] = f(b15, i23);
                        i17++;
                    }
                    i13 = this.f50928e + i12;
                }
                this.f50928e = i13;
            }
            return this.f50929f;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    private int e(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        int i12;
        int i13 = this.f50929f;
        if (i10 + i13 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + i13 <= bArr2.length) {
            int i14 = this.f50928e;
            int i15 = 2;
            int i16 = 0;
            if (i14 > i13) {
                byte[] bArr3 = this.f50925b;
                int i17 = i13 - 2;
                byte f10 = f(bArr[i10], i13 - 2);
                bArr2[i11] = f10;
                bArr3[i17] = f10;
                byte[] bArr4 = this.f50925b;
                int i18 = this.f50929f;
                int i19 = i18 - 1;
                byte f11 = f(bArr[i10 + 1], i18 - 1);
                bArr2[i11 + 1] = f11;
                bArr4[i19] = f11;
                this.f50927d.d(this.f50925b, 0, this.f50926c, 0);
                while (i15 < this.f50929f) {
                    byte[] bArr5 = this.f50925b;
                    int i20 = i15 - 2;
                    byte f12 = f(bArr[i10 + i15], i20);
                    bArr2[i11 + i15] = f12;
                    bArr5[i20] = f12;
                    i15++;
                }
            } else {
                if (i14 != 0) {
                    if (i14 == i13) {
                        this.f50927d.d(this.f50925b, 0, this.f50926c, 0);
                        bArr2[i11] = f(bArr[i10], 0);
                        bArr2[i11 + 1] = f(bArr[i10 + 1], 1);
                        byte[] bArr6 = this.f50925b;
                        System.arraycopy(bArr6, 2, bArr6, 0, this.f50929f - 2);
                        System.arraycopy(bArr2, i11, this.f50925b, this.f50929f - 2, 2);
                        this.f50927d.d(this.f50925b, 0, this.f50926c, 0);
                        while (true) {
                            i12 = this.f50929f;
                            if (i15 >= i12) {
                                break;
                            }
                            byte[] bArr7 = this.f50925b;
                            int i21 = i15 - 2;
                            byte f13 = f(bArr[i10 + i15], i21);
                            bArr2[i11 + i15] = f13;
                            bArr7[i21] = f13;
                            i15++;
                        }
                    }
                } else {
                    this.f50927d.d(this.f50925b, 0, this.f50926c, 0);
                    while (true) {
                        i12 = this.f50929f;
                        if (i16 >= i12) {
                            break;
                        }
                        byte[] bArr8 = this.f50925b;
                        byte f14 = f(bArr[i10 + i16], i16);
                        bArr2[i11 + i16] = f14;
                        bArr8[i16] = f14;
                        i16++;
                    }
                }
                this.f50928e += i12;
            }
            return this.f50929f;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    private byte f(byte b10, int i10) {
        return (byte) (b10 ^ this.f50926c[i10]);
    }

    public void a(boolean z10, k kVar) throws IllegalArgumentException {
        this.f50930g = z10;
        reset();
        this.f50927d.a(true, kVar);
    }

    public String b() {
        return this.f50927d.b() + "/OpenPGPCFB";
    }

    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) throws DataLengthException, IllegalStateException {
        return this.f50930g ? e(bArr, i10, bArr2, i11) : c(bArr, i10, bArr2, i11);
    }

    public f g() {
        return this.f50927d;
    }

    public int getBlockSize() {
        return this.f50927d.getBlockSize();
    }

    public void reset() {
        this.f50928e = 0;
        byte[] bArr = this.f50924a;
        byte[] bArr2 = this.f50925b;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f50927d.reset();
    }
}
