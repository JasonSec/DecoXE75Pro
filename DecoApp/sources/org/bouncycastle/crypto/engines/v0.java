package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.util.a;

public class v0 implements l0 {

    /* renamed from: a  reason: collision with root package name */
    private f f50227a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f50228b;

    /* renamed from: c  reason: collision with root package name */
    private n1 f50229c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f50230d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50231e;

    public v0(f fVar) {
        this(fVar, false);
    }

    public v0(f fVar, boolean z10) {
        this.f50231e = new byte[]{-90, -90, -90, -90, -90, -90, -90, -90};
        this.f50227a = fVar;
        this.f50228b = !z10;
    }

    public void a(boolean z10, k kVar) {
        this.f50230d = z10;
        if (kVar instanceof w1) {
            kVar = ((w1) kVar).a();
        }
        if (kVar instanceof n1) {
            this.f50229c = (n1) kVar;
        } else if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f50231e = v1Var.a();
            this.f50229c = (n1) v1Var.b();
            if (this.f50231e.length != 8) {
                throw new IllegalArgumentException("IV not equal to 8");
            }
        }
    }

    public String b() {
        return this.f50227a.b();
    }

    public byte[] c(byte[] bArr, int i10, int i11) {
        if (this.f50230d) {
            int i12 = i11 / 8;
            if (i12 * 8 == i11) {
                byte[] bArr2 = this.f50231e;
                byte[] bArr3 = new byte[(bArr2.length + i11)];
                byte[] bArr4 = new byte[(bArr2.length + 8)];
                System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                System.arraycopy(bArr, i10, bArr3, this.f50231e.length, i11);
                this.f50227a.a(this.f50228b, this.f50229c);
                for (int i13 = 0; i13 != 6; i13++) {
                    for (int i14 = 1; i14 <= i12; i14++) {
                        System.arraycopy(bArr3, 0, bArr4, 0, this.f50231e.length);
                        int i15 = i14 * 8;
                        System.arraycopy(bArr3, i15, bArr4, this.f50231e.length, 8);
                        this.f50227a.d(bArr4, 0, bArr4, 0);
                        int i16 = (i12 * i13) + i14;
                        int i17 = 1;
                        while (i16 != 0) {
                            int length = this.f50231e.length - i17;
                            bArr4[length] = (byte) (((byte) i16) ^ bArr4[length]);
                            i16 >>>= 8;
                            i17++;
                        }
                        System.arraycopy(bArr4, 0, bArr3, 0, 8);
                        System.arraycopy(bArr4, 8, bArr3, i15, 8);
                    }
                }
                return bArr3;
            }
            throw new DataLengthException("wrap data must be a multiple of 8 bytes");
        }
        throw new IllegalStateException("not set for wrapping");
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        if (!this.f50230d) {
            int i12 = i11 / 8;
            if (i12 * 8 == i11) {
                byte[] bArr2 = this.f50231e;
                byte[] bArr3 = new byte[(i11 - bArr2.length)];
                byte[] bArr4 = new byte[bArr2.length];
                byte[] bArr5 = new byte[(bArr2.length + 8)];
                System.arraycopy(bArr, i10, bArr4, 0, bArr2.length);
                byte[] bArr6 = this.f50231e;
                System.arraycopy(bArr, i10 + bArr6.length, bArr3, 0, i11 - bArr6.length);
                this.f50227a.a(!this.f50228b, this.f50229c);
                int i13 = i12 - 1;
                for (int i14 = 5; i14 >= 0; i14--) {
                    for (int i15 = i13; i15 >= 1; i15--) {
                        System.arraycopy(bArr4, 0, bArr5, 0, this.f50231e.length);
                        int i16 = (i15 - 1) * 8;
                        System.arraycopy(bArr3, i16, bArr5, this.f50231e.length, 8);
                        int i17 = (i13 * i14) + i15;
                        int i18 = 1;
                        while (i17 != 0) {
                            int length = this.f50231e.length - i18;
                            bArr5[length] = (byte) (((byte) i17) ^ bArr5[length]);
                            i17 >>>= 8;
                            i18++;
                        }
                        this.f50227a.d(bArr5, 0, bArr5, 0);
                        System.arraycopy(bArr5, 0, bArr4, 0, 8);
                        System.arraycopy(bArr5, 8, bArr3, i16, 8);
                    }
                }
                if (a.I(bArr4, this.f50231e)) {
                    return bArr3;
                }
                throw new InvalidCipherTextException("checksum failed");
            }
            throw new InvalidCipherTextException("unwrap data must be a multiple of 8 bytes");
        }
        throw new IllegalStateException("not set for unwrapping");
    }
}
