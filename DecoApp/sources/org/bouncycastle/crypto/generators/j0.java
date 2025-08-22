package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.util.f;

public class j0 extends c0 {

    /* renamed from: d  reason: collision with root package name */
    private a0 f50413d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50414e;

    public j0() {
        this(f.c());
    }

    public j0(s sVar) {
        k kVar = new k(sVar);
        this.f50413d = kVar;
        this.f50414e = new byte[kVar.c()];
    }

    private void k(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11) {
        if (i10 != 0) {
            if (bArr != null) {
                this.f50413d.update(bArr, 0, bArr.length);
            }
            this.f50413d.update(bArr2, 0, bArr2.length);
            this.f50413d.doFinal(this.f50414e, 0);
            byte[] bArr4 = this.f50414e;
            System.arraycopy(bArr4, 0, bArr3, i11, bArr4.length);
            for (int i12 = 1; i12 < i10; i12++) {
                a0 a0Var = this.f50413d;
                byte[] bArr5 = this.f50414e;
                a0Var.update(bArr5, 0, bArr5.length);
                this.f50413d.doFinal(this.f50414e, 0);
                int i13 = 0;
                while (true) {
                    byte[] bArr6 = this.f50414e;
                    if (i13 == bArr6.length) {
                        break;
                    }
                    int i14 = i11 + i13;
                    bArr3[i14] = (byte) (bArr6[i13] ^ bArr3[i14]);
                    i13++;
                }
            }
            return;
        }
        throw new IllegalArgumentException("iteration count must be at least 1.");
    }

    private byte[] l(int i10) {
        int c10 = this.f50413d.c();
        int i11 = ((i10 + c10) - 1) / c10;
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[(i11 * c10)];
        this.f50413d.a(new n1(this.f34181a));
        int i12 = 0;
        for (int i13 = 1; i13 <= i11; i13++) {
            int i14 = 3;
            while (true) {
                byte b10 = (byte) (bArr[i14] + 1);
                bArr[i14] = b10;
                if (b10 != 0) {
                    break;
                }
                i14--;
            }
            k(this.f34182b, this.f34183c, bArr, bArr2, i12);
            i12 += c10;
        }
        return bArr2;
    }

    public org.bouncycastle.crypto.k d(int i10) {
        return e(i10);
    }

    public org.bouncycastle.crypto.k e(int i10) {
        int i11 = i10 / 8;
        return new n1(l(i11), 0, i11);
    }

    public org.bouncycastle.crypto.k f(int i10, int i11) {
        int i12 = i10 / 8;
        int i13 = i11 / 8;
        byte[] l10 = l(i12 + i13);
        return new v1(new n1(l10, 0, i12), l10, i12, i13);
    }
}
