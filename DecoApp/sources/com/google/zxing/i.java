package com.google.zxing;

import androidx.constraintlayout.core.motion.utils.v;

public final class i extends e {

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f27149c;

    /* renamed from: d  reason: collision with root package name */
    private final int f27150d;

    /* renamed from: e  reason: collision with root package name */
    private final int f27151e;

    /* renamed from: f  reason: collision with root package name */
    private final int f27152f;

    /* renamed from: g  reason: collision with root package name */
    private final int f27153g;

    public i(int i10, int i11, int[] iArr) {
        super(i10, i11);
        this.f27150d = i10;
        this.f27151e = i11;
        this.f27152f = 0;
        this.f27153g = 0;
        int i12 = i10 * i11;
        this.f27149c = new byte[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = iArr[i13];
            this.f27149c[i13] = (byte) (((((i14 >> 16) & 255) + ((i14 >> 7) & v.g.f6263r)) + (i14 & 255)) / 4);
        }
    }

    private i(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        super(i14, i15);
        if (i14 + i12 > i10 || i15 + i13 > i11) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f27149c = bArr;
        this.f27150d = i10;
        this.f27151e = i11;
        this.f27152f = i12;
        this.f27153g = i13;
    }

    public e a(int i10, int i11, int i12, int i13) {
        return new i(this.f27149c, this.f27150d, this.f27151e, this.f27152f + i10, this.f27153g + i11, i12, i13);
    }

    public byte[] c() {
        int e10 = e();
        int b10 = b();
        int i10 = this.f27150d;
        if (e10 == i10 && b10 == this.f27151e) {
            return this.f27149c;
        }
        int i11 = e10 * b10;
        byte[] bArr = new byte[i11];
        int i12 = (this.f27153g * i10) + this.f27152f;
        if (e10 == i10) {
            System.arraycopy(this.f27149c, i12, bArr, 0, i11);
            return bArr;
        }
        for (int i13 = 0; i13 < b10; i13++) {
            System.arraycopy(this.f27149c, i12, bArr, i13 * e10, e10);
            i12 += this.f27150d;
        }
        return bArr;
    }

    public byte[] d(int i10, byte[] bArr) {
        if (i10 < 0 || i10 >= b()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i10)));
        }
        int e10 = e();
        if (bArr == null || bArr.length < e10) {
            bArr = new byte[e10];
        }
        System.arraycopy(this.f27149c, ((i10 + this.f27153g) * this.f27150d) + this.f27152f, bArr, 0, e10);
        return bArr;
    }

    public boolean g() {
        return true;
    }
}
