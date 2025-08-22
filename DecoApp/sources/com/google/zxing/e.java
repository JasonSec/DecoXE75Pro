package com.google.zxing;

public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private final int f27138a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27139b;

    protected e(int i10, int i11) {
        this.f27138a = i10;
        this.f27139b = i11;
    }

    public e a(int i10, int i11, int i12, int i13) {
        throw new UnsupportedOperationException("This luminance source does not support cropping.");
    }

    public final int b() {
        return this.f27139b;
    }

    public abstract byte[] c();

    public abstract byte[] d(int i10, byte[] bArr);

    public final int e() {
        return this.f27138a;
    }

    public e f() {
        return new d(this);
    }

    public boolean g() {
        return false;
    }

    public boolean h() {
        return false;
    }

    public e i() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public e j() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 45 degrees.");
    }

    public final String toString() {
        int i10 = this.f27138a;
        byte[] bArr = new byte[i10];
        StringBuilder sb2 = new StringBuilder(this.f27139b * (i10 + 1));
        for (int i11 = 0; i11 < this.f27139b; i11++) {
            bArr = d(i11, bArr);
            for (int i12 = 0; i12 < this.f27138a; i12++) {
                byte b10 = bArr[i12] & 255;
                sb2.append(b10 < 64 ? '#' : b10 < 128 ? '+' : b10 < 192 ? '.' : ' ');
            }
            sb2.append(10);
        }
        return sb2.toString();
    }
}
