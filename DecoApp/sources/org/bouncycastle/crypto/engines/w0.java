package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.l0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.util.a;
import org.bouncycastle.util.o;

public class w0 implements l0 {

    /* renamed from: a  reason: collision with root package name */
    private f f50240a;

    /* renamed from: b  reason: collision with root package name */
    private n1 f50241b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f50242c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50243d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f50244e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f50245f = null;

    public w0(f fVar) {
        byte[] bArr = {-90, 89, 89, -90};
        this.f50243d = bArr;
        this.f50244e = bArr;
        this.f50240a = fVar;
    }

    private byte[] e(byte[] bArr) {
        int length = bArr.length;
        int i10 = (8 - (length % 8)) % 8;
        byte[] bArr2 = new byte[(length + i10)];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        if (i10 != 0) {
            System.arraycopy(new byte[i10], 0, bArr2, length, i10);
        }
        return bArr2;
    }

    private byte[] f(byte[] bArr, int i10, int i11) {
        int i12 = i11 - 8;
        byte[] bArr2 = new byte[i12];
        byte[] bArr3 = new byte[8];
        byte[] bArr4 = new byte[16];
        System.arraycopy(bArr, i10, bArr3, 0, 8);
        System.arraycopy(bArr, i10 + 8, bArr2, 0, i12);
        this.f50240a.a(false, this.f50241b);
        int i13 = (i11 / 8) - 1;
        for (int i14 = 5; i14 >= 0; i14--) {
            for (int i15 = i13; i15 >= 1; i15--) {
                System.arraycopy(bArr3, 0, bArr4, 0, 8);
                int i16 = (i15 - 1) * 8;
                System.arraycopy(bArr2, i16, bArr4, 8, 8);
                int i17 = (i13 * i14) + i15;
                int i18 = 1;
                while (i17 != 0) {
                    int i19 = 8 - i18;
                    bArr4[i19] = (byte) (((byte) i17) ^ bArr4[i19]);
                    i17 >>>= 8;
                    i18++;
                }
                this.f50240a.d(bArr4, 0, bArr4, 0);
                System.arraycopy(bArr4, 0, bArr3, 0, 8);
                System.arraycopy(bArr4, 8, bArr2, i16, 8);
            }
        }
        this.f50245f = bArr3;
        return bArr2;
    }

    public void a(boolean z10, k kVar) {
        this.f50242c = z10;
        if (kVar instanceof w1) {
            kVar = ((w1) kVar).a();
        }
        if (kVar instanceof n1) {
            this.f50241b = (n1) kVar;
            this.f50244e = this.f50243d;
        } else if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            this.f50244e = v1Var.a();
            this.f50241b = (n1) v1Var.b();
            if (this.f50244e.length != 4) {
                throw new IllegalArgumentException("IV length not equal to 4");
            }
        }
    }

    public String b() {
        return this.f50240a.b();
    }

    public byte[] c(byte[] bArr, int i10, int i11) {
        if (this.f50242c) {
            byte[] bArr2 = new byte[8];
            byte[] k10 = o.k(i11);
            byte[] bArr3 = this.f50244e;
            int i12 = 0;
            System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
            System.arraycopy(k10, 0, bArr2, this.f50244e.length, k10.length);
            byte[] bArr4 = new byte[i11];
            System.arraycopy(bArr, i10, bArr4, 0, i11);
            byte[] e10 = e(bArr4);
            if (e10.length == 8) {
                int length = e10.length + 8;
                byte[] bArr5 = new byte[length];
                System.arraycopy(bArr2, 0, bArr5, 0, 8);
                System.arraycopy(e10, 0, bArr5, 8, e10.length);
                this.f50240a.a(true, this.f50241b);
                while (i12 < length) {
                    this.f50240a.d(bArr5, i12, bArr5, i12);
                    i12 += this.f50240a.getBlockSize();
                }
                return bArr5;
            }
            v0 v0Var = new v0(this.f50240a);
            v0Var.a(true, new v1(this.f50241b, bArr2));
            return v0Var.c(e10, 0, e10.length);
        }
        throw new IllegalStateException("not set for wrapping");
    }

    public byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        byte[] bArr2;
        if (!this.f50242c) {
            int i12 = i11 / 8;
            if (i12 * 8 != i11) {
                throw new InvalidCipherTextException("unwrap data must be a multiple of 8 bytes");
            } else if (i12 > 1) {
                byte[] bArr3 = new byte[i11];
                System.arraycopy(bArr, i10, bArr3, 0, i11);
                byte[] bArr4 = new byte[i11];
                if (i12 == 2) {
                    this.f50240a.a(false, this.f50241b);
                    int i13 = 0;
                    while (i13 < i11) {
                        this.f50240a.d(bArr3, i13, bArr4, i13);
                        i13 += this.f50240a.getBlockSize();
                    }
                    byte[] bArr5 = new byte[8];
                    this.f50245f = bArr5;
                    System.arraycopy(bArr4, 0, bArr5, 0, bArr5.length);
                    byte[] bArr6 = this.f50245f;
                    int length = i11 - bArr6.length;
                    bArr2 = new byte[length];
                    System.arraycopy(bArr4, bArr6.length, bArr2, 0, length);
                } else {
                    bArr2 = f(bArr, i10, i11);
                }
                int i14 = 4;
                byte[] bArr7 = new byte[4];
                byte[] bArr8 = new byte[4];
                System.arraycopy(this.f50245f, 0, bArr7, 0, 4);
                System.arraycopy(this.f50245f, 4, bArr8, 0, 4);
                int a10 = o.a(bArr8, 0);
                boolean I = a.I(bArr7, this.f50244e);
                int length2 = bArr2.length;
                if (a10 <= length2 - 8) {
                    I = false;
                }
                if (a10 > length2) {
                    I = false;
                }
                int i15 = length2 - a10;
                if (i15 >= 8 || i15 < 0) {
                    I = false;
                } else {
                    i14 = i15;
                }
                byte[] bArr9 = new byte[i14];
                System.arraycopy(bArr2, bArr2.length - i14, bArr9, 0, i14);
                if (!a.I(bArr9, new byte[i14])) {
                    I = false;
                }
                if (I) {
                    byte[] bArr10 = new byte[a10];
                    System.arraycopy(bArr2, 0, bArr10, 0, a10);
                    return bArr10;
                }
                throw new InvalidCipherTextException("checksum failed");
            } else {
                throw new InvalidCipherTextException("unwrap data must be at least 16 bytes");
            }
        } else {
            throw new IllegalStateException("not set for unwrapping");
        }
    }
}
