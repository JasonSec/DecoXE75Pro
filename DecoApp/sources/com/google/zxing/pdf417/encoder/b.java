package com.google.zxing.pdf417.encoder;

final class b {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f27463a;

    /* renamed from: b  reason: collision with root package name */
    private int f27464b = 0;

    b(int i10) {
        this.f27463a = new byte[i10];
    }

    private void d(int i10, boolean z10) {
        this.f27463a[i10] = z10 ? (byte) 1 : 0;
    }

    /* access modifiers changed from: package-private */
    public void a(boolean z10, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.f27464b;
            this.f27464b = i12 + 1;
            d(i12, z10);
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] b(int i10) {
        int length = this.f27463a.length * i10;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = this.f27463a[i11 / i10];
        }
        return bArr;
    }

    /* access modifiers changed from: package-private */
    public void c(int i10, byte b10) {
        this.f27463a[i10] = b10;
    }
}
