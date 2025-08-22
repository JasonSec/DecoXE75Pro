package org.bouncycastle.util.encoders;

public class f {

    /* renamed from: a  reason: collision with root package name */
    protected byte[] f102401a;

    /* renamed from: b  reason: collision with root package name */
    protected int f102402b;

    /* renamed from: c  reason: collision with root package name */
    protected k f102403c;

    public f(k kVar, int i10) {
        this.f102403c = kVar;
        if (i10 % kVar.b() == 0) {
            this.f102401a = new byte[i10];
            this.f102402b = 0;
            return;
        }
        throw new IllegalArgumentException("buffer size not multiple of input block size");
    }

    public int a(byte b10, byte[] bArr, int i10) {
        byte[] bArr2 = this.f102401a;
        int i11 = this.f102402b;
        int i12 = i11 + 1;
        this.f102402b = i12;
        bArr2[i11] = b10;
        if (i12 != bArr2.length) {
            return 0;
        }
        int d10 = this.f102403c.d(bArr2, 0, bArr2.length, bArr, i10);
        this.f102402b = 0;
        return d10;
    }

    public int b(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i11 >= 0) {
            byte[] bArr3 = this.f102401a;
            int length = bArr3.length;
            int i13 = this.f102402b;
            int i14 = length - i13;
            int i15 = 0;
            if (i11 > i14) {
                System.arraycopy(bArr, i10, bArr3, i13, i14);
                k kVar = this.f102403c;
                byte[] bArr4 = this.f102401a;
                int d10 = kVar.d(bArr4, 0, bArr4.length, bArr2, i12) + 0;
                this.f102402b = 0;
                int i16 = i11 - i14;
                int i17 = i10 + i14;
                int i18 = i12 + d10;
                int length2 = i16 - (i16 % this.f102401a.length);
                i15 = d10 + this.f102403c.d(bArr, i17, length2, bArr2, i18);
                i11 = i16 - length2;
                i10 = i17 + length2;
            }
            if (i11 != 0) {
                System.arraycopy(bArr, i10, this.f102401a, this.f102402b, i11);
                this.f102402b += i11;
            }
            return i15;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
