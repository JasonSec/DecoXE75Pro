package org.bouncycastle.crypto.engines;

import java.util.ArrayList;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.util.a;

public class w implements l0 {

    /* renamed from: h  reason: collision with root package name */
    private static final int f50232h = 4;

    /* renamed from: a  reason: collision with root package name */
    private boolean f50233a;

    /* renamed from: b  reason: collision with root package name */
    private v f50234b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f50235c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50236d = new byte[4];

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50237e = new byte[this.f50234b.getBlockSize()];

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50238f = new byte[this.f50234b.getBlockSize()];

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<byte[]> f50239g = new ArrayList<>();

    public w(int i10) {
        v vVar = new v(i10);
        this.f50234b = vVar;
        this.f50235c = new byte[(vVar.getBlockSize() / 2)];
    }

    private void e(int i10, byte[] bArr, int i11) {
        bArr[i11 + 3] = (byte) (i10 >> 24);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11] = (byte) i10;
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof w1) {
            kVar = ((w1) kVar).a();
        }
        this.f50233a = z10;
        if (kVar instanceof n1) {
            this.f50234b.a(z10, kVar);
            return;
        }
        throw new IllegalArgumentException("invalid parameters passed to DSTU7624WrapEngine");
    }

    public String b() {
        return "DSTU7624WrapEngine";
    }

    public byte[] c(byte[] bArr, int i10, int i11) {
        if (!this.f50233a) {
            throw new IllegalStateException("not set for wrapping");
        } else if (i11 % this.f50234b.getBlockSize() != 0) {
            throw new DataLengthException("wrap data must be a multiple of " + this.f50234b.getBlockSize() + " bytes");
        } else if (i10 + i11 <= bArr.length) {
            int blockSize = ((i11 / this.f50234b.getBlockSize()) + 1) * 2;
            int i12 = blockSize - 1;
            int i13 = i12 * 6;
            int blockSize2 = this.f50234b.getBlockSize() + i11;
            byte[] bArr2 = new byte[blockSize2];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            System.arraycopy(bArr2, 0, this.f50235c, 0, this.f50234b.getBlockSize() / 2);
            this.f50239g.clear();
            int blockSize3 = blockSize2 - (this.f50234b.getBlockSize() / 2);
            int blockSize4 = this.f50234b.getBlockSize() / 2;
            while (blockSize3 != 0) {
                byte[] bArr3 = new byte[(this.f50234b.getBlockSize() / 2)];
                System.arraycopy(bArr2, blockSize4, bArr3, 0, this.f50234b.getBlockSize() / 2);
                this.f50239g.add(bArr3);
                blockSize3 -= this.f50234b.getBlockSize() / 2;
                blockSize4 += this.f50234b.getBlockSize() / 2;
            }
            int i14 = 0;
            while (i14 < i13) {
                System.arraycopy(this.f50235c, 0, bArr2, 0, this.f50234b.getBlockSize() / 2);
                System.arraycopy(this.f50239g.get(0), 0, bArr2, this.f50234b.getBlockSize() / 2, this.f50234b.getBlockSize() / 2);
                this.f50234b.d(bArr2, 0, bArr2, 0);
                i14++;
                e(i14, this.f50236d, 0);
                for (int i15 = 0; i15 < 4; i15++) {
                    int blockSize5 = (this.f50234b.getBlockSize() / 2) + i15;
                    bArr2[blockSize5] = (byte) (bArr2[blockSize5] ^ this.f50236d[i15]);
                }
                System.arraycopy(bArr2, this.f50234b.getBlockSize() / 2, this.f50235c, 0, this.f50234b.getBlockSize() / 2);
                for (int i16 = 2; i16 < blockSize; i16++) {
                    System.arraycopy(this.f50239g.get(i16 - 1), 0, this.f50239g.get(i16 - 2), 0, this.f50234b.getBlockSize() / 2);
                }
                System.arraycopy(bArr2, 0, this.f50239g.get(blockSize - 2), 0, this.f50234b.getBlockSize() / 2);
            }
            System.arraycopy(this.f50235c, 0, bArr2, 0, this.f50234b.getBlockSize() / 2);
            int blockSize6 = this.f50234b.getBlockSize() / 2;
            for (int i17 = 0; i17 < i12; i17++) {
                System.arraycopy(this.f50239g.get(i17), 0, bArr2, blockSize6, this.f50234b.getBlockSize() / 2);
                blockSize6 += this.f50234b.getBlockSize() / 2;
            }
            return bArr2;
        } else {
            throw new DataLengthException("input buffer too short");
        }
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (this.f50233a) {
            throw new IllegalStateException("not set for unwrapping");
        } else if (i11 % this.f50234b.getBlockSize() == 0) {
            int blockSize = (i11 * 2) / this.f50234b.getBlockSize();
            int i12 = blockSize - 1;
            int i13 = i12 * 6;
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            byte[] bArr3 = new byte[(this.f50234b.getBlockSize() / 2)];
            System.arraycopy(bArr2, 0, bArr3, 0, this.f50234b.getBlockSize() / 2);
            this.f50239g.clear();
            int blockSize2 = i11 - (this.f50234b.getBlockSize() / 2);
            int blockSize3 = this.f50234b.getBlockSize() / 2;
            while (blockSize2 != 0) {
                byte[] bArr4 = new byte[(this.f50234b.getBlockSize() / 2)];
                System.arraycopy(bArr2, blockSize3, bArr4, 0, this.f50234b.getBlockSize() / 2);
                this.f50239g.add(bArr4);
                blockSize2 -= this.f50234b.getBlockSize() / 2;
                blockSize3 += this.f50234b.getBlockSize() / 2;
            }
            for (int i14 = 0; i14 < i13; i14++) {
                System.arraycopy(this.f50239g.get(blockSize - 2), 0, bArr2, 0, this.f50234b.getBlockSize() / 2);
                System.arraycopy(bArr3, 0, bArr2, this.f50234b.getBlockSize() / 2, this.f50234b.getBlockSize() / 2);
                e(i13 - i14, this.f50236d, 0);
                for (int i15 = 0; i15 < 4; i15++) {
                    int blockSize4 = (this.f50234b.getBlockSize() / 2) + i15;
                    bArr2[blockSize4] = (byte) (bArr2[blockSize4] ^ this.f50236d[i15]);
                }
                this.f50234b.d(bArr2, 0, bArr2, 0);
                System.arraycopy(bArr2, 0, bArr3, 0, this.f50234b.getBlockSize() / 2);
                for (int i16 = 2; i16 < blockSize; i16++) {
                    int i17 = blockSize - i16;
                    System.arraycopy(this.f50239g.get(i17 - 1), 0, this.f50239g.get(i17), 0, this.f50234b.getBlockSize() / 2);
                }
                System.arraycopy(bArr2, this.f50234b.getBlockSize() / 2, this.f50239g.get(0), 0, this.f50234b.getBlockSize() / 2);
            }
            System.arraycopy(bArr3, 0, bArr2, 0, this.f50234b.getBlockSize() / 2);
            int blockSize5 = this.f50234b.getBlockSize() / 2;
            for (int i18 = 0; i18 < i12; i18++) {
                System.arraycopy(this.f50239g.get(i18), 0, bArr2, blockSize5, this.f50234b.getBlockSize() / 2);
                blockSize5 += this.f50234b.getBlockSize() / 2;
            }
            System.arraycopy(bArr2, i11 - this.f50234b.getBlockSize(), this.f50237e, 0, this.f50234b.getBlockSize());
            byte[] bArr5 = new byte[(i11 - this.f50234b.getBlockSize())];
            if (a.g(this.f50237e, this.f50238f)) {
                System.arraycopy(bArr2, 0, bArr5, 0, i11 - this.f50234b.getBlockSize());
                return bArr5;
            }
            throw new InvalidCipherTextException("checksum failed");
        } else {
            throw new DataLengthException("unwrap data must be a multiple of " + this.f50234b.getBlockSize() + " bytes");
        }
    }
}
