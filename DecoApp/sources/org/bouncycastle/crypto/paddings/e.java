package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.w1;

public class e extends h {

    /* renamed from: g  reason: collision with root package name */
    a f50932g;

    public e(f fVar) {
        this(fVar, new d());
    }

    public e(f fVar, a aVar) {
        this.f34649d = fVar;
        this.f50932g = aVar;
        this.f34646a = new byte[fVar.getBlockSize()];
        this.f34647b = 0;
    }

    public int a(byte[] bArr, int i10) throws DataLengthException, IllegalStateException, InvalidCipherTextException {
        int a10;
        int i11;
        int blockSize = this.f34649d.getBlockSize();
        if (this.f34648c) {
            if (this.f34647b != blockSize) {
                i11 = 0;
            } else if ((blockSize * 2) + i10 <= bArr.length) {
                i11 = this.f34649d.d(this.f34646a, 0, bArr, i10);
                this.f34647b = 0;
            } else {
                i();
                throw new OutputLengthException("output buffer too short");
            }
            this.f50932g.d(this.f34646a, this.f34647b);
            a10 = i11 + this.f34649d.d(this.f34646a, 0, bArr, i10 + i11);
        } else if (this.f34647b == blockSize) {
            f fVar = this.f34649d;
            byte[] bArr2 = this.f34646a;
            int d10 = fVar.d(bArr2, 0, bArr2, 0);
            this.f34647b = 0;
            try {
                a10 = d10 - this.f50932g.a(this.f34646a);
                System.arraycopy(this.f34646a, 0, bArr, i10, a10);
            } catch (Throwable th2) {
                i();
                throw th2;
            }
        } else {
            i();
            throw new DataLengthException("last block incomplete in decryption");
        }
        i();
        return a10;
    }

    public int c(int i10) {
        int i11 = i10 + this.f34647b;
        byte[] bArr = this.f34646a;
        int length = i11 % bArr.length;
        if (length != 0) {
            i11 -= length;
        } else if (!this.f34648c) {
            return i11;
        }
        return i11 + bArr.length;
    }

    public int e(int i10) {
        int i11 = i10 + this.f34647b;
        byte[] bArr = this.f34646a;
        int length = i11 % bArr.length;
        return length == 0 ? Math.max(0, i11 - bArr.length) : i11 - length;
    }

    public void f(boolean z10, k kVar) throws IllegalArgumentException {
        f fVar;
        this.f34648c = z10;
        i();
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f50932g.b(w1Var.b());
            fVar = this.f34649d;
            kVar = w1Var.a();
        } else {
            this.f50932g.b((SecureRandom) null);
            fVar = this.f34649d;
        }
        fVar.a(z10, kVar);
    }

    public int g(byte b10, byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        int i11 = this.f34647b;
        byte[] bArr2 = this.f34646a;
        int i12 = 0;
        if (i11 == bArr2.length) {
            int d10 = this.f34649d.d(bArr2, 0, bArr, i10);
            this.f34647b = 0;
            i12 = d10;
        }
        byte[] bArr3 = this.f34646a;
        int i13 = this.f34647b;
        this.f34647b = i13 + 1;
        bArr3[i13] = b10;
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
                    this.f34647b = 0;
                    i11 -= i14;
                    i10 += i14;
                    i15 = this.f34649d.d(this.f34646a, 0, bArr2, i12) + 0;
                    while (i11 > this.f34646a.length) {
                        i15 += this.f34649d.d(bArr, i10, bArr2, i12 + i15);
                        i11 -= b10;
                        i10 += b10;
                    }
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
