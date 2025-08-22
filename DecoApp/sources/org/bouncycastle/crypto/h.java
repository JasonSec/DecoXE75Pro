package org.bouncycastle.crypto;

public class h {

    /* renamed from: a  reason: collision with root package name */
    protected byte[] f34646a;

    /* renamed from: b  reason: collision with root package name */
    protected int f34647b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f34648c;

    /* renamed from: d  reason: collision with root package name */
    protected f f34649d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f34650e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f34651f;

    protected h() {
    }

    public h(f fVar) {
        this.f34649d = fVar;
        this.f34646a = new byte[fVar.getBlockSize()];
        boolean z10 = false;
        this.f34647b = 0;
        String b10 = fVar.b();
        int indexOf = b10.indexOf(47) + 1;
        boolean z11 = indexOf > 0 && b10.startsWith("PGP", indexOf);
        this.f34651f = z11;
        if (z11 || (fVar instanceof k0)) {
            this.f34650e = true;
            return;
        }
        if (indexOf > 0 && b10.startsWith("OpenPGP", indexOf)) {
            z10 = true;
        }
        this.f34650e = z10;
    }

    public int a(byte[] bArr, int i10) throws DataLengthException, IllegalStateException, InvalidCipherTextException {
        try {
            int i11 = this.f34647b;
            if (i10 + i11 <= bArr.length) {
                int i12 = 0;
                if (i11 != 0) {
                    if (this.f34650e) {
                        f fVar = this.f34649d;
                        byte[] bArr2 = this.f34646a;
                        fVar.d(bArr2, 0, bArr2, 0);
                        int i13 = this.f34647b;
                        this.f34647b = 0;
                        System.arraycopy(this.f34646a, 0, bArr, i10, i13);
                        i12 = i13;
                    } else {
                        throw new DataLengthException("data not block size aligned");
                    }
                }
                return i12;
            }
            throw new OutputLengthException("output buffer too short for doFinal()");
        } finally {
            i();
        }
    }

    public int b() {
        return this.f34649d.getBlockSize();
    }

    public int c(int i10) {
        return i10 + this.f34647b;
    }

    public f d() {
        return this.f34649d;
    }

    public int e(int i10) {
        int i11;
        int i12;
        int i13 = i10 + this.f34647b;
        if (!this.f34651f) {
            i12 = this.f34646a.length;
        } else if (this.f34648c) {
            i11 = (i13 % this.f34646a.length) - (this.f34649d.getBlockSize() + 2);
            return i13 - i11;
        } else {
            i12 = this.f34646a.length;
        }
        i11 = i13 % i12;
        return i13 - i11;
    }

    public void f(boolean z10, k kVar) throws IllegalArgumentException {
        this.f34648c = z10;
        i();
        this.f34649d.a(z10, kVar);
    }

    public int g(byte b10, byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        byte[] bArr2 = this.f34646a;
        int i11 = this.f34647b;
        int i12 = i11 + 1;
        this.f34647b = i12;
        bArr2[i11] = b10;
        if (i12 != bArr2.length) {
            return 0;
        }
        int d10 = this.f34649d.d(bArr2, 0, bArr, i10);
        this.f34647b = 0;
        return d10;
    }

    public int h(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws DataLengthException, IllegalStateException {
        int i13;
        if (i11 >= 0) {
            int b10 = b();
            int e10 = e(i11);
            if (e10 <= 0 || e10 + i12 <= bArr2.length) {
                byte[] bArr3 = this.f34646a;
                int length = bArr3.length;
                int i14 = this.f34647b;
                int i15 = length - i14;
                if (i11 > i15) {
                    System.arraycopy(bArr, i10, bArr3, i14, i15);
                    i13 = this.f34649d.d(this.f34646a, 0, bArr2, i12) + 0;
                    this.f34647b = 0;
                    i11 -= i15;
                    i10 += i15;
                    while (i11 > this.f34646a.length) {
                        i13 += this.f34649d.d(bArr, i10, bArr2, i12 + i13);
                        i11 -= b10;
                        i10 += b10;
                    }
                } else {
                    i13 = 0;
                }
                System.arraycopy(bArr, i10, this.f34646a, this.f34647b, i11);
                int i16 = this.f34647b + i11;
                this.f34647b = i16;
                byte[] bArr4 = this.f34646a;
                if (i16 != bArr4.length) {
                    return i13;
                }
                int d10 = i13 + this.f34649d.d(bArr4, 0, bArr2, i12 + i13);
                this.f34647b = 0;
                return d10;
            }
            throw new OutputLengthException("output buffer too short");
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }

    public void i() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f34646a;
            if (i10 < bArr.length) {
                bArr[i10] = 0;
                i10++;
            } else {
                this.f34647b = 0;
                this.f34649d.reset();
                return;
            }
        }
    }
}
