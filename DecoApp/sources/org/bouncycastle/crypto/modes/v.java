package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.h;

public class v extends h {

    /* renamed from: i  reason: collision with root package name */
    public static final int f50889i = 1;

    /* renamed from: j  reason: collision with root package name */
    public static final int f50890j = 2;

    /* renamed from: k  reason: collision with root package name */
    public static final int f50891k = 3;

    /* renamed from: g  reason: collision with root package name */
    private final int f50892g;

    /* renamed from: h  reason: collision with root package name */
    private final int f50893h;

    public v(int i10, f fVar) {
        this.f50892g = i10;
        this.f34649d = new c(fVar);
        int blockSize = fVar.getBlockSize();
        this.f50893h = blockSize;
        this.f34646a = new byte[(blockSize * 2)];
        this.f34647b = 0;
    }

    public int a(byte[] bArr, int i10) throws DataLengthException, IllegalStateException, InvalidCipherTextException {
        if (this.f34647b + i10 <= bArr.length) {
            int blockSize = this.f34649d.getBlockSize();
            int i11 = this.f34647b;
            int i12 = i11 - blockSize;
            byte[] bArr2 = new byte[blockSize];
            if (this.f34648c) {
                if (i11 < blockSize) {
                    throw new DataLengthException("need at least one block of input for NISTCTS");
                } else if (i11 > blockSize) {
                    byte[] bArr3 = new byte[blockSize];
                    int i13 = this.f50892g;
                    if (i13 == 2 || i13 == 3) {
                        this.f34649d.d(this.f34646a, 0, bArr2, 0);
                        System.arraycopy(this.f34646a, blockSize, bArr3, 0, i12);
                        this.f34649d.d(bArr3, 0, bArr3, 0);
                        if (this.f50892g == 2 && i12 == blockSize) {
                            System.arraycopy(bArr2, 0, bArr, i10, blockSize);
                            System.arraycopy(bArr3, 0, bArr, i10 + blockSize, i12);
                        } else {
                            System.arraycopy(bArr3, 0, bArr, i10, blockSize);
                            System.arraycopy(bArr2, 0, bArr, i10 + blockSize, i12);
                        }
                        int i14 = this.f34647b;
                        i();
                        return i14;
                    }
                    System.arraycopy(this.f34646a, 0, bArr2, 0, blockSize);
                    this.f34649d.d(bArr2, 0, bArr2, 0);
                    System.arraycopy(bArr2, 0, bArr, i10, i12);
                    System.arraycopy(this.f34646a, this.f34647b - i12, bArr3, 0, i12);
                    this.f34649d.d(bArr3, 0, bArr3, 0);
                    System.arraycopy(bArr3, 0, bArr, i10 + i12, blockSize);
                    int i142 = this.f34647b;
                    i();
                    return i142;
                } else {
                    this.f34649d.d(this.f34646a, 0, bArr2, 0);
                }
            } else if (i11 >= blockSize) {
                byte[] bArr4 = new byte[blockSize];
                if (i11 > blockSize) {
                    int i15 = this.f50892g;
                    if (i15 == 3 || (i15 == 2 && (this.f34646a.length - i11) % blockSize != 0)) {
                        f fVar = this.f34649d;
                        if (fVar instanceof c) {
                            ((c) fVar).f().d(this.f34646a, 0, bArr2, 0);
                        } else {
                            fVar.d(this.f34646a, 0, bArr2, 0);
                        }
                        for (int i16 = blockSize; i16 != this.f34647b; i16++) {
                            int i17 = i16 - blockSize;
                            bArr4[i17] = (byte) (bArr2[i17] ^ this.f34646a[i16]);
                        }
                        System.arraycopy(this.f34646a, blockSize, bArr2, 0, i12);
                        this.f34649d.d(bArr2, 0, bArr, i10);
                    } else {
                        ((c) this.f34649d).f().d(this.f34646a, this.f34647b - blockSize, bArr4, 0);
                        System.arraycopy(this.f34646a, 0, bArr2, 0, blockSize);
                        if (i12 != blockSize) {
                            System.arraycopy(bArr4, i12, bArr2, i12, blockSize - i12);
                        }
                        this.f34649d.d(bArr2, 0, bArr2, 0);
                        System.arraycopy(bArr2, 0, bArr, i10, blockSize);
                        for (int i18 = 0; i18 != i12; i18++) {
                            bArr4[i18] = (byte) (bArr4[i18] ^ this.f34646a[i18]);
                        }
                    }
                    System.arraycopy(bArr4, 0, bArr, i10 + blockSize, i12);
                    int i1422 = this.f34647b;
                    i();
                    return i1422;
                }
                this.f34649d.d(this.f34646a, 0, bArr2, 0);
            } else {
                throw new DataLengthException("need at least one block of input for CTS");
            }
            System.arraycopy(bArr2, 0, bArr, i10, blockSize);
            int i14222 = this.f34647b;
            i();
            return i14222;
        }
        throw new OutputLengthException("output buffer to small in doFinal");
    }

    public int c(int i10) {
        return i10 + this.f34647b;
    }

    public int e(int i10) {
        int i11 = i10 + this.f34647b;
        byte[] bArr = this.f34646a;
        int length = i11 % bArr.length;
        return length == 0 ? i11 - bArr.length : i11 - length;
    }

    public int g(byte b10, byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        int i11 = this.f34647b;
        byte[] bArr2 = this.f34646a;
        int i12 = 0;
        if (i11 == bArr2.length) {
            int d10 = this.f34649d.d(bArr2, 0, bArr, i10);
            byte[] bArr3 = this.f34646a;
            int i13 = this.f50893h;
            System.arraycopy(bArr3, i13, bArr3, 0, i13);
            this.f34647b = this.f50893h;
            i12 = d10;
        }
        byte[] bArr4 = this.f34646a;
        int i14 = this.f34647b;
        this.f34647b = i14 + 1;
        bArr4[i14] = b10;
        return i12;
    }

    public int h(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException, IllegalStateException {
        if (i11 >= 0) {
            int b10 = b();
            int e10 = e(i11);
            if (e10 <= 0 || e10 + i12 <= bArr2.length) {
                byte[] bArr3 = this.f34646a;
                int length = bArr3.length;
                int i13 = this.f34647b;
                int i14 = length - i13;
                int i15 = 0;
                if (i11 > i14) {
                    System.arraycopy(bArr, i10, bArr3, i13, i14);
                    int d10 = this.f34649d.d(this.f34646a, 0, bArr2, i12) + 0;
                    byte[] bArr4 = this.f34646a;
                    System.arraycopy(bArr4, b10, bArr4, 0, b10);
                    this.f34647b = b10;
                    i11 -= i14;
                    i10 += i14;
                    while (i11 > b10) {
                        System.arraycopy(bArr, i10, this.f34646a, this.f34647b, b10);
                        d10 += this.f34649d.d(this.f34646a, 0, bArr2, i12 + d10);
                        byte[] bArr5 = this.f34646a;
                        System.arraycopy(bArr5, b10, bArr5, 0, b10);
                        i11 -= b10;
                        i10 += b10;
                    }
                    i15 = d10;
                }
                System.arraycopy(bArr, i10, this.f34646a, this.f34647b, i11);
                this.f34647b += i11;
                return i15;
            }
            throw new OutputLengthException("output buffer too short");
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
