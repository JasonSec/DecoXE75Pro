package org.bouncycastle.crypto.engines;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.modes.c;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.util.a;

public class u0 implements l0 {

    /* renamed from: a  reason: collision with root package name */
    private c f50200a;

    /* renamed from: b  reason: collision with root package name */
    private v1 f50201b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f50202c;

    /* renamed from: d  reason: collision with root package name */
    private SecureRandom f50203d;

    public u0(f fVar) {
        this.f50200a = new c(fVar);
    }

    public void a(boolean z10, k kVar) {
        this.f50202c = z10;
        if (kVar instanceof w1) {
            w1 w1Var = (w1) kVar;
            this.f50203d = w1Var.b();
            if (w1Var.a() instanceof v1) {
                this.f50201b = (v1) w1Var.a();
                return;
            }
            throw new IllegalArgumentException("RFC3211Wrap requires an IV");
        }
        if (z10) {
            this.f50203d = n.f();
        }
        if (kVar instanceof v1) {
            this.f50201b = (v1) kVar;
            return;
        }
        throw new IllegalArgumentException("RFC3211Wrap requires an IV");
    }

    public String b() {
        return this.f50200a.f().b() + "/RFC3211Wrap";
    }

    public byte[] c(byte[] bArr, int i10, int i11) {
        if (!this.f50202c) {
            throw new IllegalStateException("not set for wrapping");
        } else if (i11 > 255 || i11 < 0) {
            throw new IllegalArgumentException("input must be from 0 to 255 bytes");
        } else {
            this.f50200a.a(true, this.f50201b);
            int blockSize = this.f50200a.getBlockSize();
            int i12 = i11 + 4;
            int i13 = blockSize * 2;
            if (i12 >= i13) {
                i13 = i12 % blockSize == 0 ? i12 : ((i12 / blockSize) + 1) * blockSize;
            }
            byte[] bArr2 = new byte[i13];
            bArr2[0] = (byte) i11;
            System.arraycopy(bArr, i10, bArr2, 4, i11);
            int length = bArr2.length - i12;
            byte[] bArr3 = new byte[length];
            this.f50203d.nextBytes(bArr3);
            System.arraycopy(bArr3, 0, bArr2, i12, length);
            bArr2[1] = (byte) (~bArr2[4]);
            bArr2[2] = (byte) (~bArr2[5]);
            bArr2[3] = (byte) (~bArr2[6]);
            for (int i14 = 0; i14 < bArr2.length; i14 += blockSize) {
                this.f50200a.d(bArr2, i14, bArr2, i14);
            }
            for (int i15 = 0; i15 < bArr2.length; i15 += blockSize) {
                this.f50200a.d(bArr2, i15, bArr2, i15);
            }
            return bArr2;
        }
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (!this.f50202c) {
            int blockSize = this.f50200a.getBlockSize();
            if (i11 >= blockSize * 2) {
                byte[] bArr2 = new byte[i11];
                byte[] bArr3 = new byte[blockSize];
                boolean z10 = false;
                System.arraycopy(bArr, i10, bArr2, 0, i11);
                System.arraycopy(bArr, i10, bArr3, 0, blockSize);
                this.f50200a.a(false, new v1(this.f50201b.b(), bArr3));
                for (int i12 = blockSize; i12 < i11; i12 += blockSize) {
                    this.f50200a.d(bArr2, i12, bArr2, i12);
                }
                System.arraycopy(bArr2, i11 - blockSize, bArr3, 0, blockSize);
                this.f50200a.a(false, new v1(this.f50201b.b(), bArr3));
                this.f50200a.d(bArr2, 0, bArr2, 0);
                this.f50200a.a(false, this.f50201b);
                for (int i13 = 0; i13 < i11; i13 += blockSize) {
                    this.f50200a.d(bArr2, i13, bArr2, i13);
                }
                byte b10 = bArr2[0];
                int i14 = i11 - 4;
                boolean z11 = (b10 & 255) > i14;
                byte[] bArr4 = z11 ? new byte[i14] : new byte[(b10 & 255)];
                System.arraycopy(bArr2, 4, bArr4, 0, bArr4.length);
                int i15 = 0;
                byte b11 = 0;
                while (i15 != 3) {
                    int i16 = i15 + 1;
                    b11 |= bArr2[i15 + 4] ^ ((byte) (~bArr2[i16]));
                    i15 = i16;
                }
                a.n(bArr2);
                if (b11 != 0) {
                    z10 = true;
                }
                if (!z11 && !z10) {
                    return bArr4;
                }
                throw new InvalidCipherTextException("wrapped key corrupted");
            }
            throw new InvalidCipherTextException("input too short");
        }
        throw new IllegalStateException("not set for unwrapping");
    }
}
