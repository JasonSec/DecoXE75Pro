package org.bouncycastle.pqc.crypto.sphincsplus;

class g {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f101850a;

    /* renamed from: b  reason: collision with root package name */
    private final h[] f101851b;

    /* renamed from: c  reason: collision with root package name */
    private final i[] f101852c;

    public g(int i10, int i11, int i12, int i13, int i14, int i15, byte[] bArr) {
        byte[] bArr2 = new byte[i10];
        this.f101850a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        this.f101851b = new h[i11];
        int i16 = i10;
        for (int i17 = 0; i17 != i11; i17++) {
            byte[] bArr3 = new byte[i10];
            System.arraycopy(bArr, i16, bArr3, 0, i10);
            i16 += i10;
            byte[][] bArr4 = new byte[i12][];
            for (int i18 = 0; i18 != i12; i18++) {
                byte[] bArr5 = new byte[i10];
                bArr4[i18] = bArr5;
                System.arraycopy(bArr, i16, bArr5, 0, i10);
                i16 += i10;
            }
            this.f101851b[i17] = new h(bArr3, bArr4);
        }
        this.f101852c = new i[i13];
        for (int i19 = 0; i19 != i13; i19++) {
            int i20 = i15 * i10;
            byte[] bArr6 = new byte[i20];
            System.arraycopy(bArr, i16, bArr6, 0, i20);
            int i21 = i16 + i20;
            byte[][] bArr7 = new byte[i14][];
            for (int i22 = 0; i22 != i14; i22++) {
                byte[] bArr8 = new byte[i10];
                bArr7[i22] = bArr8;
                System.arraycopy(bArr, i16, bArr8, 0, i10);
                i21 = i16 + i10;
            }
            this.f101852c[i19] = new i(bArr6, bArr7);
        }
        if (i16 != bArr.length) {
            throw new IllegalArgumentException("signature wrong length");
        }
    }

    public byte[] a() {
        return this.f101850a;
    }

    public h[] b() {
        return this.f101851b;
    }

    public i[] c() {
        return this.f101852c;
    }
}
