package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.h;

public class y extends h {

    /* renamed from: g  reason: collision with root package name */
    private int f50923g;

    public y(f fVar) {
        if ((fVar instanceof x) || (fVar instanceof e)) {
            throw new IllegalArgumentException("CTSBlockCipher can only accept ECB, or CBC ciphers");
        }
        this.f34649d = fVar;
        int blockSize = fVar.getBlockSize();
        this.f50923g = blockSize;
        this.f34646a = new byte[(blockSize * 2)];
        this.f34647b = 0;
    }

    public int a(byte[] bArr, int i10) throws DataLengthException, IllegalStateException, InvalidCipherTextException {
        if (this.f34647b + i10 <= bArr.length) {
            int blockSize = this.f34649d.getBlockSize();
            int i11 = this.f34647b - blockSize;
            byte[] bArr2 = new byte[blockSize];
            if (this.f34648c) {
                this.f34649d.d(this.f34646a, 0, bArr2, 0);
                int i12 = this.f34647b;
                if (i12 >= blockSize) {
                    while (true) {
                        byte[] bArr3 = this.f34646a;
                        if (i12 == bArr3.length) {
                            break;
                        }
                        bArr3[i12] = bArr2[i12 - blockSize];
                        i12++;
                    }
                    for (int i13 = blockSize; i13 != this.f34647b; i13++) {
                        byte[] bArr4 = this.f34646a;
                        bArr4[i13] = (byte) (bArr4[i13] ^ bArr2[i13 - blockSize]);
                    }
                    f fVar = this.f34649d;
                    if (fVar instanceof c) {
                        ((c) fVar).f().d(this.f34646a, blockSize, bArr, i10);
                    } else {
                        fVar.d(this.f34646a, blockSize, bArr, i10);
                    }
                    System.arraycopy(bArr2, 0, bArr, i10 + blockSize, i11);
                } else {
                    throw new DataLengthException("need at least one block of input for CTS");
                }
            } else {
                byte[] bArr5 = new byte[blockSize];
                f fVar2 = this.f34649d;
                if (fVar2 instanceof c) {
                    ((c) fVar2).f().d(this.f34646a, 0, bArr2, 0);
                } else {
                    fVar2.d(this.f34646a, 0, bArr2, 0);
                }
                for (int i14 = blockSize; i14 != this.f34647b; i14++) {
                    int i15 = i14 - blockSize;
                    bArr5[i15] = (byte) (bArr2[i15] ^ this.f34646a[i14]);
                }
                System.arraycopy(this.f34646a, blockSize, bArr2, 0, i11);
                this.f34649d.d(bArr2, 0, bArr, i10);
                System.arraycopy(bArr5, 0, bArr, i10 + blockSize, i11);
            }
            int i16 = this.f34647b;
            i();
            return i16;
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
            int i13 = this.f50923g;
            System.arraycopy(bArr3, i13, bArr3, 0, i13);
            this.f34647b = this.f50923g;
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
