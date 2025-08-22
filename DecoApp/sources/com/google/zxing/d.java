package com.google.zxing;

public final class d extends e {

    /* renamed from: c  reason: collision with root package name */
    private final e f27060c;

    public d(e eVar) {
        super(eVar.e(), eVar.b());
        this.f27060c = eVar;
    }

    public e a(int i10, int i11, int i12, int i13) {
        return new d(this.f27060c.a(i10, i11, i12, i13));
    }

    public byte[] c() {
        byte[] c10 = this.f27060c.c();
        int e10 = e() * b();
        byte[] bArr = new byte[e10];
        for (int i10 = 0; i10 < e10; i10++) {
            bArr[i10] = (byte) (255 - (c10[i10] & 255));
        }
        return bArr;
    }

    public byte[] d(int i10, byte[] bArr) {
        byte[] d10 = this.f27060c.d(i10, bArr);
        int e10 = e();
        for (int i11 = 0; i11 < e10; i11++) {
            d10[i11] = (byte) (255 - (d10[i11] & 255));
        }
        return d10;
    }

    public e f() {
        return this.f27060c;
    }

    public boolean g() {
        return this.f27060c.g();
    }

    public boolean h() {
        return this.f27060c.h();
    }

    public e i() {
        return new d(this.f27060c.i());
    }

    public e j() {
        return new d(this.f27060c.j());
    }
}
